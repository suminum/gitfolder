package com.zerobase.convpay.Servise;

import com.zerobase.convpay.config.ApplicationConfig;
import com.zerobase.convpay.dto.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
//command shift T
class ConveniencePayServiceTest {
    ApplicationConfig applicationConfig= new ApplicationConfig();
    ConveniencePayService conveniencePayService =applicationConfig.conveniencePayServiceDiscountPayMethod();
    @Test
    void Pay_Success(){
     //given 할인이 들어가서 100만원 이하가 되어 성공
        PayRequest payRequest1 =new PayRequest(ConvenienceType.CU,1000001,PayMethodType.MONEY);
     //when
        //option command V :결과값을 갖는 변수를 자동으로 만들어줌
        PayResponse payResponse = conveniencePayService.pay(payRequest1);
        //then
        assertEquals(PayResult.SUCCESS,payResponse.getPayReult());
        assertEquals(700000,payResponse.getPaidAmount());

    }
    @Test
    void Pay_fail(){
        //given
        PayRequest payRequest1 =new PayRequest(ConvenienceType.CU,1000001,PayMethodType.CARD);
        //when
        //option command V :결과값을 갖는 변수를 자동으로 만들어줌
        PayResponse payResponse = conveniencePayService.pay(payRequest1);
        //then
        assertEquals(PayResult.FAIL,payResponse.getPayReult());
        assertEquals(0,payResponse.getPaidAmount());

    }

    @Test
    void PayCancel_success(){
     //given
        PayCancelrequest payCancelrequest=new PayCancelrequest(99,ConvenienceType.CU,PayMethodType.MONEY);
     //when
        PayCancelResponse payCancelResponse = conveniencePayService.paycancel(payCancelrequest);
        //then
        assertEquals(payCancelResponse.getPayCancelAmount(),0);
        assertEquals(payCancelResponse.getPayCancelResult(),PayCancelResult.PAY_CANCEL_FAIL);
    }



}