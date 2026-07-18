package com.co.demomobile.retotecnico.userinterfaces;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class BuyProductPage {

    public final static Target BTN_ADD_TO_CART = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/cartBt"));

    public final static Target ICON_SHOPPING_CART = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/cartIV"));

    public final static Target BTN_PROCEED_TO_CHECKOUT = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/cartBt"));

    public final static Target TXT_FULL_NAME = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/fullNameET"));

    public final static Target TXT_ADDRESS = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/address1ET"));

    public final static Target TXT_CITY = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/cityET"));

    public final static Target TXT_STATE = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/stateET"));

    public final static Target TXT_ZIP_CODE = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/zipET"));

    public final static Target TXT_COUNTRY = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/countryET"));

    public final static Target BTN_TO_PAYMENT = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/paymentBtn"));

    public final static Target TXT_FULL_NAME_CARD = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/nameET"));

    public final static Target TXT_CARD_NUMBER = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/cardNumberET"));

    public final static Target TXT_EXPIRATION_DATE = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/expirationDateET"));

    public final static Target TXT_SECURITY_CODE = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/securityCodeET"));

    public final static Target BTN_REVIEW_ORDER = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/paymentBtn"));

    public final static Target BTN_PLACER_ORDER = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/paymentBtn"));

    public final static Target LBL_SUCCESSFUL_BUY = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/completeTV"));
}
