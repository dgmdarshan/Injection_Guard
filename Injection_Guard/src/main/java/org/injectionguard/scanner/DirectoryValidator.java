package org.injectionguard.scanner;

import org.injectionguard.exceptionHandler.ScannerException;

import java.nio.file.Files;
import java.nio.file.Path;

public class DirectoryValidator {
    public  void validate(Path directory){
        if(directory==null){
            //edge case 1
            throw  new ScannerException("Target directory cannot be null");
        }
        if(!Files.exists(directory)){
            //edge case 2
            throw new ScannerException("Directory does not exist:"+directory);
        }
        if(!Files.isDirectory(directory)){
            //edge case 3
            throw new ScannerException("Provided path is not in directory :"+directory);
        }
        if(!Files.isReadable(directory)){
            //edge case 4
            throw new ScannerException("Directory is not readable:"+directory);
        }

    }
}
