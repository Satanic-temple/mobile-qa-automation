package singletondata;

import Pojo.API.accounts.AccountsResponse;

public class AccountsData {

    private static final ThreadLocal<AccountsData> instance = new ThreadLocal<>();

    AccountsResponse accountsResponse;

    private AccountsData() {
    }

    public static AccountsData getInstance() {
        if (instance.get() == null) {
            instance.set(new AccountsData());
        }
        return instance.get();
    }
    public static void clear() {
        instance.remove();
    }

    public AccountsResponse getAccountsResponse() {
        return accountsResponse;
    }

    public void setAccountsResponse(AccountsResponse accountsResponse) {
        this.accountsResponse = accountsResponse;
    }

    public String getAccountLoyaltyID(){
        return getAccountsResponse().getLoyaltyId();
    }

    public String getMobileNumber(){
        return getAccountsResponse().getMobileNumber();
    }

    public String getDigitalID(){
        return getAccountsResponse().getDigitalId();
    }

}
