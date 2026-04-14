package com.sovanroth.porfolio.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class AppGlobalUtil {

    public static String formatDate(LocalDate date) {
        return date == null ? null : date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
    }
}
