package com.zerobase.convpay.Servise;

//import com.zerobase.convpay.config.ApplicationConfig;
import com.zerobase.convpay.dto.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@Component

public class ConveniencePayService {

   private final DiscountInterface discountInterface;
  private final Map<PayMethodType,PaymentInterface> paymentInterfaceMap=new HashMap<>();
    //의존관계를 만들려면 생성자가 기본생성자가 아닌 얼규먼크를 가지고 있어야함


    public ConveniencePayService(Set<PaymentInterface> paymentInterfaceSet,
                                 //@Qualifier("discountByPayMethod")
                                 DiscountInterface discountInterface) {
        this.discountInterface = discountInterface;
        paymentInterfaceSet.forEach(i->paymentInterfaceMap.put(i.getPayMethodType(),i));
    }

//접 new해서 만들면 → 의존성이 고정 → 변경/테스트 힘듦
//외부에서 주입하면 → 유연성↑ 테스트↑ 확장성↑
//    private final MoneyAdapter moneyAdapter=new MoneyAdapter();
//    private final CardAdapter cardAdapter=new CardAdapter();
//    private final DiscountInterface discountInterface=new DiscountByConvenience(); //할인정책이 편이점이라면
//    //private final DiscountInterface discountInterface=new DiscountByPayMethod();//
//    서비스가 어떤 비즈니스 규칙을 사용하는지를 나타냄
//    ➡️ 한 번 정하면 같은 서비스 내에서 변하지 않음

    public PayResponse pay(PayRequest payRequest) {
        //PaymentInterface paymentInterface;
        //PayRequest에 따라 카드/머니가 매번 달라짐
        //실행 시점(Runtime)에 결정되는 선택 로직===> 할인정책이나 어댑터가 바뀔시 선택하는건 역할이 아니라서
        // applicationconfig 필요
//        if(payRequest.getPayMethodType()==PayMethodType.CARD){
//            paymentInterface=cardAdapter;
//        }
//        else{paymentInterface=moneyAdapter;}
        PaymentInterface paymentInterface = paymentInterfaceMap.get(payRequest.getPayMethodType());
        //걀제요청이랑 같은 paymethodtype을 인터페이스에서도 불러옴

        //할인 넣기
        Integer discountedAmount = discountInterface.getDiscountedAmount(payRequest);
        PaymentResult paymentResult = paymentInterface.payment(discountedAmount);


        //결제실패
        if (paymentResult == PaymentResult.PAYMENT_FAIL) {
            return new PayResponse(0, PayResult.FAIL);
        }
        //결제성공
        return new PayResponse(discountedAmount, PayResult.SUCCESS);

    }


    public PayCancelResponse paycancel(PayCancelrequest payCancelrequest) {
        //PaymentIbterface paymentinterface;


        PaymentInterface paymentInterface=paymentInterfaceMap.get(payCancelrequest.getPayMethodType());
        PaymentCancelResult paymentCancelResult = paymentInterface.paymentCancel(payCancelrequest.getPayCancelAmount());

        if(paymentCancelResult==PaymentCancelResult.PAYMENT_CANCEL_FAIL){
            return new PayCancelResponse(0,PayCancelResult.PAY_CANCEL_FAIL);
        }
        return new PayCancelResponse(payCancelrequest.getPayCancelAmount(),PayCancelResult.PAY_CANCEL_SUCCESS );

    }


}
