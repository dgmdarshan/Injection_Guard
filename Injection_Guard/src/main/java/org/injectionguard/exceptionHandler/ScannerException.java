package org.injectionguard.exceptionHandler;

public class ScannerException extends  RuntimeException{
    public ScannerException(String message){
        super(message);
    }
    public ScannerException(String message,Throwable cause){
        super(message, cause);
    }
}
