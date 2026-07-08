import component.Draw;
import component.Verifier;
import component.VerifySpace;
import component.VerifySpot;

public class Launcher {
    public static void main(String[] args) {
        Draw draw = new Draw(new VerifySpot(), new Verifier(), new VerifySpace());
        draw.start();
    }
}
