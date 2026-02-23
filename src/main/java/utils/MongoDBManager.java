package utils;

import base.CommonActions;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
import com.mongodb.internal.connection.Cluster;
import io.restassured.response.Response;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static utils.WaitUtils.waitForSeconds;

public class MongoDBManager {
    private static MongoClient mongoClient;
    private static ThreadLocal<MongoDatabase> database = new ThreadLocal<>();

    static ThreadLocal<String> orderIdVariable= new ThreadLocal<>();

    // Initialize the MongoDB connection
    public static MongoDatabase connectToDatabase(String dbName) {
        if (mongoClient == null) {
            waitForSeconds(5);
            System.out.println("db name from Run time:::  "+dbName);
            mongoClient = MongoClients.create("mongodb+srv://" + SecretConfigReader.get("service_user").replace("\"", "")
                    + ":" + SecretConfigReader.get("service_Password").replace("\"", "")
                    + "@uat-cluster-delivery.gtfax.mongodb.net/digital_delivery_uat?retryWrites=true&w=majority"); // Change URL if needed
            waitForSeconds(10);
        }
        database.set(mongoClient.getDatabase(dbName));
        return database.get();
    }

    public static MongoDatabase connectToDatabaseWithStore_productsCluster(String dbName) {
        if (mongoClient == null) {
            mongoClient = MongoClients.create("mongodb+srv://" + SecretConfigReader.get("service_user").replace("\"", "")
                    + ":" + SecretConfigReader.get("service_Password").replace("\"", "")
                    + "@uat-cluster-stores.gtfax.mongodb.net/digital_delivery_uat?retryWrites=true&w=majority&tls=true"); // Change URL if needed
            waitForSeconds(5);
        }
        database.set(mongoClient.getDatabase(dbName));
        return database.get();
    }

    public static MongoDatabase connectToDatabaseWithStoreProductsCluster_DynamicData(String dbName) {
        MongoClient mongoClient1 = MongoClients.create("mongodb+srv://" + SecretConfigReader.get("service_user").replace("\"", "")
                + ":" + SecretConfigReader.get("service_Password").replace("\"", "")
                + "@uat-cluster-stores.gtfax.mongodb.net/digital_delivery_uat?retryWrites=true&w=majority&tls=true"); // Change URL if needed
        waitForSeconds(2);
        return mongoClient1.getDatabase(dbName);
    }

    public static MongoDatabase connectToDatabaseForRestuarent(String dbName) {
        if (mongoClient == null) {
            mongoClient = MongoClients.create("mongodb+srv://" + SecretConfigReader.get("service_user").replace("\"", "")
                    + ":" + SecretConfigReader.get("service_Password").replace("\"", "")
                    + "@7mp-uat.gtfax.mongodb.net/"); // Change URL if needed
            waitForSeconds(5);

        }
        database.set(mongoClient.getDatabase(dbName));
        return database.get();
    }

    // Get MongoDB collection
    public static MongoCollection<Document> getCollection(String collectionName) {
        return database.get().getCollection(collectionName);
    }

    // Find a document based on a key-value pair
    public static Document findDocument(String collectionName, String key, String value) {
        MongoCollection<Document> collection = getCollection(collectionName);
        waitForSeconds(5);
        Reporter.writeLog("✔ Successfully retrieved collection: " + collectionName);
        Reporter.writeLog("✔ Document fetched from DB: " + collection.find(new Document(key, value)).first());
        return collection.find(new Document(key, value)).first();
    }

    public static Document findDocumentUsingQuery(String collectionName, Bson query) {
        MongoCollection<Document> collection1 = getCollection(collectionName);
        waitForSeconds(3);
        String queryStr = query.toBsonDocument(
                Document.class,
                MongoClientSettings.getDefaultCodecRegistry()
        ).toJson();
        Reporter.writeLog("Executing Query on collection '" + collectionName + "': " + queryStr);
        return collection1.find(query).first();
    }

    // Insert a document into a collection
    public static void insertDocument(String collectionName, Document document) {
        getCollection(collectionName).insertOne(document);
    }

    // Update a document in a collectio
    public static void updateDocument(String collectionName, String key, String value, Document updatedData) {
        getCollection(collectionName).updateOne(new Document(key, value), new Document("$set", updatedData));
    }

    // Fetch a specific field's value from a document
    public static Object getFieldValue(String collectionName, String queryField, String queryValue, String targetField) {
        MongoCollection<Document> collection = getCollection(collectionName);

// Find the document based on the query field
        Document document = collection.find(new Document(queryField, queryValue)).first();

// Return the field value if found
        return (document != null) ? document.get(targetField) : null;
    }

    // Close MongoDB connection
    public static void closeConnection() {
        if (mongoClient != null) {
            mongoClient.close();
            mongoClient = null;
        }
    }

    public static FindIterable<Document> findDocumentsUsingQuery(String collectionName, Bson query) {
        MongoCollection<Document> collection1 = getCollection(collectionName);
        waitForSeconds(5);
        return collection1.find(query);
    }

