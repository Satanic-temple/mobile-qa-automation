package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

public class Services {
    @SerializedName("mobile_fuel_pay")
    private MobileFuelPay mobileFuelPay;

    @SerializedName("digital_wallet")
    private DigitalWallet digitalWallet;

    @SerializedName("delivery")
    private Delivery delivery;

    @SerializedName("mobile_carwash_pay")
    private MobileCarwashPay mobileCarwashPay;

    @SerializedName("ev")
    private Ev ev;

    @SerializedName("price_lock")
    private PriceLock priceLock;

    @SerializedName("mobile_checkout")
    private MobileCheckout mobileCheckout;

    public MobileFuelPay getMobileFuelPay() {
        return mobileFuelPay;
    }

    public void setMobileFuelPay(MobileFuelPay mobileFuelPay) {
        this.mobileFuelPay = mobileFuelPay;
    }

    public DigitalWallet getDigitalWallet() {
        return digitalWallet;
    }

    public void setDigitalWallet(DigitalWallet digitalWallet) {
        this.digitalWallet = digitalWallet;
    }

    public Delivery getDelivery() {
        return delivery;
    }

    public void setDelivery(Delivery delivery) {
        this.delivery = delivery;
    }

    public MobileCarwashPay getMobileCarwashPay() {
        return mobileCarwashPay;
    }

    public void setMobileCarwashPay(MobileCarwashPay mobileCarwashPay) {
        this.mobileCarwashPay = mobileCarwashPay;
    }

    public Ev getEv() {
        return ev;
    }

    public void setEv(Ev ev) {
        this.ev = ev;
    }

    public PriceLock getPriceLock() {
        return priceLock;
    }

    public void setPriceLock(PriceLock priceLock) {
        this.priceLock = priceLock;
    }

    public MobileCheckout getMobileCheckout() {
        return mobileCheckout;
    }

    public void setMobileCheckout(MobileCheckout mobileCheckout) {
        this.mobileCheckout = mobileCheckout;
    }
}
