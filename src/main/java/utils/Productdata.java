package utils;

import java.util.List;

public class Productdata {
        private List<String> items;
        private List<String> productIds;
        private List<String> upcs;
        private List<String> originalAmount;

        public Productdata(List<String> items, List<String> productIds, List<String> upcs,List<String> originalAmount) {
            this.items = items;
            this.productIds = productIds;
            this.upcs = upcs;
            this.originalAmount = originalAmount;
        }

    public List<String> getItemNames() {
        return items;
    }

    public List<String> getProductIds() {
        return productIds;
    }

    public List<String> getUpcs() {
        return upcs;
    }

    public List<String> getOriginalAmount() {
        return originalAmount;
    }
}

