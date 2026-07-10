package component;

import model.Cell;
import model.Table;

public class VerifySpot {
    private int sum = 0;
    private int sumDigit;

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
                if (table.isEmpty(new Cell(i, j))){
                    sum++;
                }
            }
            // если ряд весь занят, переходим к следующему ряду
            if (sum == 0){
                continue;
            // если ряд полностью пустой
            } else if (sum == countCols){
                // считаем сколько должно быть закрашено в этом ряду
                for (int[] rowDigital: dataRows){
                    for (int digital: rowDigital){
                        sumDigit = sumDigit +digital;
                    }
                    sumDigit += rowDigital.length-1;
                    if (sumDigit == countCols){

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
        for (int i = 0; i < countRows; i++) {
            int max = 0;
            for (int j = 0; j <= dataRows[i].length-1; j++) {
                if (dataRows[i][j] > max){
                    max = dataRows[i][j];
                }
            }
            int x = max - countCols/2;
            if (x > 0){
                for (int j = 0; j < x; j++) {
                    table.setSymbol(new Cell(i,j+countCols/2), 'X');
                    table.setSymbol(new Cell(i,countCols-(j+1)-countCols/2), 'X');
                }
            }
        }

        // цикл по столбцам
        for (int i = 0; i < countCols; i++) {
            int max = 0;
            for (int j = 0; j <= dataCols[i].length-1; j++) {
                if (dataCols[i][j] > max){
                    max = dataCols[i][j];
                }
            }
            int x = max - countRows/2;
            if (x > 0){
                for (int j = 0; j < x; j++) {
                    table.setSymbol(new Cell(j+countRows/2, i), 'X');
                    table.setSymbol(new Cell(countRows-(j+1)-countRows/2, i), 'X');
                }
            }
        }
    }
}
