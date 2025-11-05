package com.zerobase.convpay.dto;

public class PayCancelrequest {
    Integer PayCancelAmount;
    ConvenienceType convenienceType;
    PayMethodType payMethodType;

    public PayCancelrequest(Integer payCancelAmount, ConvenienceType convenienceType, PayMethodType payMethodType) {
        PayCancelAmount = payCancelAmount;
        this.convenienceType = convenienceType;
        this.payMethodType = payMethodType;
    }


    public PayMethodType getPayMethodType() {
        return payMethodType;
    }

    public void setPayMethodType(PayMethodType payMethodType) {
        this.payMethodType = payMethodType;
    }



    public Integer getPayCancelAmount() {
        return PayCancelAmount;
    }

    public void setPayCancelAmount(Integer payCancelAmount) {
        PayCancelAmount = payCancelAmount;
    }

    public ConvenienceType getConvenienceType() {
        return convenienceType;
    }

    public void setConvenienceType(ConvenienceType convenienceType) {
        this.convenienceType = convenienceType;
    }

}
