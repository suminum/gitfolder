package com.zerobase.convpay.Servise;

import com.zerobase.convpay.dto.*;
import org.springframework.stereotype.Component;

@Component

public class CardAdapter implements PaymentInterface{
    public void approval(){
        System.out.println("승인 성공");
    }
    public void authorization(){
        System.out.println("인증성공");
    }
    public CardUseResult capture(int payamount){
        if(payamount>100){
            System.out.println("카드매입이 100원이 초과되어 실패했습니다.");
            return CardUseResult.CARD_USE_FAIL;
        }
        System.out.println("카드매입금액: "+ payamount);
        System.out.println("카드매입성공");
        return CardUseResult.CARD_USE_SUCCESS;
    }
    public CardUseCancelResult captureCancel(int paycancelAmount){
        if(1000>paycancelAmount){
            System.out.println("카드매입취소가 1000미만이여서 실패했습니다.");
            return  CardUseCancelResult.CARD_USE_CANCEL_FAIL;
        }
        System.out.println("카드매입취소가 1000원 이상이여서 성공했습니다.");
        return CardUseCancelResult.CARD_USE_CANCEL_SUCCESS;
    }

    @Override
    public PayMethodType getPayMethodType() {
        return PayMethodType.CARD;
    }

    @Override
    public PaymentResult payment(Integer payAmount) {
       approval();
        authorization();
        if(capture(payAmount)==CardUseResult.CARD_USE_FAIL){
            return PaymentResult.PAYMENT_FAIL;
        }
        return PaymentResult.PAYMENT_SUCCESS;
    }

    @Override
    public PaymentCancelResult paymentCancel(Integer payCancelAmount) {
        if(captureCancel((payCancelAmount))==CardUseCancelResult.CARD_USE_CANCEL_FAIL){
            return PaymentCancelResult.PAYMENT_CANCEL_FAIL;
        }
        return PaymentCancelResult.PAYMENT_CANCEL_SUCCESS;

    }
}
