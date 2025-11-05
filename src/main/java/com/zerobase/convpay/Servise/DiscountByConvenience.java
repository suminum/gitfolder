package com.zerobase.convpay.Servise;

import com.zerobase.convpay.dto.PayRequest;
import jakarta.annotation.Priority;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
//@Primary
@Profile("test")

public class DiscountByConvenience implements DiscountInterface{
    @Override
    public Integer getDiscountedAmount(PayRequest payRequest) {
        System.out.println("discountbyconvenience called");
        switch (payRequest.getConvenienceType()){
            case GS25 -> {
                return payRequest.getPayamount()*8/10;
            }
            case SEVEN -> {
                return payRequest.getPayamount()*9/10;

            }
            case CU -> {
                return payRequest.getPayamount()*7/10;

            }

        }
        return payRequest.getPayamount();
    }
}
