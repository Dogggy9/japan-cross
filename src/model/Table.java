package model;

import java.util.Arrays;

public class Table {
    private final char[][] table;

    public int[][] getDataRows() {
        return dataRow;
    }

    public int[][] getDataCol() {
        return dataCol;
    }

    private int[][] dataRow;
    private int[][] dataCol;

    public Table(int[][] rows, int[][] cols) {
        this.dataRow = rows;
        this.dataCol = cols;
        int countRows = rows.length;
        int countCols = cols.length;
        table = new char[rows.length][cols.length];
        for(int i = 0; i < countRows; i++){
            for(int j = 0; j < countCols; j++){
                table[i][j] = (char) i;
            }
        }
    }
    public int getCountRows() {
        return table.length;
    }
    public int getCountCols() {
        return table[0].length;
    }

    public boolean isEmpty(final Cell cell) {
        return table[cell.getRow()][cell.getCol()] == '-';
    }
    public char getSymbol(final Cell cell) {
        return table[cell.getRow()][cell.getCol()];
    }
    public void setSymbol(final Cell cell, final char symbol) {
        table[cell.getRow()][cell.getCol()] = symbol;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Table{");
        sb.append("table=");
        for (int i = 0; i < table.length; i++) {
            sb.append(Arrays.toString(table[i]));
            if (i < table.length - 1) {
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
