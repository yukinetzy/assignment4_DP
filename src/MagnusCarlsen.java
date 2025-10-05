class MagnusCarlsen extends Player {
    public MagnusCarlsen(ChessPieceBehavior pieceBehavior) {
        super("Magnus Carlsen", pieceBehavior);
    }

    @Override
    public void play() {
        System.out.println(name + " is thinking...");
        performMove();
    }
}