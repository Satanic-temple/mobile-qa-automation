package singletondata;

import Pojo.API.stageqaprofile.StageQAProfile;

public class StageQAAccountData {
    private static final ThreadLocal<StageQAAccountData> instance = new ThreadLocal<>();

    StageQAProfile stageQAProfile;

    private StageQAAccountData(){}

    public static StageQAAccountData getInstance(){
        if(instance.get() == null){
            instance.set(new StageQAAccountData());
        }
        return instance.get();
    }

    public static void clear(){
        instance.remove();
    }

    public StageQAProfile getStageQAProfile(){
        return stageQAProfile;
    }

    public void setStageQAProfile(StageQAProfile stageQAProfile){
        this.stageQAProfile = stageQAProfile;
    }

    public String getTransactionType(){
        if(getStageQAProfile().getLastTransaction() != null){
           return getStageQAProfile().getLastTransaction().getType();
        }
        return "";
    }

    public String getTransactionID(){
        if(getStageQAProfile().getLastTransaction()!=null){
            return getStageQAProfile().getLastTransaction().getTransactionId();
        }
        return "";
    }

    public Integer getAttemptCount(){
        if(getStageQAProfile().getVerifications()!=null){
            return getStageQAProfile().getVerifications().getAttemptCount();
        }
        return null;
    }

    public String getAccountUserName() {
        return stageQAProfile.getUsername();
    }
}
