package Pojo.API.appconfig;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Fuel{
    @SerializedName("pre_auth_amount")
    private Integer preAuthAmount;

    @SerializedName("minimum_payable_value_for_digital_wallet")
    private Integer minimumPayableValueForDigitalWallet;
    @SerializedName("fuel_in_progress_timed_out")
    
    private Integer fuelInProgressTimedOut;
    @SerializedName("carwash_in_progress_screen_duration")
    
    private Integer carwashInProgressScreenDuration;
    @SerializedName("free_carwash_offer_id")
    
    private String freeCarwashOfferId;
    @SerializedName("fuel_wallet_minimum_reload_amount")

    private Integer fuelWalletMinimumReloadAmount;
    @SerializedName("fuel_transaction_status_timedout")

    private Integer fuelTransactionStatusTimedout;
    @SerializedName("fuel_store_search_radius")

    private List<Integer> fuelStoreSearchRadius;
    @SerializedName("loyalty_lite_payment_alert")

    private Integer loyaltyLitePaymentAlert;
    @SerializedName("program_gallon_limit")
    private Integer programGallonLimit;
    @SerializedName("store_limit")
    private Integer storeLimit;
    @SerializedName("fuel_services_filters")
    private FuelServicesFilters fuelServicesFilters;
    @SerializedName("fuel_loyalty_lite_points")
    private Integer fuelLoyaltyLitePoints;
    @SerializedName("price_lock_all_grades_enabled")
    private Boolean priceLockAllGradesEnabled;

	public int getMinimumPayableValueForDigitalWallet(){
		return minimumPayableValueForDigitalWallet;
	}

	public int getFuelInProgressTimedOut(){
		return fuelInProgressTimedOut;
	}

	public int getFuelWalletMinimumReloadAmount(){
		return fuelWalletMinimumReloadAmount;
	}

	public boolean isPriceLockAllGradesEnabled(){
		return priceLockAllGradesEnabled;
	}

	public int getLoyaltyLitePaymentAlert(){
		return loyaltyLitePaymentAlert;
	}

	public int getProgramGallonLimit(){
		return programGallonLimit;
	}

	public int getPreAuthAmount(){
		return preAuthAmount;
	}

	public int getStoreLimit(){
		return storeLimit;
	}

	public int getCarwashInProgressScreenDuration(){
		return carwashInProgressScreenDuration;
	}

	public int getFuelTransactionStatusTimedout(){
		return fuelTransactionStatusTimedout;
	}

	public int getFuelLoyaltyLitePoints(){
		return fuelLoyaltyLitePoints;
	}

	public List<Integer> getFuelStoreSearchRadius(){ return fuelStoreSearchRadius;
	}

	public String getFreeCarwashOfferId(){
		return freeCarwashOfferId;
	}

	public FuelServicesFilters getFuelServicesFilters(){
		return fuelServicesFilters;
	}

    public void setMinimumPayableValueForDigitalWallet(int minimumPayableValueForDigitalWallet) {
        this.minimumPayableValueForDigitalWallet = minimumPayableValueForDigitalWallet;
    }

    public void setFuelInProgressTimedOut(int fuelInProgressTimedOut) {
        this.fuelInProgressTimedOut = fuelInProgressTimedOut;
    }

    public void setFuelWalletMinimumReloadAmount(int fuelWalletMinimumReloadAmount) {
        this.fuelWalletMinimumReloadAmount = fuelWalletMinimumReloadAmount;
    }

    public void setPriceLockAllGradesEnabled(boolean priceLockAllGradesEnabled) {
        this.priceLockAllGradesEnabled = priceLockAllGradesEnabled;
    }

    public void setLoyaltyLitePaymentAlert(int loyaltyLitePaymentAlert) {
        this.loyaltyLitePaymentAlert = loyaltyLitePaymentAlert;
    }

    public void setProgramGallonLimit(int programGallonLimit) {
        this.programGallonLimit = programGallonLimit;
    }

    public void setPreAuthAmount(int preAuthAmount) {
        this.preAuthAmount = preAuthAmount;
    }

    public void setStoreLimit(int storeLimit) {
        this.storeLimit = storeLimit;
    }

    public void setCarwashInProgressScreenDuration(int carwashInProgressScreenDuration) {
        this.carwashInProgressScreenDuration = carwashInProgressScreenDuration;
    }

    public void setFuelTransactionStatusTimedout(int fuelTransactionStatusTimedout) {
        this.fuelTransactionStatusTimedout = fuelTransactionStatusTimedout;
    }

    public void setFuelLoyaltyLitePoints(int fuelLoyaltyLitePoints) {
        this.fuelLoyaltyLitePoints = fuelLoyaltyLitePoints;
    }

    public void setFuelStoreSearchRadius(List<Integer> fuelStoreSearchRadius) {
        this.fuelStoreSearchRadius = fuelStoreSearchRadius;
    }

    public void setFreeCarwashOfferId(String freeCarwashOfferId) {
        this.freeCarwashOfferId = freeCarwashOfferId;
    }

    public void setFuelServicesFilters(FuelServicesFilters fuelServicesFilters) {
        this.fuelServicesFilters = fuelServicesFilters;
    }
}
