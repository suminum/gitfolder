package com.zerobase.convpay.dto;

public class PayResponse {
    Integer PaidAmount;
    PayResult payResult;

    public PayResponse(Integer paidAmount, PayResult payResult) {
        PaidAmount = paidAmount;
        this.payResult = payResult;
    }

    public Integer getPaidAmount() {
        return PaidAmount;
    }

    public void setPaidAmount(Integer paidAmount) {
        PaidAmount = paidAmount;
    }

    public PayResult getPayReult() {
        return payResult;
    }

    public void setPayReult(PayResult payReult) {
        this.payResult = payReult;
    }


    @Override
    public String toString() {
        return "PayResponse{" +
                "PaidAmount=" + PaidAmount +
                ", payResult=" + payResult +
                '}';
    }
}
