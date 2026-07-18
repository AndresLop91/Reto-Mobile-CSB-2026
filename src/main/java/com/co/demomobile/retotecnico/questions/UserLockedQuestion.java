package com.co.demomobile.retotecnico.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.co.demomobile.retotecnico.userinterfaces.LoginPage.LBL_USER_LOCKED;

public class UserLockedQuestion implements Question<Boolean> {
    @Override
    public Boolean answeredBy(Actor actor) {
        return LBL_USER_LOCKED.resolveFor(actor).isVisible();
    }

    public static UserLockedQuestion isPresent(){
        return new UserLockedQuestion();
    }
}