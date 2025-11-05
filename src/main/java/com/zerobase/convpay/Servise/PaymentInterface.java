package com.zerobase.convpay.Servise;

import com.zerobase.convpay.dto.PayMethodType;
import com.zerobase.convpay.dto.PaymentCancelResult;
import com.zerobase.convpay.dto.PaymentResult;

public interface PaymentInterface {
    PayMethodType getPayMethodType();

    PaymentResult payment(Integer payAmount);
    PaymentCancelResult paymentCancel(Integer payCancelAmount);
}
