package com.zerobase.convpay.Servise;

import com.zerobase.convpay.dto.*;
import org.springframework.stereotype.Component;

@Component

public class MoneyAdapter implements PaymentInterface{
    public MoneyUseResult use(int payamount){
        System.out.println("사용금액: "+ payamount);
        if(payamount>1000000){
            System.out.println("금액이 백만원 초과라 결제실패했습니다.");
            return MoneyUseResult.MONEY_USE_FAIL;
        }
        System.out.println("금액이 백만원 이하라 결제성공했습니다.");
        return MoneyUseResult.MONEY_USE_SUCCESS;

    }
    public MoneyUseCancelResult useCancel(int payCancelAmount){
        System.out.println("사용취고금액: "+payCancelAmount);
        if(payCancelAmount<100){
            System.out.println("금액이 백원이하라 결제취소실패했습니다.");
            return  MoneyUseCancelResult.MONEY_USE_CANCEL_FAIL;
        }
        System.out.println("금액이 백원초과라 결제취소성공했습니다.");
        return MoneyUseCancelResult.MONEY_USE_CANCEL_SUCCESS;

    }

    @Override
    public PayMethodType getPayMethodType() {
        return PayMethodType.MONEY;
    }

    @Override
    public PaymentResult payment(Integer payAmount) {
        if(use(payAmount)==MoneyUseResult.MONEY_USE_FAIL){
            return PaymentResult.PAYMENT_FAIL;
        }
        return PaymentResult.PAYMENT_SUCCESS;
    }

    @Override
    public PaymentCancelResult paymentCancel(Integer payCancelAmount) {
        if(useCancel(payCancelAmount)==MoneyUseCancelResult.MONEY_USE_CANCEL_FAIL){
            return PaymentCancelResult.PAYMENT_CANCEL_FAIL;
        }
        return PaymentCancelResult.PAYMENT_CANCEL_SUCCESS;
    }
}
