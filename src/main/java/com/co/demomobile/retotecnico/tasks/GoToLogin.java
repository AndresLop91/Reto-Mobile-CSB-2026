package com.co.demomobile.retotecnico.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.co.demomobile.retotecnico.userinterfaces.LoginPage.LBL_LOGIN;
import static com.co.demomobile.retotecnico.userinterfaces.LoginPage.MENU;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isEnabled;

public class GoToLogin implements Task {

        @Override
        public <T extends Actor> void performAs(T actor) {

            actor.attemptsTo(
                    WaitUntil.the(MENU,isEnabled()).forNoMoreThan(2).seconds(),
                    Click.on(MENU),
                    WaitUntil.the(LBL_LOGIN,isEnabled()).forNoMoreThan(2).seconds(),
                    Click.on(LBL_LOGIN)
            );

        }

        public static GoToLogin the(){
            return instrumented(GoToLogin.class);
        }
}

