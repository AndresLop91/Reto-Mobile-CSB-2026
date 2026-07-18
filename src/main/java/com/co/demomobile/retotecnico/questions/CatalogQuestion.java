package com.co.demomobile.retotecnico.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.co.demomobile.retotecnico.userinterfaces.LoginPage.LBL_CATALOG;

public class CatalogQuestion implements Question<Boolean> {
    @Override
    public Boolean answeredBy(Actor actor) {
        return LBL_CATALOG.resolveFor(actor).isVisible();
    }

    public static CatalogQuestion isPresent(){
        return new CatalogQuestion();
    }
}