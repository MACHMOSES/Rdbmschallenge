
package com.pesapal.minirdb;

import java.util.*;

public class Table {
    private final String name;
    private final List<List<String>> rows = new ArrayList<>();

    public Table(String name) {
        this.name = name;
    }

    public void insert(String sql) {
        int valuesIndex = sql.toUpperCase().indexOf("VALUES");
        if (valuesIndex == -1) return;
        String valuesPart = sql.substring(valuesIndex + 6).trim();
        String values = valuesPart.substring(valuesPart.indexOf("(")+1, valuesPart.indexOf(")"));
        List<String> cleanedValues = new ArrayList<>();
        for (String val : values.split(",")) {
            cleanedValues.add(val.trim().replaceAll("^'|'$", ""));
        }
        rows.add(cleanedValues);
    }

    public String selectAll() {
        StringBuilder sb = new StringBuilder();
        sb.append("Table: ").append(name).append("\n");
        for (List<String> row : rows) {
            sb.append(row).append("\n");
        }
        return sb.toString();
    }
}
