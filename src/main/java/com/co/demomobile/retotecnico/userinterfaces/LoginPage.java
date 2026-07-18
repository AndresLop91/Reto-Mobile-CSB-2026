package com.co.demomobile.retotecnico.userinterfaces;


import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    public final static Target USERNAME = Target.the("the username field")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/nameET"));

    public final static Target PASSWORD = Target.the("the password field")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/passwordET"));

    public final static Target BUTTON_LOGIN = Target.the("the login button")
            .located(AppiumBy.accessibilityId("Tap to login with given credentials"));

    public final static Target LBL_PRODUCTS = Target.the("Title Products")
            .located(AppiumBy.xpath("//android.widget.TextView[@text='PRODUCTOS']"));

    public final static Target MENU = Target.the("Icon Menu")
            .located(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/menuIV\")"));

    public final static Target LBL_LOGIN = Target.the("Label Login")
            .located(AppiumBy.accessibilityId("Login Menu Item"));

    public final static Target LBL_USERNAME = Target.the("Label Username")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/usernameTV"));

    public final static Target LBL_CATALOG = Target.the("Label Catalog")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/productTV"));

    public final static Target LBL_USER_LOCKED = Target.the("Label user locked")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/passwordErrorTV"));

    public final static Target LBL_ENTER_PASSWORD = Target.the("Label enter password")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/passwordErrorTV"));

    public final static Target LBL_LOGOUT = Target.the("Label Logout")
            .located(AppiumBy.accessibilityId("Logout Menu Item"));

    public final static Target BTN_LOGOUT = Target.the("Button Logout")
            .located(AppiumBy.id("android:id/button1"));


}


