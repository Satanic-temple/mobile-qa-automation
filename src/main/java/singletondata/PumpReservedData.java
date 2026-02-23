package singletondata;

import Pojo.API.pumpreserved.PumpReservedResponse;
import Pojo.API.pumpreserved.TransactionDetails;

public class PumpReservedData {

    private static final ThreadLocal<PumpReservedData> instance = new ThreadLocal<>();

    PumpReservedResponse pumpReservedResponse;

    private PumpReservedData(){}

    public static PumpReservedData getInstance(){
        if(instance.get() == null){
            instance.set(new PumpReservedData());
        }
        return instance.get();
    }

    public static void clear(){
        instance.remove();
    }

    public PumpReservedResponse getPumpReservedResponse() {
        return pumpReservedResponse;
    }

    public void setPumpReservedResponse(PumpReservedResponse pumpReservedResponse) {
        this.pumpReservedResponse = pumpReservedResponse;
    }

    public String getStatus() {
        if (getPumpReservedResponse() != null) {
            return getPumpReservedResponse().getStatus();
        }
        return null;
    }

    public String getLoyaltyId() {
        if (getPumpReservedResponse() != null) {
            return getPumpReservedResponse().getLoyaltyId();
        }
        return null;
    }

    public String getFuelTransactionId() {
        if (getPumpReservedResponse() != null) {
            return getPumpReservedResponse().getFuelTransactionId();
        }
        return null;
    }

    public TransactionDetails getTransactionDetails(){
        if(getPumpReservedResponse() != null && getPumpReservedResponse().getTransactionDetails() != null){
            return getPumpReservedResponse().getTransactionDetails();
        }
        return null;
    }

    public boolean hasTransactionDetails(){
        return getPumpReservedResponse() != null && getPumpReservedResponse().getTransactionDetails() != null;
    }
}
