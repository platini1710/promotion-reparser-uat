package com.falabella.spf.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

public class UtilsString {

    private static SimpleDateFormat simpleDateFormat_ddMMyyyy = new SimpleDateFormat("dd-MM-yyyy");
    private static SimpleDateFormat simpleDateFormat_HH_mm_ss = new SimpleDateFormat("HH:mm:ss");
    private static SimpleDateFormat simpleDateFormat_dd_MM_yyyy = new SimpleDateFormat("dd/MM/yyyy");
    private static SimpleDateFormat simpleDateFormat_dd_MM_yyyy_HH_MM_ss = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

    /**
     * Metodo que cuenta caracteres
     *
     * @param s
     * @param sub
     * @return
     */
    public static int countOccurrencesOf(String s, String sub) {
        if (s == null || sub == null || "".equals(sub))
            return 0;
        int count = 0, pos = 0, idx = 0;
        while ((idx = s.indexOf(sub, pos)) != -1) {
            ++count;
            pos = idx + sub.length();
        }
        return count;
    }

    /**
     * Metodo que estandariza directorio (Unix o windows)
     * @param directorio
     * @return
     */
    public static String estandarizaNombreDirectorio(String directorio){
        String caracterFinal = directorio.substring(directorio.length()-1,directorio.length());

        if((!caracterFinal.equals("\\")) && (!caracterFinal.equals("/"))){
            if( directorio.indexOf("/") > 0 )
                directorio += "/";
            else
                directorio += "\\";
        }
        return directorio;
    }

    public static String getStrDateFormat_ddMMyyyy(Date date) {
        return simpleDateFormat_ddMMyyyy.format(date);
    }

    public static String getStrHourFormat_HH_mm_ss(Date date) {
        return simpleDateFormat_HH_mm_ss.format(date);
    }

    public static String getStrDateFormat_dd_MM_yyyy(Date date) {
        return simpleDateFormat_dd_MM_yyyy.format(date);
    }

    public static String getStrDateFormat_dd_MM_yyyy_HH_mm_ss(Date date) {
        return simpleDateFormat_dd_MM_yyyy_HH_MM_ss.format(date);
    }
}
