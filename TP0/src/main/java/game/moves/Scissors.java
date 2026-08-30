package game.moves;

public class Scissors implements Move {
    @Override public Move fightPaper(Paper paper) { return this; }
    @Override public Move fightRock(Rock rock) { return rock; }
    @Override public Move fightScissors(Scissors scissors) { return this; }
    @Override public Move fight(Move move) {
        return move.fightScissors(this);
    }
}