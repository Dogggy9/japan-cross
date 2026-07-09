package component;

import model.Table;

public class Draw {
    private final VerifySpot verifySpot;
    private final Verifier verifier;
    private final VerifySpace verifySpace;
    private final DataPrinter dataPrinter;

    public Draw(VerifySpot verifySpot, Verifier verifier, VerifySpace verifySpace, DataPrinter dataPrinter) {
        this.verifySpot = verifySpot;
        this.verifier = verifier;
        this.verifySpace = verifySpace;
        this.dataPrinter = dataPrinter;
    }

    public void start(){
        int rows = 5;
        int cols = 5;

        final Table table = new Table(rows, cols);
        table.dataTable();
        dataPrinter.printStart(table);
        System.out.println("Наверно здесь надо будет вводить цифры ");
        while(true){
            verifySpot.row(table);
            verifySpot.column(table);
            if (verifier.spot(table)){
                break;
            }
//            dataPrinter.printEnd(table);
            verifySpace.row(table);
            verifySpace.column(table);
            if (verifier.space(table)){
                break;
            }
//            dataPrinter.printEnd(table);
        }
        dataPrinter.printEnd(table);
    }
}
