package org.injectionguard.upload;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.nio.file.Path;

public class FileUploadService {

    public Path selectFile(){
        System.out.println("[DEBUG] Opening ZIP file chooser....");

        JFileChooser  chooser=new JFileChooser();
        chooser.setDialogTitle(" Injection Guard - Select Java Project ZIP Folder");

        chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

        chooser.setFileFilter(
                new FileNameExtensionFilter("ZIP files(*.zip)",
                        ."zip"
        )// ancdedkn
        );
    }

}
