package utils;

import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Projections;
import com.mongodb.client.model.Sorts;
import org.apache.poi.openxml4j.util.ZipSecureFile;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.bson.Document;
import org.bson.conversions.Bson;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.*;

import  utils.Productdata;

public class StoreProductFetcher {

    private MongoDatabase db;
    public StoreProductFetcher(MongoDatabase db){
        this.db=db;
    }

    //retieve store ids from excel
    public List<String> getStoreIds(File inputfile) throws Exception{
        ZipSecureFile.setMinInflateRatio(0.001);
        List<String> storeids= new ArrayList<>();
        FileInputStream fis = new FileInputStream(inputfile);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheet("Store Details");
        for(int row=1;row<=sheet.getLastRowNum();row++){
            Row rowRecord = sheet.getRow(row);
            Cell cell = rowRecord.getCell(0);
            if(cell==null) continue;
            storeids.add((cell.getStringCellValue()));
        } fis.close();

        return storeids;

    }
    //create a new sheet  for each store
    private Sheet createOrGetSheetForStores(Workbook workbook, String storeid){
        Sheet sheet = workbook.getSheet(storeid);
        if(sheet==null){
            sheet = workbook.createSheet(storeid);
            //create header row
            Row header= sheet.createRow(0);
            header.createCell(0).setCellValue("Category");
            for(int i=1;i<=10;i++){// max 10 items per category
                header.createCell(i).setCellValue("item"+i);
            }
        }else{
            //if sheet already exist , make sure header row exists
            Row header =sheet.getRow(0);
        }
        return sheet;

    }

    //retrieve item names for each store based on filter From mongoDB

