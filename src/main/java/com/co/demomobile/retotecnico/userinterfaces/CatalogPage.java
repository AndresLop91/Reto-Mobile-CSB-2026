package com.co.demomobile.retotecnico.userinterfaces;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class CatalogPage {

    public final static Target LBL_ITEM_PRODUCTS = Target.the("Label Catalog")
            .located(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/productIV\").instance(1)"));

    public final static Target LBL_PRODUCT = Target.the("Title Products")
            .located(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/productIV\").instance(0)"));

    public final static Target LBL_DETAIL_PRODUCT = Target.the("Title Products")
            .located(AppiumBy.id("com.saucelabs.mydemoapp.android:id/productTV"));
}
