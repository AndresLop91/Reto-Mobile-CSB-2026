package com.co.demomobile.retotecnico.tasks;

import com.co.demomobile.retotecnico.models.User;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.co.demomobile.retotecnico.userinterfaces.LoginPage.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isEnabled;

public class Authenticate implements Task {
    private User user;

    public Authenticate(User user) {
        this.user = user;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String usuario = user.getUsername();
        actor.attemptsTo(
                WaitUntil.the(USERNAME,isEnabled()).forNoMoreThan(2).seconds(),
                Click.on(USERNAME),
                Enter.theValue(usuario).into(USERNAME),
                Enter.theValue(user.getPassword()).into(PASSWORD),
                Click.on(BUTTON_LOGIN)
        );

    }

    public static Authenticate the(User user){
        return instrumented(Authenticate.class, user);
    }
}
