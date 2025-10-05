public class Main {
    public static void main(String[] args) {
        Player magnus = new MagnusCarlsen(new PawnMove());
        Player hikaru = new HikaruNakamura(new KnightMove());

        magnus.play();
        hikaru.play();

        magnus = new MagnusCarlsen(new BishopMove());
        magnus.play();
    }
}