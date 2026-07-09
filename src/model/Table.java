package model;

import java.util.Arrays;

public class Table {
    private final char[][] table;
    int[][] dataRow;
    int[][] dataCol;
    public Table(int rows, int cols) {
        table = new char[rows][cols];
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                table[i][j] = (char) i;
            }
        }
    }
    public int getRows() {
        return table.length;
    }
    public int getCols() {
        return table[0].length;
    }
    public void dataTable(){

        dataRow = new int[][]{{1, 1}, {1}, {1, 1}};
        dataCol = new int[][]{{1, 1}, {1}, {1, 1}};
    }
    public boolean isEmpty(final Cell cell) {
        return table[cell.getRow()][cell.getCol()] == ' ';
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
