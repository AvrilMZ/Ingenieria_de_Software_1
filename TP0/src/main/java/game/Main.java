package game;

import game.player.*;
import game.moves.*;

public class Main {
    public static void main(String[] args) {
        Player human = new HumanPlayer(new Rock()); // Usamos Rock por default
        Player computer = new ComputerPlayer();

        human.movePlayed().fight(computer.movePlayed());
    }
}