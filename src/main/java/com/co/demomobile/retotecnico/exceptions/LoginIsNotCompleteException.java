package com.co.demomobile.retotecnico.exceptions;

public class LoginIsNotCompleteException  extends AssertionError{

    public static final String LOGIN_FAIL_MESSAGE_EXCEPTION = "YOUR LOGIN WAS NOT SUCCESS";

    public static final String LOGIN_NOT_VISIBLE_MESSAGE_EXCEPTION = "YOUR LOGIN WAS NOT PRESENT";

    public static final String BUY_NOT_MAKE_MESSAGE_EXCEPTION = "YOUR LOGIN WAS NOT PRESENT";

    public LoginIsNotCompleteException(String mensaje, Throwable cause){
        super(mensaje, cause);
    }
}
