package com.co.demomobile.retotecnico.stepdefinitions;

import com.co.demomobile.retotecnico.exceptions.LoginIsNotCompleteException;
import com.co.demomobile.retotecnico.questions.DetailProductQuestion;
import com.co.demomobile.retotecnico.questions.ProductQuestion;
import com.co.demomobile.retotecnico.tasks.GoToProduct;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import static com.co.demomobile.retotecnico.exceptions.LoginIsNotCompleteException.LOGIN_NOT_VISIBLE_MESSAGE_EXCEPTION;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CatalogStepDefinitions {

    @Entonces("debería ver los productos del catalogo")
    public void shouldSeeTheCatalog() {
        theActorInTheSpotlight().should(seeThat(
                ProductQuestion.isPresent())
                .orComplainWith(LoginIsNotCompleteException.class, LOGIN_NOT_VISIBLE_MESSAGE_EXCEPTION)
        );
    }

    @Y("cuando ingreso al detalle del producto")
    public void enterTheDetailProduct() {
        theActorCalled("demoMobile")
                .attemptsTo(
                        GoToProduct.the()
                );
    }

    @Entonces("debería ver la descripcion del producto")
    public void shouldSeeTheDetailProduct() {
        theActorInTheSpotlight().should(seeThat(
                DetailProductQuestion.isPresent())
                .orComplainWith(LoginIsNotCompleteException.class, LOGIN_NOT_VISIBLE_MESSAGE_EXCEPTION)
        );
    }

}
