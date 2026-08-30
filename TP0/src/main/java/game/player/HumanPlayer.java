package game.player;

import game.moves.Move;

public class HumanPlayer implements Player {
    private final Move move;

    public HumanPlayer(Move move) {
        this.move = move;
    }

    @Override public Move movePlayed() {
        return this.move;
    }
}