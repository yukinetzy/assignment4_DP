class BishopMove implements ChessPieceBehavior {
    @Override
    public void move(String playerName) {
        System.out.println(playerName + " moves a bishop diagonally.");
    }
}