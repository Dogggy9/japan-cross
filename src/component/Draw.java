package component;

import model.Table;

public class Draw {
    private final VerifySpot verifySpot;
    private final Verifier verifier;
    private final VerifySpace verifySpace;
    private final DataPrinter dataPrinter;
    private final DataDigital dataDigital;

    public Draw(VerifySpot verifySpot, Verifier verifier, VerifySpace verifySpace, DataPrinter dataPrinter, DataDigital dataDigital) {
        this.verifySpot = verifySpot;
        this.verifier = verifier;
        this.verifySpace = verifySpace;
        this.dataPrinter = dataPrinter;
        this.dataDigital = dataDigital;
    }

    public void start(){
        dataDigital.dataTable();

        final Table table = new Table(dataDigital.getDataRow(), dataDigital.getDataCol());
        dataDigital.dataTable();
        table.createTable();
        dataPrinter.printStart(table);
        System.out.println("Наверно здесь надо будет вводить цифры ");
        verifySpot.first(table);
        verifySpot.second(table);
        dataPrinter.printEnd(table);
        while(true){
//            verifySpot.row(table);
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
