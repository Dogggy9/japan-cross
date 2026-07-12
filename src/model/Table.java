package model;

import java.util.Arrays;

public class Table {
    private char[][] table;

    private final int[][] dataRows;
    private final int[][] dataCols;

    public int getMaxRows() {
        return maxRows;
    }

    public int getMaxCols() {
        return maxCols;
    }

    private int maxRows = 0;
    private int maxCols = 0;

    public int[][] getDataRows() {
        return dataRows;
    }

    public int[][] getDataCols() {
        return dataCols;
    }

    public Table(int[][] dataRows, int[][] dataCols) {
        this.dataRows = dataRows;
        this.dataCols = dataCols;
    }

    public void createTable() {
        int countRows = dataRows.length;
        int countCols = dataCols.length;
        for (int[] dataRow : dataRows) {
            if (dataRow.length > maxRows) {
                maxRows = dataRow.length;
            }
        }
        for (int[] dataCol : dataCols) {
            if (dataCol.length > maxCols) {
                maxCols = dataCol.length;
            }
        }

        table = new char[countRows + maxRows][countCols + maxCols];
        for (int i = 0; i < countRows; i++) {
            for (int j = 0; j < countCols; j++) {
                table[i + maxRows][j + maxCols] = '.';
            }
        }
        for (int i = 0; i < countRows; i++) {
            for (int j = 0; j < getDataRows()[i].length; j++) {
                table[i + maxCols][j] = (char) (48 + getDataRows()[i][j]);
            }
        }
        for (int i = 0; i < countCols; i++) {
            for (int j = 0; j < getDataCols()[i].length; j++) {
                table[j][i + maxRows] = (char) (48 + getDataCols()[i][j]);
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
