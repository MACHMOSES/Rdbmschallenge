
package com.pesapal.minirdb;

import java.util.Scanner;

public class REPL {
    private final Database db;

    public REPL(Database db) {
        this.db = db;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            System.out.print("db> ");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("exit")) break;
            try {
                System.out.println(db.execute(input));
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
