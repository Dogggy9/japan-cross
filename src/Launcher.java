import component.*;

public class Launcher {
    public static void main(String[] args) {
        Draw draw = new Draw(new VerifySpot(), new Verifier(), new VerifySpace(), new DataPrinter(), new DataDigital());
        draw.start();
    }
}
