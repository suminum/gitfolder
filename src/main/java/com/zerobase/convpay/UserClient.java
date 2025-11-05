package com.zerobase.convpay;

import ch.qos.logback.core.encoder.JsonEscapeUtil;
import com.zerobase.convpay.Servise.ConveniencePayService;
import com.zerobase.convpay.config.ApplicationConfig;
import com.zerobase.convpay.dto.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.zip.CheckedInputStream;

public class UserClient {
    public static void main(String[] args) {////psvm??:?
        //9강의
        ApplicationContext applicationContext=
                new AnnotationConfigApplicationContext(ApplicationConfig.class);
        ConveniencePayService conveniencePayService=
                applicationContext.getBean("conveniencePayService",
                        ConveniencePayService.class);
        //8강의
        //ConveniencePayService conveniencePayService=new ConveniencePayService() 원래는 이런식으로 편결이를 직접 생성
        //생성부분 똥을 싸는 부분을 config로 옮긴듯
        //유저클라이언트에서 편결이 지정
        //8강의
//        ConveniencePayService conveniencePayService=
//                applicationConfig.conveniencePayServiceDiscountPayMethod();

        //결제
        PayRequest payRequest=new PayRequest(ConvenienceType.CU,1000000,PayMethodType.MONEY);
        PayResponse payResponse=conveniencePayService.pay(payRequest);
        System.out.println(payResponse);

        //결제취소
        PayCancelrequest payCancelrequest=new PayCancelrequest(1000,ConvenienceType.CU,PayMethodType.CARD);
        PayCancelResponse payCancelResponse = conveniencePayService.paycancel(payCancelrequest);
        System.out.println(payCancelResponse);

    }


}
