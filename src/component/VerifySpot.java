package component;

import model.Cell;
import model.Table;

public class VerifySpot {
    private int sum = 0;
    private int sumDigit;

    public void row(Table table) {
        int countRows = table.getCountRows();
        int countCols = table.getCountCols();
        int[][] dataRows = table.getDataRows();
        int[][] dataCols = table.getDataCol();
        for (int i = 0; i < countRows; i++) {
            for (int j = 0; j < countCols; j++) {
                if (table.isEmpty(new Cell(i, j))){
                    sum++;
                }
            }
            if (sum == 0){
                continue;
            } else if (sum == countCols){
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
}
