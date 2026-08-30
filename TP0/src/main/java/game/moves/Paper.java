package game.moves;

public class Paper implements Move {
    @Override public Move fightPaper(Paper paper) { return this; }
    @Override public Move fightRock(Rock rock) { return this; }
    @Override public Move fightScissors(Scissors scissors) { return scissors; }
    @Override public Move fight(Move move) {
        return move.fightPaper(this);
    }
}