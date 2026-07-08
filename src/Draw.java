

public class Draw {
    private VerifySpot verifySpot;
    private Verifier verifier;
    private VerifySpace verifySpace;

    public Draw(VerifySpot verifySpot, Verifier verifier, VerifySpace verifySpace) {
        this.verifySpot = verifySpot;
        this.verifier = verifier;
        this.verifySpace = verifySpace;
    }

    public void start(){

        final Table table = new Table();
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
