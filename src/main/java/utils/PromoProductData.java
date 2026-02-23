package utils;

import java.util.List;

public class PromoProductData extends Productdata {
    private List<String> discounts;
    private List<String> quantities;
    private List<String> types;
    private List<String> labels;
    private List<String> limits;
    private List<String> offeredProductNames;
    private List<String> thresholds;

    public PromoProductData(List<String> itemNames, List<String> productIds, List<String> upcs,
                            List<String> discounts, List<String> quantities,
                            List<String> types, List<String> labels, List<String> limits,List<String> originalAmount, List<String> offeredProductNames, List<String> thresholds) {
        super(itemNames, productIds, upcs,originalAmount);
        this.discounts = discounts;
        this.quantities = quantities;
        this.types = types;
        this.labels = labels;
        this.limits = limits;
        this.offeredProductNames = offeredProductNames;
        this.thresholds = thresholds;
    }

    public List<String> getDiscounts() { return discounts; }
    public List<String> getQuantities() { return quantities; }
    public List<String> getTypes() { return types; }
    public List<String> getLabels() { return labels; }
    public List<String> getLimits() { return limits; }
    public List<String> getOfferedProductNames() {
        return offeredProductNames;
    }
    public List<String> getThresholds() {
        return thresholds;
    }
}