    private Productdata fetchProductsFromDatabase(String storeId, String category) {
        List<String> items = new ArrayList<>();
        List<String> productIds = new ArrayList<>(); // not used now
        List<String> upcs = new ArrayList<>();       // not used now
        List<String> originalAmount = new ArrayList<>();

        QueryDefinitions query = QueryRepository.getInstance().getQueryDefinitionsByCategory(category);
        if (query == null) {
            System.out.println("No query found for category: " + category);
            return new Productdata(items, productIds, upcs,originalAmount);
        }

        // Handle promo categories
        if (category.toLowerCase().startsWith("promo_")) {
            Bson promoFilter = query.getFilters();
            System.out.println("Using promo filter: " + promoFilter.toBsonDocument().toJson());
            MongoCollection<Document> promoCollection = db.getCollection(query.getCollectionNames());
            FindIterable<Document> promoDocs = promoCollection.find(promoFilter)
                    .projection(query.getProjection())
                    .sort(query.getSorts())
                    .limit(5);

            // Order-sensitive lists
            List<String> slins = new ArrayList<>();
            List<String> discounts = new ArrayList<>();
            List<String> quantities = new ArrayList<>();
            List<String> types = new ArrayList<>();
            List<String> labels = new ArrayList<>();
            List<String> limits = new ArrayList<>();
            List<String> thresholds = new ArrayList<>();
            List<String> offeredProductNames = new ArrayList<>();

            List<String> xSlins = new ArrayList<>();
            List<String> ySlins = new ArrayList<>();
            String ySlin = null;
            String quantity="";

            //Checking mapping name and amount to slin
            Map<String, String> slinToName = new HashMap<>();
            Map<String, String> slinToAmount = new HashMap<>();

            for (Document promo : promoDocs) {
                List<Document> conditionSlins = promo.getList("condition_slins", Document.class);
                //conditional_slin.(0) is target product conditional_slin.(1) is offered product
                if (conditionSlins != null && !conditionSlins.isEmpty()) {
                    if (conditionSlins.size() >= 1) {
                       // xSlins = conditionSlins.get(0).getList("slin", String.class, Collections.emptyList());
                        Object slinField = conditionSlins.get(0).get("slin"); //check if Slin is array or string
                        if (slinField instanceof List<?>) {
                            xSlins = (List<String>) slinField;
                        } else if (slinField instanceof String) {
                            xSlins = List.of((String) slinField);
                        } else {
                            xSlins = Collections.emptyList(); // fallback
                        }
                    }
                    List<String> yList = Collections.emptyList();
                    if (conditionSlins.size() >= 2) {
                        Object ySlinField = conditionSlins.get(1).get("slin");  //check if Slin is array or string
                        if (ySlinField instanceof List<?>) {
                            yList = (List<String>) ySlinField;
                        } else if (ySlinField instanceof String) {
                            yList = List.of((String) ySlinField);
                        }

                        if (!yList.isEmpty()) {
                            ySlin = yList.get(0);
                        }
                    }
                }

                if(!conditionSlins.isEmpty()) {
                    quantity = conditionSlins.get(0).get("quantity") != null ? conditionSlins.get(0).get("quantity").toString() : "";
                }

                List<Document> rewards = promo.getList("rewards", Document.class, Collections.emptyList());
                String label = promo.getEmbedded(List.of("marketing", "desc"), String.class);
                Object limit = promo.get("limit");
                Document marketing = promo.get("marketing", Document.class);
                String threshold = "";

                if (marketing != null && marketing.containsKey("min_basket_value")) {
                    Object thresholdAmount = marketing.get("min_basket_value");
                    if (thresholdAmount != null) {
                        threshold = thresholdAmount.toString();
                    }
                }
                //Handle basket-only promos (no SLINs, but threshold exists)
                if ((xSlins == null || xSlins.isEmpty()) && threshold != null && !threshold.isEmpty()) {
                    slins.add("");  // placeholder
                    String discount = !rewards.isEmpty() && rewards.get(0).get("amount") != null
                            ? rewards.get(0).get("amount").toString()
                            : "0";
                    discounts.add(discount);
                    quantities.add(quantity);
                    types.add("");
                    thresholds.add(threshold);
                    labels.add(label != null ? label : "");
                    limits.add(limit != null ? limit.toString() : "");
                    ySlins.add(null);
                    offeredProductNames.add("");
                    originalAmount.add("");
                    continue;
                }
                for (String xSlin : xSlins) {
                    if (xSlin == null || xSlin.isEmpty()) continue;

                    // Match to reward
                    Document matchedReward = rewards.get(0);
//                    for (Document reward : rewards) {
//                        List<String> rewardSlins = reward.getList("slin", String.class);
//                        if (rewardSlins != null && rewardSlins.contains(xSlin)) {
//                            matchedReward = reward;
//                            break;
//                        }
//                    }
//                    if (matchedReward == null && !rewards.isEmpty()) {
//                        matchedReward = rewards.get(0);
//                    }

                    String amount = matchedReward != null && matchedReward.get("amount") != null
                            ? matchedReward.get("amount").toString() : "";
                    String type = matchedReward != null && matchedReward.getString("type") != null
                            ? matchedReward.getString("type") : "";

                    slins.add(xSlin);
                    //xSlinsList.add(xSlin);
                    discounts.add(amount);
                    quantities.add(quantity);
                    types.add(type);
                    thresholds.add(threshold);
                    labels.add(label != null ? label : "");
                    limits.add(limit != null ? limit.toString() : "");

                    if (ySlin != null) {
                        ySlins.add(ySlin); // map each x to same ySlin
                        offeredProductNames.add(""); // placeholder, fill later
                    } else {
                        ySlins.add(null); // or "", just keep lists in sync
                        offeredProductNames.add(""); // no offer
                    }
                    // Debug log
                    System.out.println("Mapped SLIN: " + xSlin + ", amount=" + amount + ", qty=" + quantity + ", label=" + label);

                }
            }
            if (slins.isEmpty()) {
                return new PromoProductData(items, productIds, upcs,
                        discounts, quantities, types, labels, limits,originalAmount, offeredProductNames, thresholds);
            }

            System.out.println("Found promo SLINs: " + slins);

            // Now fetch matching names for SLINs
            MongoDatabase storeProductsDB = MongoDBManager.connectToDatabaseWithStoreProductsCluster_DynamicData("digital_delivery_uat");
            MongoCollection<Document> storeProducts = storeProductsDB.getCollection("store_products");

            Set<String> allSlins = new HashSet<>(slins);
          //  allSlins.addAll(conditionsSlinsY);
            for (String y : ySlins) {
                if (y != null && !y.isEmpty()) allSlins.add(y);
            }

            //FreeDelivery only slin 900222 in store_products is not having carry_status 3
            Bson storeFilter = null;
            if ((!slins.isEmpty()) && category.contains("FreeDelivery")) {
                storeFilter = Filters.and(
                        Filters.eq("store_id", storeId),
                        Filters.in("slin", allSlins)
                       // Filters.eq("country", country)
                );
            }
            else {
                storeFilter = Filters.and(
                        Filters.eq("store_id", storeId),
                        Filters.in("slin", allSlins),
                        Filters.eq("is_active", true),
                        Filters.eq("available", true),
                        Filters.eq("age_restricted", false),
                       // Filters.eq("country", country),
                        Filters.gte("availableQuantity", 4)
                );
            }


            FindIterable<Document> productDocs = storeProducts.find(storeFilter)
                    .projection(Projections.include("slin","name","price","availableQuantity"))
                    //.sort(Sorts.descending("availableQuantity"))
                    .limit(20);

//            List<Document> docs = new ArrayList<>();
//            productDocs.into(docs);

            for (Document doc : productDocs) {
                System.out.println("Retrieved document: " + doc.toJson());
            }
            for (Document doc : productDocs) {
                String slin = doc.getString("slin");
                String name = doc.getString("name");
                Object amountObj = doc.get("price");
                String amount = (amountObj != null) ? amountObj.toString() : "N/A";
                if (slin != null && name != null) {
                    slinToName.put(slin, name);
                    slinToAmount.put(slin, amount);

                }

            }
            // Replace placeholder offeredProductNames
            for (int i = 0; i < offeredProductNames.size(); i++) {
                String y = ySlins.get(i);
                String offeredName = (y != null) ? slinToName.getOrDefault(y, "") : "";
                offeredProductNames.set(i, offeredName);
            }

            // Preserve the exact order: one-to-one mapping between slin and rest
            List<String> matchedItems = new ArrayList<>();
            List<String> matchedDiscounts = new ArrayList<>();
            List<String> matchedQuantities = new ArrayList<>();
            List<String> matchedTypes = new ArrayList<>();
            List<String> matchedLabels = new ArrayList<>();
            List<String> matchedLimits = new ArrayList<>();
            List<String> matchedOriginalAmounts = new ArrayList<>();
            List<String> matchedThresholds = new ArrayList<>();
            List<String> matchedOfferedProducts = new ArrayList<>();

            for (int i = 0; i < slins.size(); i++) {
                String slin = slins.get(i);
                String name = slin != null && !slin.isEmpty() ? slinToName.getOrDefault(slin, null) : "Basket Threshold Offer";

                if (name != null) {
                    matchedItems.add(name);
                    matchedDiscounts.add(discounts.get(i));
                    matchedQuantities.add(quantities.get(i));
                    matchedTypes.add(types.get(i));
                    matchedLabels.add(labels.get(i));
                    matchedLimits.add(limits.get(i));
                    matchedThresholds.add(thresholds.get(i));
                    matchedOriginalAmounts.add(slinToAmount.getOrDefault(slin, "N/A"));
                    matchedOfferedProducts.add(offeredProductNames.get(i));
                }
            }

            System.out.println("Found matched Items " + matchedItems);
            System.out.println("Total promo items for store " + storeId + ": " + matchedItems.size());
            return new PromoProductData(matchedItems, productIds, upcs,
                    matchedDiscounts, matchedQuantities, matchedTypes, matchedLabels, matchedLimits,
                    matchedOriginalAmounts, matchedOfferedProducts, matchedThresholds);
        }

        // Handle regular (non-promo) categories
        Bson filter = Filters.and(Filters.eq("store_id", storeId), query.getFilters());
        System.out.println("Using filter: " + filter.toBsonDocument().toJson());

        MongoDatabase storeProductsDB = MongoDBManager.connectToDatabaseWithStoreProductsCluster_DynamicData("digital_delivery_uat");
        MongoCollection<Document> collection = storeProductsDB.getCollection("store_products");

        // MongoCollection<Document> collection = db.getCollection(query.getCollectionNames());
        FindIterable<Document> documents = collection.find(filter)
                .projection(query.getProjection())
                .sort(query.getSorts())
                .limit(10);

        for (Document doc : documents) {
            System.out.println("Retrieved document: " + doc.toJson());
            String name = doc.getString("name");
            Object amountObj = doc.get("price");
            String amount = (amountObj != null) ? amountObj.toString() : "N/A";


            if (name != null) {
                if (!items.contains(name) || !originalAmount.contains(amount)) {
                    items.add(name);
                    originalAmount.add(amount);
                }
            }

        }

        System.out.println("Total regular items retrieved: " + items.size());
        return new Productdata(items, Collections.emptyList(), Collections.emptyList(),originalAmount);
    }


