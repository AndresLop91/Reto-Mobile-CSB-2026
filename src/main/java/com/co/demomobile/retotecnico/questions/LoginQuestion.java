package com.co.demomobile.retotecnico.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.co.demomobile.retotecnico.userinterfaces.LoginPage.LBL_USERNAME;

public class LoginQuestion implements Question<Boolean> {
    @Override
    public Boolean answeredBy(Actor actor) {
        return LBL_USERNAME.resolveFor(actor).isVisible();
    }

    public static LoginQuestion isPresent(){
        return new LoginQuestion();
    }
}