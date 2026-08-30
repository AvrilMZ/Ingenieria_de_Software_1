package game.moves;

public class Rock implements Move {
    @Override public Move fightPaper(Paper paper) { return paper; }
    @Override public Move fightRock(Rock rock) { return this; }
    @Override public Move fightScissors(Scissors scissors) { return this; }
    @Override public Move fight(Move move) {
        return move.fightRock(this);
    }
}