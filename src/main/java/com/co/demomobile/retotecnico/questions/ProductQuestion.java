package com.co.demomobile.retotecnico.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.co.demomobile.retotecnico.userinterfaces.CatalogPage.LBL_ITEM_PRODUCTS;

public class ProductQuestion implements Question<Boolean> {
    @Override
    public Boolean answeredBy(Actor actor) {
        return LBL_ITEM_PRODUCTS.resolveFor(actor).isVisible();
    }

    public static ProductQuestion isPresent(){
        return new ProductQuestion();
    }
}
