package com.co.demomobile.retotecnico.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.co.demomobile.retotecnico.userinterfaces.LoginPage.LBL_ENTER_PASSWORD;

public class EnterPasswordQuestion implements Question<Boolean> {
    @Override
    public Boolean answeredBy(Actor actor) {
        return LBL_ENTER_PASSWORD.resolveFor(actor).isVisible();
    }

    public static EnterPasswordQuestion isPresent(){
        return new EnterPasswordQuestion();
    }
}