package game.player;

import game.moves.Move;
import game.moves.*;
import java.util.Random;

public class ComputerPlayer implements Player {
    private final Move move;

    public ComputerPlayer() {
        Move[] moves = new Move[]{new Rock(), new Paper(), new Scissors()};
        this.move = moves[new Random().nextInt(3)];
    }

    @Override public Move movePlayed() {
        return this.move;
    }
}