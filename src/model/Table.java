package model;

import java.util.Arrays;

public class Table {
    private char[][] table;

    private final int[][] dataRows;
    private final int[][] dataCols;

//    private final char[][] table = new char[this.dataRows.length][this.dataCols.length]

    private int maxRows = 0;
    private int maxCols = 0;

    public int getMaxRows() {
        return maxRows;
    }
    public int getMaxCols() {
        return maxCols;
    }

    public int[][] getDataRows() {
        return dataRows;
    }
    public int[][] getDataCols() {
        return dataCols;
    }

    public Table(int[][] dataRows, int[][] dataCols) {
        this.dataRows = dataRows;
        this.dataCols = dataCols;
        createTable();
    }

    public void createTable() {
        final int COUNTROWS = dataRows.length;
        final int COUNTCOLS = dataCols.length;

        maxRows = maxSizeRowsCols(dataRows, maxRows);
        maxCols = maxSizeRowsCols(dataCols,maxCols);

        table = new char[COUNTROWS + maxRows][COUNTCOLS + maxCols];
        for (int i = 0; i < COUNTROWS; i++) {
            for (int j = 0; j < COUNTCOLS; j++) {
                table[i + maxRows][j + maxCols] = '.';
            }
        }

        drawRowsCols(COUNTROWS, getDataRows(), maxCols, 0);
        drawRowsCols(COUNTROWS, getDataRows(), 0, maxRows);
    }

    private void drawRowsCols(int count, int[][] data, int maxCols, int maxRows) {
        for (int i = 0; i < count; i++) {
            for (int j = 0; j < data[i].length; j++) {
                setSymbol(new Cell(i+maxCols, j+maxRows), (char) (48 + data[i][j]));
            }
        }
    }

    private int maxSizeRowsCols(int[][] data, int max) {
        for (int[] d : data) {
            if (d.length > max) {
                max = d.length;
            }
        }
        return max;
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
