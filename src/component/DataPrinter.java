package component;

import model.Cell;
import model.Table;

public class DataPrinter {
    public void printStart(Table table) {
        for (int i = 0; i < table.getCountRows(); i++) {
            for (int j = 0; j < table.getCountCols(); j++) {
                System.out.print("--");
            }
            System.out.println("-");
            for (int j = 0; j < table.getCountCols(); j++) {
                System.out.print("|"+table.getSymbol(new Cell(i, j)));
            }
            System.out.println("|");
        }

        for (int j = 0; j < table.getCountCols(); j++) {
            System.out.print("--");
        }
        System.out.println("-");
    }
    public void printEnd(Table table) {
        for (int i = 0; i < table.getCountRows(); i++) {
            for (int j = 0; j < table.getCountCols(); j++) {
                System.out.print("--");
            }
            System.out.println("-");
            for (int j = 0; j < table.getCountCols(); j++) {
                System.out.print("|"+table.getSymbol(new Cell(i, j)));
            }
            System.out.println("|");
        }
        for (int j = 0; j < table.getCountCols(); j++) {
            System.out.print("--");
        }
        System.out.println("-");
    }
}