    //fill store sheets with item name

    private void populateItemsForStore(Workbook workbook, String storeId) {
        Sheet sheet = workbook.getSheet(storeId);
        if (sheet == null) return;
        ExcelUtils excelUtils = new ExcelUtils();
        excelUtils.clearDataButKeepHaeders(sheet);

        for (int rowIdx = 1; rowIdx <= sheet.getLastRowNum(); rowIdx++) {
            Row row = sheet.getRow(rowIdx);
            if (row == null) continue;

            Cell categoryCell = row.getCell(0);
            if (categoryCell == null) continue;
            String category = categoryCell.getStringCellValue();
            Productdata data = fetchProductsFromDatabase(storeId, category);
            List<String> items = data.getItemNames();
            List<String> originalAmount = data.getOriginalAmount();

            int colIdx = 1;
            // int colIdAmount = 7; <-- REMOVED: This was the source of the index bug

            for (int i = 0; i < items.size(); i++) {
                String item = items.get(i);
                row.createCell(colIdx).setCellValue(item);
                String amount = originalAmount.get(i);
                // FIX: Original Price is now written to colIdx + 6 (the 7th column of the block)
                row.createCell(colIdx + 6).setCellValue(amount);

                if (data instanceof PromoProductData) {
                    PromoProductData promo = (PromoProductData) data;

                    String discount = i < promo.getDiscounts().size() ? promo.getDiscounts().get(i) : "";
                    String quantity = i < promo.getQuantities().size() ? promo.getQuantities().get(i) : "";
                    String label = i < promo.getLabels().size() ? promo.getLabels().get(i) : "";
                    String limit = i < promo.getLimits().size() ? promo.getLimits().get(i) : "";
                    String offered = promo.getOfferedProductNames().get(i);
                    String threshold = i < promo.getThresholds().size() ? promo.getThresholds().get(i) : "";

                    row.createCell(colIdx + 1).setCellValue(discount);         // Discount (2)
                    row.createCell(colIdx + 2).setCellValue(quantity);         // Quantity (3)
                    row.createCell(colIdx + 3).setCellValue(threshold);        // CartThreshold (4)
                    row.createCell(colIdx + 4).setCellValue(label);            // Label (5)
                    row.createCell(colIdx + 5).setCellValue(limit);            // Limit (6)

                    // colIdx + 6 is Original Price (written above)
                    row.createCell(colIdx + 7).setCellValue(offered);          // OfferedProduct (8)

                    colIdx += 8;
                    // colIdAmount +=8; <-- REMOVED
                } else {
                    colIdx += 8;
                    // colIdAmount +=8; <-- REMOVED
                }
            }
        }
    }

    // Exceute everything
    public void processAllStoresAndQueries(File inputFile, File outputFile) throws Exception {
        List<String> storeIds=getStoreIds(inputFile);

        FileInputStream fis = new FileInputStream(inputFile);
        Workbook workbook= new XSSFWorkbook(fis);
        fis.close();
        for(String storeid: storeIds){
            populateItemsForStore(workbook,storeid);
        }
        System.out.println("------------------------------------------All stores sheets are updated-------------------------------------------------");

        ExcelUtils excelUtils= new ExcelUtils();
        excelUtils.updateTestDataSheet(workbook);
        excelUtils.refineData(workbook);
        excelUtils.replaceBasketThreshold(workbook);
        FileOutputStream fos = new FileOutputStream(outputFile);
        workbook.write(fos);
        fos.close();
        workbook.close();;
        System.out.println(" ---------------------------------DATA PROCESSING COMPLETED AND TEST DATA SHEET IS UP TO DATE--------------------------------------");
    }
}
