package game.moves;

public interface Move {
    Move fightPaper(Paper paper);
    Move fightRock(Rock rock);
    Move fightScissors(Scissors scissors);

    Move fight(Move oponent);
}