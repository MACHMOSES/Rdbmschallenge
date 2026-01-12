
package com.pesapal.minirdb;

import java.util.*;

public class Database {
    private final Map<String, Table> tables = new HashMap<>();

    public String execute(String sql) {
        String upperSql = sql.trim().toUpperCase();
        if (upperSql.startsWith("CREATE TABLE")) return createTable(upperSql);
        if (upperSql.startsWith("INSERT INTO")) return insert(sql);
        if (upperSql.startsWith("SELECT")) return select(upperSql);
        return "Unsupported command";
    }

    private String createTable(String sql) {
        String name = sql.split(" ")[2];
        tables.put(name, new Table(name));
        return "Table created: " + name;
    }

    private String insert(String sql) {
        String name = sql.split(" ")[2].toUpperCase();
        Table t = tables.get(name);
        if (t == null) return "Table not found";
        t.insert(sql);
        return "Row inserted";
    }

    private String select(String sql) {
        String name = sql.split("FROM")[1].trim().toUpperCase();
        Table t = tables.get(name);
        if (t == null) return "Table not found";
        return t.selectAll();
    }
}
