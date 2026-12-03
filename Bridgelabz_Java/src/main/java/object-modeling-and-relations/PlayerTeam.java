/*
 * Object Modeling and Relations
 * Problem: Team and Players (Aggregation)
 * Model a Team that has Players. Players can exist independently of the team,
 * demonstrating aggregation.
 *
 * Author: Dheeraj Buchha
 * Date: 05-10-2026
 */

import java.util.ArrayList;

class Player {
    String name;
    String position;

    Player(String name, String position) {
        this.name = name;
        this.position = position;
    }

    void display() {
        System.out.println("Player: " + name + ", Position: " + position);
    }
}

class Team {
    String teamName;
    ArrayList<Player> players = new ArrayList<>(); // aggregation

    Team(String teamName) {
        this.teamName = teamName;
    }

    void addPlayer(Player player) {
        players.add(player); // add existing player
    }

    /* Display team and players */
    void display() {
        System.out.println("Team: " + teamName);
        for (Player p : players) {
            p.display();
        }
    }
}

public class PlayerTeam {
    public static void main(String[] args) {
        Player p1 = new Player("Dheeraj", "Forward");
        Player p2 = new Player("Rahul", "Goalkeeper");

        Team team = new Team("Warriors");
        team.addPlayer(p1);
        team.addPlayer(p2);

        team.display();
    }
}
