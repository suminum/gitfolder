package com.zerobase.convpay.Servise;

import com.zerobase.convpay.dto.MoneyUseCancelResult;
import com.zerobase.convpay.dto.MoneyUseResult;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MoneyAdapterTest {
    //command B 해당 원본클래스로 들어감
    MoneyAdapter moneyAdapter=new MoneyAdapter();
    @Test
    void money_use_success(){
     //given
        Integer payamount=100000;
     //when
        MoneyUseResult moneyUseResult = moneyAdapter.use(payamount);
        //then
        assertEquals(moneyUseResult,MoneyUseResult.MONEY_USE_SUCCESS);
    }
    @Test
    void money_use_cancel_success(){
     //given
        Integer payCancelAmount=101;
     //when
        MoneyUseCancelResult moneyUseCancelResult = moneyAdapter.useCancel(payCancelAmount);

        //then
        assertEquals(moneyUseCancelResult,MoneyUseCancelResult.MONEY_USE_CANCEL_SUCCESS);

    }
    @Test
    void money_use_cancel_fail(){
        //given
        Integer payCancelAmount=99;
        //when
        MoneyUseCancelResult moneyUseCancelResult = moneyAdapter.useCancel(payCancelAmount);

        //then
        assertEquals(moneyUseCancelResult,MoneyUseCancelResult.MONEY_USE_CANCEL_FAIL);

    }

}