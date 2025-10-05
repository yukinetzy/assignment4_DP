abstract class Player {
    protected String name;
    protected ChessPieceBehavior pieceBehavior;

    protected Player(String name, ChessPieceBehavior pieceBehavior) {
        this.name = name;
        this.pieceBehavior = pieceBehavior;
    }

    public abstract void play();

    public void performMove() {
        pieceBehavior.move(name);
    }
}
