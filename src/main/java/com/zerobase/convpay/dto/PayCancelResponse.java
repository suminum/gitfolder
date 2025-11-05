package com.zerobase.convpay.dto;

public class PayCancelResponse {
    Integer PayCancelAmount;
    PayCancelResult payCancelResult;
    public Integer getPayCancelAmount() {
        return PayCancelAmount;
    }

    public void setPayCancelAmount(Integer payCancelAmount) {
        PayCancelAmount = payCancelAmount;
    }

    public PayCancelResult getPayCancelResult() {
        return payCancelResult;
    }

    public void setPayCancelResult(PayCancelResult payCancelResult) {
        this.payCancelResult = payCancelResult;
    }



    public PayCancelResponse(Integer payCancelAmount, PayCancelResult payCancelResult) {
        PayCancelAmount = payCancelAmount;
        this.payCancelResult = payCancelResult;
    }

    @Override
    public String toString() {
        return "PayCancelResponse{" +
                "PayCancelAmount=" + PayCancelAmount +
                ", payCancelResult=" + payCancelResult +
                '}';
    }
}
