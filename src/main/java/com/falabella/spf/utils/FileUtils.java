package com.falabella.spf.utils;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class FileUtils {

    public static List<File> listFiles(String directoryPath, String fileExtension) {
        List<File> fileList = new ArrayList<File>();
        File directory = new File(directoryPath);
        if (directory.exists()) {
            for (File file : directory.listFiles()) {
                if (file.isFile() && file.getName().endsWith(fileExtension))
                    fileList.add(file);
            }
        }
        return fileList;
    }
}
