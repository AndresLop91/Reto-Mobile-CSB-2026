package com.co.demomobile.retotecnico.stepdefinitions;

import com.co.demomobile.retotecnico.exceptions.LoginIsNotCompleteException;
import com.co.demomobile.retotecnico.questions.CatalogQuestion;
import com.co.demomobile.retotecnico.questions.EnterPasswordQuestion;
import com.co.demomobile.retotecnico.questions.LoginQuestion;
import com.co.demomobile.retotecnico.questions.UserLockedQuestion;
import com.co.demomobile.retotecnico.tasks.Authenticate;
import com.co.demomobile.retotecnico.tasks.GoToLogin;
import com.co.demomobile.retotecnico.tasks.LogoutTheApplication;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import static com.co.demomobile.retotecnico.exceptions.LoginIsNotCompleteException.LOGIN_NOT_VISIBLE_MESSAGE_EXCEPTION;
import static com.co.demomobile.retotecnico.models.builder.UserBuilder.user;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LoginStepDefinitions {

    @Cuando("navego a la pantalla de login")
    public void navigateToLoginApplication() {
        theActorCalled("demoMobile").attemptsTo(GoToLogin.the());
    }

    @Entonces("debería ver la pantalla de login")
    public void shouldSeeTheLogin() {
        theActorInTheSpotlight().should(seeThat(
                LoginQuestion.isPresent())
                .orComplainWith(LoginIsNotCompleteException.class, LOGIN_NOT_VISIBLE_MESSAGE_EXCEPTION)
        );
    }

    @Cuando("realizo login con usuario {string} y contraseña {string}")
    public void LoginApplication(String username, String password) {
        theActorCalled("demoMobile")
                .attemptsTo(
                        GoToLogin.the(),
                        Authenticate.the(user(username).withPassword(password))
                );
    }

    @Entonces("debería ver la pantalla de catalogo")
    public void shouldSeeTheCatalog() {
        theActorInTheSpotlight().should(seeThat(
                CatalogQuestion.isPresent())
                .orComplainWith(LoginIsNotCompleteException.class, LOGIN_NOT_VISIBLE_MESSAGE_EXCEPTION)
        );
    }

    @Entonces("debería ver el mensaje de usuario bloqueado")
    public void shouldSeeTheUserLocked() {
        theActorInTheSpotlight().should(seeThat(
                UserLockedQuestion.isPresent())
                .orComplainWith(LoginIsNotCompleteException.class, LOGIN_NOT_VISIBLE_MESSAGE_EXCEPTION)
        );
    }

    @Entonces("debería ver el mensaje de ingresar password")
    public void shouldSeeTheEnterPassword() {
        theActorInTheSpotlight().should(seeThat(
                EnterPasswordQuestion.isPresent())
                .orComplainWith(LoginIsNotCompleteException.class, LOGIN_NOT_VISIBLE_MESSAGE_EXCEPTION)
        );
    }

    @Y("realizo logout de la aplicacion")
    public void LogoutApplication() {
        theActorCalled("demoMobile")
                .attemptsTo(
                        LogoutTheApplication.the()
                );
    }

}