    public static void validateOrderInfo(String orderIdVar, String orderStatus, String substitution_eligible, String product_oos_option) {
        waitForSeconds(10);
        orderIdVariable.set(RunTimeData.getData(orderIdVar, String.class));
        MongoDBManager.connectToDatabase("digital_delivery_uat");
        Document order = MongoDBManager.findDocument("orders", "order_id", orderIdVariable.get());
        String order_status = order.getString("order_status");
        Double totalPrice = order.getDouble("total");

        List<Document> items = (List<Document>) order.get("items");
        Assert.assertNotNull(items);
        if (items != null && !items.isEmpty()) {
            Reporter.writeLog("Validating " + items.size() + " items in the order");
            for (int i = 0; i < items.size(); i++) {
                Document item = items.get(i);
                String itemName = item.getString("name");
                String upc = item.getString("upc");
                Integer quantity = item.getInteger("quantity");
                Double price = item.getDouble("price");
                String substitutionEligible = item.getString("substitution_eligible");
                String oos_option = item.getString("product_oos_option");

                Reporter.writeLog("Item " + (i + 1) + ":");
                Reporter.writeLog("- name: " + itemName);
                Reporter.writeLog("- UPC: " + upc);
                Reporter.writeLog("- Quantity: " + quantity);
                Reporter.writeLog("- Price: " + price);

                Assert.assertEquals(order_status, orderStatus);
                Assert.assertEquals(substitutionEligible, substitution_eligible);
                Assert.assertEquals(oos_option, product_oos_option);
            }
        } else {
            Reporter.writeLog(" No items found in the order.");
        }
        Reporter.writeLog("validated order info from orders collection");
    }

    public static Map<String, Object> getProductDetailsByNameWithQuantity(String productName, String store, int qty) {
        MongoDBManager.connectToDatabaseWithStore_productsCluster("digital_delivery_uat");
        Bson query = Filters.and(Filters.regex("name", "^" + productName, "i"),
                Filters.eq("store_id", store));
        Document doc = MongoDBManager.findDocumentUsingQuery("store_products", query);
        if (doc != null) {
            Map<String, Object> item = new HashMap<>();
            item.put("department_id", doc.getString("department_id"));
            item.put("is_free_item", false);
            item.put("item_id", doc.getString("product_id"));
            item.put("item_type", "retail");
            item.put("name", doc.getString("name"));
            item.put("price", doc.getInteger("price"));
            item.put("qty", qty);
            item.put("slin", doc.getString("slin"));
            item.put("upc", doc.getString("upc"));
            return item;
        } else {
            return null;
        }
    }

    public static Map<String, Object> getProductDetailsByName(String productName, String store) {
        MongoDBManager.connectToDatabaseWithStore_productsCluster("digital_delivery_uat");
        Bson query;
        if (productName.equalsIgnoreCase("Monster Energy")) {
            query = Filters.and(Filters.eq("name", productName),
                    Filters.eq("store_id", store));
        } else {
            query = Filters.and(Filters.regex("name", "^" + productName, "i"),
                    Filters.eq("store_id", store));
        }
        Document doc = MongoDBManager.findDocumentUsingQuery("store_products", query);
        if (doc != null) {
            Map<String, Object> item = new HashMap<>();
            item.put("department_id", doc.getString("department_id"));
            item.put("is_free_item", false);
            item.put("item_id", doc.getString("product_id"));
            item.put("item_type", "retail");
            item.put("name", doc.getString("name"));
            item.put("price", doc.getInteger("price"));
            item.put("qty", 1);
            item.put("slin", doc.getString("slin"));
            item.put("upc", doc.getString("upc"));
            return item;
        } else {
            return null;
        }
    }

    public static Map<String, Object> getOrderNumberAndTransSeqNumber(String orderIdNum, String store) {
        System.out.println("Order ID  ::: " + RunTimeData.getData(orderIdNum, String.class));
        orderIdVariable.set(RunTimeData.getData(orderIdNum, String.class));
        waitForSeconds(10);
        Reporter.writeLog("orderIdVariable: " + orderIdVariable.get());
        mongoClient = MongoClients.create("mongodb+srv://" + SecretConfigReader.get("service_user").replace("\"", "")
                + ":" + SecretConfigReader.get("service_Password").replace("\"", "")
                + "@uat-cluster-delivery.gtfax.mongodb.net/digital_delivery_uat?retryWrites=true&w=majority");
        MongoDBManager.connectToDatabase("digital_delivery_uat");
        Document doc = MongoDBManager.findDocument("orders", "order_id", orderIdVariable.get());
        waitForSeconds(2);
            Reporter.writeLog("Query document ::: " + doc);
            if (doc != null) {
                Map<String, Object> item = new HashMap<>();
                item.put("OrderStatus", doc.getString("order_type"));
                item.put("OrderId", doc.getString("order_id"));
                item.put("StoreId", doc.getString("store_id"));
                item.put("created_Date", doc.getDate("created_at"));
                Reporter.writeLog("Items to put into the map:::" + item);
                return item;
            } else {
                Reporter.writeLog("No document found for given OrderId + StoreId");
                return null;
            }
        }
    }
