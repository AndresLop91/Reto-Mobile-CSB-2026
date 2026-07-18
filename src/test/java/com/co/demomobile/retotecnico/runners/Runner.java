package com.co.demomobile.retotecnico.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;


@RunWith(CucumberWithSerenity.class)
@CucumberOptions(features = "src/test/resources/features",
        glue = "com.co.demomobile.retotecnico.stepdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE)
public class Runner {

}
