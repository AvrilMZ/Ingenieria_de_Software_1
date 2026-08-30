package game;

import game.player.ComputerPlayer;
import game.player.HumanPlayer;
import game.player.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import game.moves.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerTests {
    private Rock rock;
    private Paper paper;
    private Scissors scissors;

    @BeforeEach
    public void setUp() {
        this.rock = new Rock();
        this.paper = new Paper();
        this.scissors = new Scissors();
    }

    @Test
    public void testPaperPaper() {
        assertEquals(paper, paper.fightPaper(paper));
    }

    @Test
    public void testRockRock() {
        assertEquals(rock, rock.fightRock(rock));
    }

    @Test
    public void testScissorsScissors() {
        assertEquals(scissors, scissors.fightScissors(scissors));
    }

    @Test
    public void testPaperRock() {
        assertEquals(paper, paper.fightRock(rock));
    }

    @Test
    public void testPaperScissors() {
        assertEquals(scissors, paper.fightScissors(scissors));
    }

    @Test
    public void testRockScissors() {
        assertEquals(rock, rock.fightScissors(scissors));
    }

    @Test
    public void testRockPaper() {
        assertEquals(paper, rock.fightPaper(paper));
    }

    @Test
    public void testScissorsRock() {
        assertEquals(rock, scissors.fightRock(rock));
    }

    @Test
    public void testScissorsPaper() {
        assertEquals(scissors, scissors.fightPaper(paper));
    }

    @Test
    public void testUsableInBiggerSystems() {
        Player human = new HumanPlayer(rock);
        Player computer = new ComputerPlayer();
        human.movePlayed().fight(computer.movePlayed());
    }
}