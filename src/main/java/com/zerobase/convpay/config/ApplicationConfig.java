package com.zerobase.convpay.config;

import com.zerobase.convpay.ConvpayApplication;
import com.zerobase.convpay.Servise.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.HashSet;
@Configuration
@ComponentScan(basePackages ="com.zerobase.convpay" )
public class ApplicationConfig {

    //8강의
//    public ConveniencePayService conveniencePayServiceDiscountPayMethod() {
//        return new ConveniencePayService(
//                new HashSet<>(
//                        Arrays.asList(new MoneyAdapter(), new CardAdapter())//두개에 의존
//                ),
//                new DiscountByPayMethod()//의존
//                //new discountByConvenience()
//        );
//    }
}
// 이이존관계를 편결이는 모름
