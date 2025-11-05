package com.zerobase.convpay.Servise;

import com.zerobase.convpay.dto.ConvenienceType;
import com.zerobase.convpay.dto.PayMethodType;
import com.zerobase.convpay.dto.PayRequest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiscountByConvenienceTest {
    DiscountByConvenience discountByConvenience=new DiscountByConvenience();
    @Test
    void discountByConvenience(){

     //given
        PayRequest payRequest=new PayRequest(ConvenienceType.CU,1000, PayMethodType.CARD);
     //when
        Integer discountedAmount = discountByConvenience.getDiscountedAmount(payRequest);

        //then
        assertEquals(700,discountedAmount);
    }

}