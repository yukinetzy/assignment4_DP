class HikaruNakamura extends Player {
    public HikaruNakamura(ChessPieceBehavior pieceBehavior) {
        super("Hikaru Nakamura", pieceBehavior);
    }

    @Override
    public void play() {
        System.out.println(name + " is thinking...");
        performMove();
    }
}