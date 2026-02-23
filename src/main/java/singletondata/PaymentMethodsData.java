package singletondata;

import Pojo.API.paymentmethods.PaymentMethodsResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PaymentMethodsData {

    private static final ThreadLocal<PaymentMethodsData> instance = new ThreadLocal<>();
    PaymentMethodsResponse paymentMethodsResponse;

    private PaymentMethodsData() {}

    public static PaymentMethodsData getInstance(){
        if(instance.get() == null){
            instance.set(new PaymentMethodsData());
        }
        return instance.get();
    }

    public static void clear(){
        instance.remove();
    }

    public PaymentMethodsResponse getPaymentMethodsResponse(){
        return paymentMethodsResponse;
    }

    public void setPaymentMethodsResponse(PaymentMethodsResponse paymentMethodsResponse){
        this.paymentMethodsResponse = paymentMethodsResponse;
    }


    public String getDefaultPaymentMethod() {
        if(getPaymentMethodsResponse().getDefaultPaymentMethod()!=null){
            return getPaymentMethodsResponse().getDefaultPaymentMethod().getPaymentMode();
        }
        return null;
    }

    public List<String> getStripsCardsNumber() {
        if(!getPaymentMethodsResponse().getPaymentMethods().getStripe().isEmpty() && getPaymentMethodsResponse().getPaymentMethods().getStripe()!=null){
           return getPaymentMethodsResponse().getPaymentMethods().getStripe().stream().map(stripe->stripe.getLast4()).collect(Collectors.toList());
        }
        return new ArrayList<>();
    }

    public Integer getStripsSize() {
        if(!getPaymentMethodsResponse().getPaymentMethods().getStripe().isEmpty() && getPaymentMethodsResponse().getPaymentMethods().getStripe()!=null){
            return getPaymentMethodsResponse().getPaymentMethods().getStripe().size();
        }
        return 0;
    }

    public Integer getWalletSize(){
        if(getPaymentMethodsResponse().getPaymentMethods().getWallet()!=null & !getPaymentMethodsResponse().getPaymentMethods().getWallet().isEmpty()){
            return getPaymentMethodsResponse().getPaymentMethods().getWallet().size();
        }
        return null;
    }

    public String getWalletPromo(){
        return getPaymentMethodsResponse().getWalletPromo();
    }

    public List<Integer> getStripsCardsExpiryMonth() {
        if(!getPaymentMethodsResponse().getPaymentMethods().getStripe().isEmpty() && getPaymentMethodsResponse().getPaymentMethods().getStripe()!=null){
            return getPaymentMethodsResponse().getPaymentMethods().getStripe().stream().map(stripe->stripe.getExpMonth()).collect(Collectors.toList());
        }
        return null;
    }

    public List<Integer> getStripsCardsExpiryYear() {
        if(!getPaymentMethodsResponse().getPaymentMethods().getStripe().isEmpty() && getPaymentMethodsResponse().getPaymentMethods().getStripe()!=null){
            return getPaymentMethodsResponse().getPaymentMethods().getStripe().stream().map(stripe->stripe.getExpYear()).collect(Collectors.toList());
        }
        return null;
    }

    public String getWalletBalance(){
        if(!getPaymentMethodsResponse().getPaymentMethods().getWallet().isEmpty() && getPaymentMethodsResponse().getPaymentMethods().getWallet()!=null){
            return getPaymentMethodsResponse().getPaymentMethods().getWallet().get(0).getBalanceLabel();
        }
        return null;
    }

    public Integer getWalletBalanceInInt(){
        if(!getPaymentMethodsResponse().getPaymentMethods().getWallet().isEmpty() && getPaymentMethodsResponse().getPaymentMethods().getWallet()!=null){
            return getPaymentMethodsResponse().getPaymentMethods().getWallet().get(0).getBalance();
        }
        return null;
    }





}
