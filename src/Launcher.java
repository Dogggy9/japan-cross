public class Launcher {
    public static void main(String[] args) {
        Draw draw = new Draw(new VerifySpot(), new Verifier(), new VerifySpace());
        draw.start();
    }
}
