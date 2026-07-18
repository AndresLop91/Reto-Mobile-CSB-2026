package com.co.demomobile.retotecnico.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.co.demomobile.retotecnico.userinterfaces.CatalogPage.LBL_DETAIL_PRODUCT;

public class DetailProductQuestion implements Question<Boolean> {
    @Override
    public Boolean answeredBy(Actor actor) {
        return LBL_DETAIL_PRODUCT.resolveFor(actor).isVisible();
    }

    public static DetailProductQuestion isPresent(){
        return new DetailProductQuestion();
    }
}
