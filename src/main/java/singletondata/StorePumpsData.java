package singletondata;

import Pojo.API.storepumps.PreSetValue;
import Pojo.API.storepumps.StorePumpsResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StorePumpsData {

    private static final ThreadLocal<StorePumpsData> instance = new ThreadLocal<>();

    StorePumpsResponse storePumpsResponse;

    private StorePumpsData(){}

    public static StorePumpsData getInstance(){
        if(instance.get() == null){
            instance.set(new StorePumpsData());
        }
        return instance.get();
    }

    public static void clear(){
        instance.remove();
    }

    public StorePumpsResponse getStorePumpsResponse() {
        return storePumpsResponse;
    }

    public void setStorePumpsResponse(StorePumpsResponse storePumpsResponse) {
        this.storePumpsResponse = storePumpsResponse;
    }

    public Integer getStoreID(){
        return getStorePumpsResponse().getId();
    }

    public int getStoresPumps(){
        if(!getStorePumpsResponse().getFuelPumps().isEmpty() && getStorePumpsResponse().getFuelPumps()!=null){
            return getStorePumpsResponse().getFuelPumps().size();
        }
        return 0;
    }

    public int getStoresPumpsFuelData(){
        if(getStorePumpsResponse().getFuelData() != null && !getStorePumpsResponse().getFuelData().getGrades().isEmpty() && getStorePumpsResponse().getFuelData().getGrades()!=null){
            return getStorePumpsResponse().getFuelData().getGrades().size();
        }
        return 0;
    }

    public List<String> getPreSetLabel(){
        if(getStorePumpsResponse().getPreSetValues().isEmpty()|| getStorePumpsResponse().getPreSetValues()!=null){
            return getStorePumpsResponse().getPreSetValues().stream().map(label->label.getLabel()).collect(Collectors.toList());
        }
        return new ArrayList<>();
    }


    public String getStoresPumpsDiscountLabel() {
        if(getStorePumpsResponse().getFuelData()!=null && getStorePumpsResponse().getFuelData().getGrades().size()>0){
            return getStorePumpsResponse().getFuelData().getGrades().get(0).getDiscountLabel();
        }
        return "N/A";
    }

    public String getStoresPumpFinalPriceLabel() {
        if(getStorePumpsResponse().getFuelData()!=null && getStorePumpsResponse().getFuelData().getGrades().size()>0){
            return getStorePumpsResponse().getFuelData().getGrades().get(0).getFinalPriceLabel();
        }
        return "N/A";
    }

    public String getStorePumpsGradeName(){
        if(getStorePumpsResponse().getFuelData()!=null && getStorePumpsResponse().getFuelData().getGrades().size()>0){
            return getStorePumpsResponse().getFuelData().getGrades().get(0).getName();
        }
        return "N/A";
    }

    public String getOriginalStreetPriceLabel(){
        if(getStorePumpsResponse().getFuelData()!=null && getStorePumpsResponse().getFuelData().getGrades().size()>0){
            return getStorePumpsResponse().getFuelData().getGrades().get(0).getOriginalStreetPriceLabel();
        }
        return "N/A";
    }

    public List<String> getRuleNameStoresPumpFuelOfferBreakDown(){
        if(!getStorePumpsResponse().getFuelOfferBreakDown().isEmpty() || getStorePumpsResponse().getFuelOfferBreakDown()!=null){
            return getStorePumpsResponse().getFuelOfferBreakDown().stream().map(rule_name->rule_name.getRuleName()).collect(Collectors.toList());
        }
        return new ArrayList<>();
    }

    public List<String> getOfferDiscountLabelStoresPumpFuelOfferBreakDown(){
        if(!getStorePumpsResponse().getFuelOfferBreakDown().isEmpty() || getStorePumpsResponse().getFuelOfferBreakDown()!=null){
            return getStorePumpsResponse().getFuelOfferBreakDown().stream().map(discount_label->discount_label.getOfferDiscountLabel()).collect(Collectors.toList());
        }
        return new ArrayList<>();
    }

    public Integer getFuelOfferBreakDownSize(){
        if(!getStorePumpsResponse().getFuelOfferBreakDown().isEmpty() || getStorePumpsResponse().getFuelOfferBreakDown()!=null){
            return getStorePumpsResponse().getFuelOfferBreakDown().size();
        }
        return 0;
    }


    public String getStorePumpDisclaimerText() {
        if(getStorePumpsResponse().getDisclaimerText()!=null){
            return getStorePumpsResponse().getDisclaimerText();
        }
        return "";
    }

    public List<String> getPreSetValuesFromStoresPumps(){
        if(getStorePumpsResponse().getPreSetValues().isEmpty() && getStorePumpsResponse().getPreSetValues()!=null){
            return getStorePumpsResponse().getPreSetValues().stream().map(pre_set_values->pre_set_values.getLabel()).collect(Collectors.toList());
        }
        return new ArrayList<>();
    }

}
