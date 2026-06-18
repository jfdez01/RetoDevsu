package com.automation.e2e.exceptions;

import net.serenitybdd.model.exceptions.SerenityManagedException;

@SuppressWarnings("serial")
public class ExceptionsGenerals extends SerenityManagedException {
    public static final String MESSAGE_ELEMENT_NOT_FOUND = "The element doesn´t found";
    public static final String MESSAGE_NOT_CLICK = "The command may not be completed as the element receiving the events is concealing the element which was requested clicked.";



    public ExceptionsGenerals(String message, Throwable testErrorException) {
        super(message, testErrorException);
    }
}
