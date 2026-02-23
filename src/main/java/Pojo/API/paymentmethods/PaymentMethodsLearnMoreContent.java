package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

public class PaymentMethodsLearnMoreContent {

    @SerializedName("isWalletActivated")
    private Boolean isWalletActivated;

    @SerializedName("isCashbackWalletActivated")
    private Boolean isCashbackWalletActivated;

    @SerializedName("cashbackWallet")
    private LearnMoreWalletSection cashbackWallet;

    @SerializedName("wallet")
    private LearnMoreWalletSection wallet;

    public Boolean getIsWalletActivated() {
        return isWalletActivated;
    }

    public void setIsWalletActivated(Boolean walletActivated) {
        isWalletActivated = walletActivated;
    }

    public Boolean getIsCashbackWalletActivated() {
        return isCashbackWalletActivated;
    }

    public void setIsCashbackWalletActivated(Boolean cashbackWalletActivated) {
        isCashbackWalletActivated = cashbackWalletActivated;
    }

    public LearnMoreWalletSection getCashbackWallet() {
        return cashbackWallet;
    }

    public void setCashbackWallet(LearnMoreWalletSection cashbackWallet) {
        this.cashbackWallet = cashbackWallet;
    }

    public LearnMoreWalletSection getWallet() {
        return wallet;
    }

    public void setWallet(LearnMoreWalletSection wallet) {
        this.wallet = wallet;
    }
}
