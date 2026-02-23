package singletondata;

import Pojo.API.memberprice.MemberPriceResponse;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class MemberPriceData {

    private static final ThreadLocal<MemberPriceData> instance = new ThreadLocal<>();

    MemberPriceResponse memberPriceResponse;

    private MemberPriceData(){}

    public static MemberPriceData getInstance(){
        if(instance.get() == null){
            instance.set(new MemberPriceData());
        }
        return instance.get();
    }

    public static void clear(){
        instance.remove();
    }

    public MemberPriceResponse getMemberPriceResponse() {
        return memberPriceResponse;
    }

    public void setMemberPriceResponse(MemberPriceResponse memberPriceResponse) {
        this.memberPriceResponse = memberPriceResponse;
    }

    public int getFuelDataMemberPriceAPI(){
        if(getMemberPriceResponse().getFuelData() !=null && !getMemberPriceResponse().getFuelData().getGrades().isEmpty()){
            return getMemberPriceResponse().getFuelData().getGrades().size();
        }
        return 0;
    }

    public String getFinalPriceLabel(){
        if(getMemberPriceResponse().getFuelData()!=null && getMemberPriceResponse().getFuelData().getGrades()!=null && !getMemberPriceResponse().getFuelData().getGrades().isEmpty()){
            return getMemberPriceResponse().getFuelData().getGrades().get(0).getFinalPriceLabel();
        }
        return "";
    }

    public String getDiscountLabel(){
        if(getMemberPriceResponse().getFuelData()!=null && getMemberPriceResponse().getFuelData().getGrades()!=null && !getMemberPriceResponse().getFuelData().getGrades().isEmpty()){
            return getMemberPriceResponse().getFuelData().getGrades().get(0).getDiscountLabel();
        }
        return "";
    }

    public Integer getDiscount(){
        if(getMemberPriceResponse().getFuelData()!=null && getMemberPriceResponse().getFuelData().getGrades()!=null && !getMemberPriceResponse().getFuelData().getGrades().isEmpty()){
            return getMemberPriceResponse().getFuelData().getGrades().get(0).getDiscount();
        }
        return 0;
    }

    public int getPromptableDiscounts(){
        if(getMemberPriceResponse().getFuelData()!=null && getMemberPriceResponse().getFuelData().getGrades()!=null &&
         !getMemberPriceResponse().getFuelData().getGrades().isEmpty() && getMemberPriceResponse().getFuelData().getGrades().get(0).getPromptableDiscounts()!=null){
            return getMemberPriceResponse().getFuelData().getGrades().get(0).getPromptableDiscounts().size();
        }
        return 0;
    }

    /**
     * Handle 7-Eleven return null
     * @return
     */

    public List<String> getOfferNamePromptableDiscounts(){
        if(getMemberPriceResponse().getFuelData()!=null && getMemberPriceResponse().getFuelData().getGrades()!=null &&
         !getMemberPriceResponse().getFuelData().getGrades().isEmpty() && getMemberPriceResponse().getFuelData().getGrades().get(0).getPromptableDiscounts()!=null){
            return getMemberPriceResponse().getFuelData().getGrades().get(0).getPromptableDiscounts().stream().map(promptableDiscount->promptableDiscount.getOfferName()).collect(Collectors.toList());
        }
        return new ArrayList<>();
    }

    public List<String> getRuleNamePromptableDiscounts(){
        if(getMemberPriceResponse().getFuelData()!=null && getMemberPriceResponse().getFuelData().getGrades()!=null &&
                !getMemberPriceResponse().getFuelData().getGrades().isEmpty() && getMemberPriceResponse().getFuelData().getGrades().get(0).getPromptableDiscounts()!=null){
            return getMemberPriceResponse().getFuelData().getGrades().get(0).getPromptableDiscounts().stream().map(promptableDiscount->promptableDiscount.getRuleName()).collect(Collectors.toList());
        }
        return new ArrayList<>();
    }

    public List<Long> getOfferIDPromptableDiscounts(){
        if(getMemberPriceResponse().getFuelData()!=null && getMemberPriceResponse().getFuelData().getGrades()!=null &&
                !getMemberPriceResponse().getFuelData().getGrades().isEmpty() && getMemberPriceResponse().getFuelData().getGrades().get(0).getPromptableDiscounts()!=null){
            return getMemberPriceResponse().getFuelData().getGrades().get(0).getPromptableDiscounts().stream().map(promptableDiscount->promptableDiscount.getOfferId()).collect(Collectors.toList());
        }
        return new ArrayList<>();
    }

    public List<String> getDiscountLabelPromptableDiscounts(){
        if(getMemberPriceResponse().getFuelData()!=null && getMemberPriceResponse().getFuelData().getGrades()!=null &&
                !getMemberPriceResponse().getFuelData().getGrades().isEmpty() && getMemberPriceResponse().getFuelData().getGrades().get(0).getPromptableDiscounts()!=null){
            return getMemberPriceResponse().getFuelData().getGrades().get(0).getPromptableDiscounts().stream().map(promptableDiscount->promptableDiscount.getOfferDiscountLabel()).collect(Collectors.toList());
        }
        return new ArrayList<>();
    }

    public List<String> getOfferExpiresFormattedPromptableDiscounts() {
        if (getMemberPriceResponse().getFuelData() != null && getMemberPriceResponse().getFuelData().getGrades() != null &&
                !getMemberPriceResponse().getFuelData().getGrades().isEmpty() && getMemberPriceResponse().getFuelData().getGrades().get(0).getPromptableDiscounts() != null &&
                !getMemberPriceResponse().getFuelData().getGrades().get(0).getPromptableDiscounts().isEmpty()) {
            return getMemberPriceResponse().getFuelData().getGrades().get(0).getPromptableDiscounts().stream()
                    .map(promptableDiscount -> {
                        if (promptableDiscount.getOfferExpires() == null) {
                            return "";
                        }
                        return Instant.ofEpochSecond(promptableDiscount.getOfferExpires())
                                .atZone(ZoneId.of("UTC"))
                                .format(DateTimeFormatter.ofPattern("MM/dd/yy"));
                    })
                    .collect(Collectors.toList());
        }
        return new ArrayList<>();
    }






    public String getOriginalStreetPriceLabel(){
        if(getMemberPriceResponse().getFuelData()!=null && getMemberPriceResponse().getFuelData().getGrades()!=null && !getMemberPriceResponse().getFuelData().getGrades().isEmpty()){
            return getMemberPriceResponse().getFuelData().getGrades().get(0).getOriginalStreetPriceLabel();
        }
        return "";
    }
    public String getGradeName(){
        if(getMemberPriceResponse().getFuelData()!=null && getMemberPriceResponse().getFuelData().getGrades()!=null && !getMemberPriceResponse().getFuelData().getGrades().isEmpty()){
            return getMemberPriceResponse().getFuelData().getGrades().get(0).getName();
        }
        return "";
    }

    public String getLockedPriceLabel(){
        if(getMemberPriceResponse().getFuelData()!=null && getMemberPriceResponse().getFuelData().getGrades()!=null && !getMemberPriceResponse().getFuelData().getGrades().isEmpty() ){
            return getMemberPriceResponse().getFuelData().getGrades().get(0).getLockedPriceLabel();
        }
        return "";
    }


    public boolean getLocakedPriceAvailable(){
        if(getMemberPriceResponse().getFuelData()!=null){
            return getMemberPriceResponse().getFuelData().getLockedPriceAvailable();
        }
        return false;
    }

    public List<String> getRuleNameOfferBreakDown(){
        if(getMemberPriceResponse().getOfferBreakdown() !=null && !getMemberPriceResponse().getOfferBreakdown().isEmpty()){
            return getMemberPriceResponse().getOfferBreakdown().stream().map(offerBreakdown->offerBreakdown.getRuleName()).collect(Collectors.toList());
        }
        return new ArrayList<>();
    }

    public List<String> getOfferDiscountLabel(){
        if(getMemberPriceResponse().getOfferBreakdown() !=null && !getMemberPriceResponse().getOfferBreakdown().isEmpty()){
            return getMemberPriceResponse().getOfferBreakdown().stream().map(offerBreakdown->offerBreakdown.getOfferDiscountLabel()).collect(Collectors.toList());
        }
        return new ArrayList<>();
    }

    public List<String> getOfferExpiresFormatted(){
        if(getMemberPriceResponse().getOfferBreakdown() !=null && !getMemberPriceResponse().getOfferBreakdown().isEmpty()){
            return getMemberPriceResponse().getOfferBreakdown().stream()
                    .map(offerBreakdown -> {
                        if(offerBreakdown.getOfferExpires() == null){
                            return "";
                        }
                        return Instant.ofEpochSecond(offerBreakdown.getOfferExpires())
                                .atZone(ZoneId.of("UTC"))
                                .format(DateTimeFormatter.ofPattern("MM/dd/yy"));
                    })
                    .collect(Collectors.toList());
        }
        return new ArrayList<>();
    }

    public String getDisclaimerText(){
        if(getMemberPriceResponse().getDisclaimerText()!=null){
            return getMemberPriceResponse().getDisclaimerText();
        }
        return "";
    }

    public String getLoyaltyPointsTitle(){
        if(getMemberPriceResponse().getLoyaltyPoints()!=null){
            return getMemberPriceResponse().getLoyaltyPoints().getTitle();
        }
        return "";
    }

    public String getLoyaltyPointsLabel(){
        if(getMemberPriceResponse().getLoyaltyPoints()!=null){
            return getMemberPriceResponse().getLoyaltyPoints().getPointsLabel();
        }
        return "";
    }




}
