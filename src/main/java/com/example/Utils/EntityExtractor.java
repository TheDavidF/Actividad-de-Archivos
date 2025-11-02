package com.example.Utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.example.Models.EntityFileName;

public class EntityExtractor {
    public static EntityFileName extractEntityName(String fileName) {
        // 1. Define patter for the entity name
        String regex = "(.+)_(\\d+)\\.csv$";

        Pattern patron = Pattern.compile(regex);
        Matcher matcher = patron.matcher(fileName);

        // 2. validate entity name and return the data
        if (matcher.matches()) {
            String texto = matcher.group(1);
            String order = matcher.group(2);
            return new EntityFileName(true, texto, Integer.parseInt(order), fileName);
        } else {
            return new EntityFileName(false, null, 0, fileName);
        }
    }
}
