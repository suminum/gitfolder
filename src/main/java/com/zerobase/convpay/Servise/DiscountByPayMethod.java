package com.zerobase.convpay.Servise;

import com.zerobase.convpay.dto.PayRequest;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("production")
public class DiscountByPayMethod implements DiscountInterface{
    @Override
    public Integer getDiscountedAmount(PayRequest payRequest) {
        System.out.println("discountByPaymethod called");
        switch (payRequest.getPayMethodType()){
            case CARD -> {
             return payRequest.getPayamount();}
            case MONEY -> {
                return payRequest.getPayamount()*7/10;
            }

        }
        return payRequest.getPayamount();
    }
}
