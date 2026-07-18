package com.co.demomobile.retotecnico.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.co.demomobile.retotecnico.userinterfaces.BuyProductPage.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isEnabled;

public class BuyProduct implements Task {

        @Override
        public <T extends Actor> void performAs(T actor) {

            actor.attemptsTo(
                    WaitUntil.the(BTN_ADD_TO_CART,isEnabled()).forNoMoreThan(2).seconds(),
                    Click.on(BTN_ADD_TO_CART),
                    Click.on(BTN_ADD_TO_CART),
                    Click.on(ICON_SHOPPING_CART),
                    Click.on(BTN_PROCEED_TO_CHECKOUT),
                    Click.on(TXT_FULL_NAME),
                    Enter.theValue("Felipe Lopera").into(TXT_FULL_NAME),
                    Click.on(TXT_ADDRESS),
                    Enter.theValue("Rionegro, Vereda Los Pinos Finca 77").into(TXT_ADDRESS),
                    Click.on(TXT_CITY),
                    Enter.theValue("Rionegro").into(TXT_CITY),
                    Click.on(TXT_STATE),
                    Enter.theValue("Antioquia").into(TXT_STATE),
                    Click.on(TXT_ZIP_CODE),
                    Enter.theValue("054040").into(TXT_ZIP_CODE),
                    Click.on(TXT_COUNTRY),
                    Enter.theValue("Colombia").into(TXT_COUNTRY),
                    Click.on(BTN_TO_PAYMENT),
                    Click.on(TXT_FULL_NAME_CARD),
                    Enter.theValue("Andres Felipe Lopera").into(TXT_FULL_NAME_CARD),
                    Click.on(TXT_CARD_NUMBER),
                    Enter.theValue("3720 3010 6708 0510").into(TXT_CARD_NUMBER),
                    Click.on(TXT_EXPIRATION_DATE),
                    Enter.theValue("1030").into(TXT_EXPIRATION_DATE),
                    Click.on(TXT_SECURITY_CODE),
                    Enter.theValue("789").into(TXT_SECURITY_CODE),
                    Click.on(BTN_REVIEW_ORDER),
                    WaitUntil.the( BTN_PLACER_ORDER,isEnabled()).forNoMoreThan(2).seconds(),
                    Click.on( BTN_PLACER_ORDER)



            );

        }

        public static BuyProduct the(){
            return instrumented(BuyProduct.class);
        }
}

