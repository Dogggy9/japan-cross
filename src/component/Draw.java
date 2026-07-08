package component;

import model.Table;

public class Draw {
    private final VerifySpot verifySpot;
    private final Verifier verifier;
    private final VerifySpace verifySpace;

    public Draw(VerifySpot verifySpot, Verifier verifier, VerifySpace verifySpace) {
        this.verifySpot = verifySpot;
        this.verifier = verifier;
        this.verifySpace = verifySpace;
    }

    public void start(){

        final Table table = new Table();
        System.out.println("Наверно здесь надо будет вводить цифры ");
        while(true){
            verifySpot.row(table);
            verifySpot.column(table);
            if (verifier.spot(table)){
                break;
            }
            verifySpace.row(table);
            verifySpace.column(table);
            if (verifier.space(table)){
                break;
            }
        }
    }
}
