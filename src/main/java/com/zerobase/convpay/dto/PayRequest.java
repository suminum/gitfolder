package com.zerobase.convpay.dto;

public class PayRequest {
    ConvenienceType convenienceType;
    Integer Payamount;
    PayMethodType payMethodType;

    public PayRequest(ConvenienceType convenienceType, Integer payamount, PayMethodType payMethodType) {
        this.convenienceType = convenienceType;
        Payamount = payamount;
        this.payMethodType = payMethodType;
    }

    public PayMethodType getPayMethodType() {
        return payMethodType;
    }

    public void setPayMethodType(PayMethodType payMethodType) {
        this.payMethodType = payMethodType;
    }

    public ConvenienceType getConvenienceType() {
        return convenienceType;
    }

    public void setConvenienceType(ConvenienceType convenienceType) {
        this.convenienceType = convenienceType;
    }

    public Integer getPayamount() {
        return Payamount;
    }

    public void setPayamount(Integer payamount) {
        Payamount = payamount;
    }




}
