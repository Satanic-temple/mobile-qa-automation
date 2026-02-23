package utils;

import java.util.ArrayList;
import java.util.List;

public class ScenarioContext {
    public static ThreadLocal<List<String>> products= ThreadLocal.withInitial(ArrayList::new);
    private  static ThreadLocal<List<String>> storeIds= ThreadLocal.withInitial(ArrayList::new);
    private  static ThreadLocal<List<String>> originalPrices= ThreadLocal.withInitial(ArrayList::new);
    private  static ThreadLocal<List<String>> promolabels= ThreadLocal.withInitial(ArrayList::new);
    private  static ThreadLocal<List<String>> quantity= ThreadLocal.withInitial(ArrayList::new);
    private  static ThreadLocal<List<String>> discounts= ThreadLocal.withInitial(ArrayList::new);
    private  static ThreadLocal<List<String>> cartThresolds= ThreadLocal.withInitial(ArrayList::new);
    private  static ThreadLocal<List<String>> offeredProducts= ThreadLocal.withInitial(ArrayList::new);
    private  static ThreadLocal<List<String>> limits= ThreadLocal.withInitial(ArrayList::new);

    public static List<String> getProducts() {
        return products.get();
    }

    public static void setProducts(List<String> productList) {
        products.set(productList);
    }

    public static List<String> getStoreIds() {
        return storeIds.get();
    }

    public static void setStoreIds(List<String> storeIdList) {
     storeIds.set(storeIdList);
    }
    public static List<String> getOriginalPrices() {
        return originalPrices.get();
    }

    public static void setOriginalPrices(List<String> originalPricesList) {
        originalPrices.set(originalPricesList);
    }

    public static List<String> getLabel() {
        return promolabels.get();
    }
    public static void setLabel(List<String> labelList) {
         promolabels.set(labelList);
    }

    public static List<String> getQuantities() {
        return quantity.get();
    }
    public static void setQuantity(List<String> quantityList) {
        quantity.set(quantityList);
    }

    public static List<String> getDiscounts() {
        return discounts.get();
    }
    public static void setDiscount(List<String> discountsList) {
        discounts.set(discountsList);
    }

    public static List<String> getCarthThresolds() {
        return cartThresolds.get();
    }
    public static void setCartThreshold(List<String> cartThresholdList) {
        cartThresolds.set(cartThresholdList);
    }
    public static List<String> getOfferedProducts() {
        return offeredProducts.get();
    }
    public static void setOfferedProduct(List<String> offeredProductList) {
        offeredProducts.set(offeredProductList);
    }

    public static List<String> getLimits() {
        return limits.get();
    }
    public static void setLimit(List<String> limitList) {
        limits.set(limitList);
    }

    public enum PaymentType {
        EBT,
        CREDIT_CARD,
        WALLET_7ELEVEN,
        CASH_7ELEVEN
    }

    private static List<PaymentType> selectedPayments = new ArrayList<>();

    public static void addPayment(PaymentType type) {
        if (!selectedPayments.contains(type)) {
            selectedPayments.add(type);
        }
    }

    public static List<PaymentType> getSelectedPayments() {
        return selectedPayments;
    }

    public void clearPayments() {
        selectedPayments.clear();
    }

}
