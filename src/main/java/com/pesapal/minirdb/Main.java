
package com.pesapal.minirdb;

public class Main {
    public static void main(String[] args) {
        System.out.println("Mini RDBMS REPL (type 'exit' to quit)");
        Database db = new Database();
        REPL repl = new REPL(db);
        repl.start();
    }
}
