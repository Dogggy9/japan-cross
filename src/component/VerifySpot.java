package component;

import model.Cell;
import model.Table;

public class VerifySpot {
    private int sum = 0;
    private int sumDigit;
    private int max;
    private int maxDigit;

    public void row(Table table) {
        // количество рядов и столбцов в таблице
        int countRows = table.getCountRows();
        int countCols = table.getCountCols();
        // цифры по рядам и столбцам
        int[][] dataRows = table.getDataRows();
        int[][] dataCols = table.getDataCol();
        // цикл по рядам
        for (int i = 0; i < countRows; i++) {
            // цикл по клеткам в ряду
            for (int j = 0; j < countCols; j++) {
                // сбор данных о пустоте ряда
                if (table.isEmpty(new Cell(i, j))) {
                    sum++;
                }
            }
            // если ряд весь занят, переходим к следующему ряду
            if (sum == 0) {
                continue;
                // если ряд полностью пустой
            } else if (sum == countCols) {
                // считаем сколько должно быть закрашено в этом ряду
                for (int[] rowDigital : dataRows) {
                    for (int digital : rowDigital) {
                        sumDigit = sumDigit + digital;
                    }
                    sumDigit += rowDigital.length - 1;
                    if (sumDigit == countCols) {

                    }
                }
            }

        }
    }

    public void column(Table table) {

    }

    public void first(Table table) {
        // количество рядов и столбцов в таблице
        int countRows = table.getCountRows();
        int countCols = table.getCountCols();
        // цифры по рядам и столбцам
        int[][] dataRows = table.getDataRows();
        int[][] dataCols = table.getDataCol();

        // цикл по рядам
        for (int x = 0; x < countRows; x++) {
            metod1(countCols, dataRows, x);
            if (maxDigit > 0) {
                for (int y = 0; y < maxDigit; y++) {
                    table.setSymbol(new Cell(x, y + countCols / 2), 'X');
                    table.setSymbol(new Cell(x, countCols - (y + 1) - countCols / 2), 'X');
                }
            }
        }

        // цикл по столбцам
        for (int y = 0; y < countCols; y++) {
            metod1(countRows, dataCols, y);
            if (maxDigit > 0) {
                for (int x = 0; x < maxDigit; x++) {
                    table.setSymbol(new Cell(x + countRows / 2, y), 'X');
                    table.setSymbol(new Cell(countRows - (x + 1) - countRows / 2, y), 'X');
                }
            }
        }
    }

    private void metod1(int countCols, int[][] dataRows, int x) {
        max = 0;
        for (int y = 0; y <= dataRows[x].length - 1; y++) {
            if (dataRows[x][y] > max) {
                max = dataRows[x][y];
            }
        }
        maxDigit = max - countCols / 2;
    }

    public void second(Table table) {
        // количество рядов и столбцов в таблице
        int countRows = table.getCountRows();
        int countCols = table.getCountCols();
        // цифры по рядам и столбцам
        int[][] dataRows = table.getDataRows();
        int[][] dataCols = table.getDataCol();

        for (int x = 0; x < countRows; x++) {
            int sum = 0;
            for (int y = 0; y < dataRows[x].length; y++) {
                sum += dataRows[x][y];
            }
            sum += dataRows[x].length - 1;
            if (sum == table.getCountCols()) {
                int k = 0;
                int n = 0;
                for (int countDataRows = 0; countDataRows < dataRows[x].length; countDataRows++) {
                    for (int y = 0; y < dataRows[x][countDataRows]; y++) {
                        table.setSymbol(new Cell(x, y + k), 'X');
                    }
                    k += dataRows[x][countDataRows];
                    n++;
                    if (n < dataRows[x].length) {
                        table.setSymbol(new Cell(x, k), ' ');
                        k++;
                    }

                }
            }
        }

        for (int v = 0; v < countCols; v++) {
            int sum = 0;
            for (int u = 0; u < dataCols[v].length; u++) {
                sum += dataCols[v][u];
            }

            sum += dataCols[v].length - 1;
            if (sum == countRows) {
                int k = 0;
                int n = 0;
                for (int countDataCols = 0; countDataCols < dataCols[v].length; countDataCols++) {
                    for (int u = 0; u < dataCols[v][countDataCols]; u++) {
                        table.setSymbol(new Cell( u + k,v), 'X');
                    }
                    k += dataCols[v][countDataCols];
                    n++;
                    if (n < dataCols[v].length) {
                        table.setSymbol(new Cell( k,v), ' ');
                        k++;
                    }

                }
            }
        }
    }
}
