package com.zerobase.convpay.Servise;

import com.zerobase.convpay.dto.ConvenienceType;
import com.zerobase.convpay.dto.PayMethodType;
import com.zerobase.convpay.dto.PayRequest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiscountByPayMethodTest {
    DiscountByPayMethod discountByPayMethod=new DiscountByPayMethod();//밖에서 new 객체호출
    @Test
    void discountedByPaymethod(){
     //given
        PayRequest payRequestc= new PayRequest(ConvenienceType.SEVEN,1000, PayMethodType.CARD);
        PayRequest payRequestm= new PayRequest(ConvenienceType.SEVEN,1000, PayMethodType.MONEY);

     //when
        Integer discountedAmountm= discountByPayMethod.getDiscountedAmount(payRequestm);
        Integer discountedAmountc= discountByPayMethod.getDiscountedAmount(payRequestc);


        //then
        assertEquals(700,discountedAmountm);
        assertEquals(1000,discountedAmountc);


    }

}