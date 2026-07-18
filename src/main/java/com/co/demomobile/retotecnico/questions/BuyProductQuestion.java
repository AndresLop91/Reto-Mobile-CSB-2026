package com.co.demomobile.retotecnico.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.co.demomobile.retotecnico.userinterfaces.BuyProductPage.LBL_SUCCESSFUL_BUY;

public class BuyProductQuestion implements Question<Boolean> {
    @Override
    public Boolean answeredBy(Actor actor) {
        return LBL_SUCCESSFUL_BUY.resolveFor(actor).isVisible();
    }

    public static BuyProductQuestion isPresent(){
        return new BuyProductQuestion();
    }
}
