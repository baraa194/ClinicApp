package com.netpoint.session2.Exceptions;

public class AppointmentConflictException extends RuntimeException  {

    public AppointmentConflictException(String message) {
        super(message);
    }
}
