package com.co.demomobile.retotecnico.stepdefinitions;

import com.co.demomobile.retotecnico.exceptions.LoginIsNotCompleteException;
import com.co.demomobile.retotecnico.questions.BuyProductQuestion;
import com.co.demomobile.retotecnico.tasks.BuyProduct;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import static com.co.demomobile.retotecnico.exceptions.LoginIsNotCompleteException.BUY_NOT_MAKE_MESSAGE_EXCEPTION;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class BuyProductStepDefenitions {
    @Y("realizo la compra de un producto")
    public void makeProductbuy() {
        theActorCalled("demoMobile")
                .attemptsTo(
                        BuyProduct.the()
                );
    }

    @Entonces("debería ver el mensaje de compra exitosa")
    public void successfulBuyMessage() {
        theActorInTheSpotlight().should(seeThat(
                        BuyProductQuestion.isPresent())
                        .orComplainWith(LoginIsNotCompleteException.class, BUY_NOT_MAKE_MESSAGE_EXCEPTION)
                );
    }
}
