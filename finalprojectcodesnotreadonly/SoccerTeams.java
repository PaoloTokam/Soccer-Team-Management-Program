import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Collections;
import java.util.Comparator;


public class SoccerTeams {
    public static BinaryTree realMadrid = new BinaryTree();
    public static BinaryTree barcelona = new BinaryTree();
    public static Map<String, String> gameHistory = new HashMap<>();

    // Main method to run the program
    public static void main(String[] args) {
        addInitialPlayers();
        Scanner sc = new Scanner(System.in);
        int choice;

        // Display menu and handle user choices
        do {
            System.out.println();
            System.out.println("\nMenu:");
            System.out.println("______________________________________________________");
            System.out.println("1. Display the two binary tree visualizations");
            System.out.println("2. Search for a player and their statistics");
            System.out.println("3. Compare between two or more players on statistics");
            System.out.println("4. Rank players by specific statistics");
            System.out.println("5. Add a player and their statistics");
            System.out.println("6. Remove a player");
            System.out.println("7. Add a new team");
            System.out.println("8. Display game history");
            System.out.println("9. Predict the winner of the next match");
            System.out.println("10. Exit");
            System.out.println();
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            // Handle each menu option
            switch (choice) {
                case 1:
                    displayTrees();
                    break;
                case 2:
                    searchPlayer(sc);
                    break;
                case 3:
                    comparePlayers(sc);
                    break;
                case 4:
                    rankPlayers(sc);
                    break;
                case 5:
                    addPlayer(sc);
                    break;
                case 6:
                    removePlayer(sc);
                    break;
                case 7:
                    addNewTeam(sc);
                    break;
                case 8:
                    displayGameHistory();
                    break;
                case 9:
                    predictWinner();
                    break;
                case 10:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 10);
        sc.close();
    }

    // Method to add initial players to the teams
    public static void addInitialPlayers() {
        // Adding players to Real Madrid
        realMadrid.insert(new SoccerPlayer("Courtois", 89, "Goalkeeper", 10, 0, 0, 2, 0, 0, 45));
        realMadrid.insert(new SoccerPlayer("Carvajal", 85, "Defender", 12, 1, 2, 4, 2, 0, 0));
        realMadrid.insert(new SoccerPlayer("Militao", 84, "Defender", 11, 2, 1, 5, 2, 0, 0));
        realMadrid.insert(new SoccerPlayer("Rudiger", 86, "Defender", 13, 1, 1, 3, 1, 0, 0));
        realMadrid.insert(new SoccerPlayer("Mendy", 83, "Defender", 9, 0, 1, 3, 1, 0, 0));
        realMadrid.insert(new SoccerPlayer("Tchouameni", 85, "Midfielder", 10, 1, 2, 4, 2, 0, 0));
        realMadrid.insert(new SoccerPlayer("Camavinga", 84, "Midfielder", 12, 1, 3, 2, 1, 0, 0));
        realMadrid.insert(new SoccerPlayer("Bellingham", 88, "Midfielder", 14, 3, 6, 1, 0, 0, 0));
        realMadrid.insert(new SoccerPlayer("Valverde", 87, "Midfielder", 11, 2, 5, 3, 2, 0, 0));
        realMadrid.insert(new SoccerPlayer("Mbappe", 90, "Forward", 11, 8, 4, 2, 1, 0, 0));
        realMadrid.insert(new SoccerPlayer("Vinicius", 86, "Forward", 14, 6, 4, 3, 2, 0, 0));

        // Adding players to Barcelona
        barcelona.insert(new SoccerPlayer("Ter Stegen", 90, "Goalkeeper", 10, 0, 0, 1, 0, 0, 50));
        barcelona.insert(new SoccerPlayer("Kounde", 86, "Defender", 12, 1, 2, 6, 2, 0, 0));
        barcelona.insert(new SoccerPlayer("Araujo", 84, "Defender", 11, 1, 1, 4, 3, 0, 0));
        barcelona.insert(new SoccerPlayer("Christensen", 85, "Defender", 13, 1, 1, 3, 1, 0, 0));
        barcelona.insert(new SoccerPlayer("Balde", 83, "Defender", 9, 1, 2, 2, 1, 0, 0));
        barcelona.insert(new SoccerPlayer("Gavi", 87, "Midfielder", 14, 1, 3, 5, 2, 1, 0));
        barcelona.insert(new SoccerPlayer("Pedri", 86, "Midfielder", 13, 4, 3, 3, 1, 0, 0));
        barcelona.insert(new SoccerPlayer("Frenkie de Jong", 87, "Midfielder", 12, 3, 4, 2, 1, 0, 0));
        barcelona.insert(new SoccerPlayer("Yamal", 85, "Forward", 12, 5, 2, 2, 0, 0, 0));
        barcelona.insert(new SoccerPlayer("Lewandowski", 90, "Forward", 11, 7, 3, 2, 1, 0, 0));
        barcelona.insert(new SoccerPlayer("Raphinha", 84, "Forward", 13, 5, 4, 1, 1, 0, 0));
    }

    // Method to display the binary trees of both teams
    public static void displayTrees() {
        System.out.println("\nReal Madrid Players:");
        System.out.println("_____________________________________________________________________________________________________________________");
        realMadrid.inorder();
        System.out.println("\nBarcelona Players:");
        System.out.println("_____________________________________________________________________________________________________________________");
        barcelona.inorder();
    }

    // Method to search for a player and display their statistics
    public static void searchPlayer(Scanner sc) {
        sc.nextLine();  // Consume newline
        System.out.print("Enter the player's name: ");
        String name = sc.nextLine();

        TreeNode playerNode = realMadrid.searchRec(realMadrid.root, name);
        if (playerNode != null) {
            System.out.println("Player found in Real Madrid:");
            System.out.println(playerNode.player);
            return;
        }

        playerNode = barcelona.searchRec(barcelona.root, name);
        if (playerNode != null) {
            System.out.println("Player found in Barcelona:");
            System.out.println(playerNode.player);
        } else {
            System.out.println("Player not found.");
        }
    }

    // Method to compare statistics of two players
    public static void comparePlayers(Scanner sc) {
        sc.nextLine();  // Consume newline
        System.out.print("Enter the first player's name: ");
        String name1 = sc.nextLine();
        System.out.print("Enter the second player's name: ");
        String name2 = sc.nextLine();
        TreeNode player1 = realMadrid.searchRec(realMadrid.root, name1);
        if (player1 == null) player1 = barcelona.searchRec(barcelona.root, name1);
        TreeNode player2 = realMadrid.searchRec(realMadrid.root, name2);
        if (player2 == null) player2 = barcelona.searchRec(barcelona.root, name2);

        if (player1 != null && player2 != null) {
            System.out.println("Comparison between " + name1 + " and " + name2 + ":");
            System.out.println(player1.player);
            System.out.println(player2.player);
        } else {
            System.out.println("One or both players not found.");
        }
    }

    // Method to rank players by specific statistics
    public static void rankPlayers(Scanner sc) {
    System.out.println("Rank players by: 1) Games Played 2) Goals 3) Assists 4) Fouls 5) Yellow Cards 6) Red Cards");
    int choice = sc.nextInt();
    List<SoccerPlayer> allPlayers = new ArrayList<>();
    addPlayersToList(realMadrid.root, allPlayers);
    addPlayersToList(barcelona.root, allPlayers);

    switch (choice) {
        case 1:
            Collections.sort(allPlayers, Comparator.comparingInt(player -> player.gamesPlayed));
            break;
        case 2:
            Collections.sort(allPlayers, Comparator.comparingInt(player -> player.goals));
            break;
        case 3:
            Collections.sort(allPlayers, Comparator.comparingInt(player -> player.assists));
            break;
        case 4:
            Collections.sort(allPlayers, Comparator.comparingInt(player -> player.fouls));
            break;
        case 5:
            Collections.sort(allPlayers, Comparator.comparingInt(player -> player.yellowCards));
            break;
        case 6:
            Collections.sort(allPlayers, Comparator.comparingInt(player -> player.redCards));
            break;
        default:
            System.out.println("Invalid choice.");
            return;
    }
    for (SoccerPlayer player : allPlayers) {
        System.out.println(player);
    }
}

private static void addPlayersToList(TreeNode node, List<SoccerPlayer> players) {
    if (node != null) {
        addPlayersToList(node.left, players);
        players.add(node.player);
        addPlayersToList(node.right, players);
    }
}


    // Method to add a new player to a team
    public static void addPlayer(Scanner sc) {
        sc.nextLine();  // Consume newline
        System.out.print("Enter the team (Real Madrid/Barcelona): ");
        String team = sc.nextLine();
        System.out.print("Enter player's name: ");
        String name = sc.nextLine();
        System.out.print("Enter rating: ");
        int rating = sc.nextInt();
        sc.nextLine();  // Consume newline
        System.out.print("Enter position: ");
        String position = sc.nextLine();
        System.out.print("Enter games played: ");
        int gamesPlayed = sc.nextInt();
        System.out.print("Enter goals: ");
        int goals = sc.nextInt();
        System.out.print("Enter assists: ");
        int assists = sc.nextInt();
        System.out.print("Enter fouls: ");
        int fouls = sc.nextInt();
        System.out.print("Enter yellow cards: ");
        int yellowCards = sc.nextInt();
        System.out.print("Enter red cards: ");
        int redCards = sc.nextInt();
        int saves = 0;
        if (position.equalsIgnoreCase("Goalkeeper")) {
            // Ask the user for saves if the player is a goalkeeper
            System.out.print("Enter saves: ");
            saves = sc.nextInt();
        }

        // Create a new SoccerPlayer object with the provided details
        SoccerPlayer player = new SoccerPlayer(name, rating, position, gamesPlayed, goals, assists, fouls, yellowCards, redCards, saves);

        // Insert the player into the appropriate team's binary tree
        if (team.equalsIgnoreCase("Real Madrid")) {
            realMadrid.insert(player);
        } else if (team.equalsIgnoreCase("Barcelona")) {
            barcelona.insert(player);
        } else {
            System.out.println("Invalid team name.");
        }
    }

    // Method to remove a player from a team
    public static void removePlayer(Scanner sc) {
        sc.nextLine();  // Consume newline
        System.out.print("Enter the team (Real Madrid/Barcelona): ");
        String team = sc.nextLine();
        System.out.print("Enter player's name: ");
        String name = sc.nextLine();

        // Remove the player from the appropriate team's binary tree
        if (team.equalsIgnoreCase("Real Madrid")) {
            realMadrid.delete(name);
        } else if (team.equalsIgnoreCase("Barcelona")) {
            barcelona.delete(name);
        } else {
            System.out.println("Invalid team name.");
        }
    }

    // Method to add a new team -  we couldn't finish this part
    public static void addNewTeam(Scanner sc) {
        System.out.println("We couldn't get to adding a new team");
    }

    // Method to display the game history between Real Madrid and Barcelona
    public static void displayGameHistory() {
        System.out.println("\nReal Madrid vs Barcelona - Last 15 Matches:");
        for (String date : gameHistory.keySet()) {
            System.out.println(date + ": " + gameHistory.get(date));
        }
    }

    // Method to predict the winner of the next match based on the last 3 matches
    public static void predictWinner() {
        System.out.println("Predicting the winner based on the last 3 matches...");
        int realMadridWins = 0, barcelonaWins = 0, draws = 0;

        // Assuming last 3 matches are at the end of the map
        List<String> lastMatches = new ArrayList<>(gameHistory.values());
        int matchesToConsider = Math.min(3, lastMatches.size());  // Consider the last 3 matches or fewer if less than 3

        // Loop through the last 3 matches
        for (int i = lastMatches.size() - matchesToConsider; i < lastMatches.size(); i++) {
            String result = lastMatches.get(i);
            // Increment the appropriate counter based on the match result
            if (result.contains("Real Madrid won")) {
                realMadridWins++;
            } else if (result.contains("Barcelona won")) {
                barcelonaWins++;
            } else if (result.contains("Draw")) {
                draws++;
            }
        }

        // Determine the prediction based on the counters
        if (realMadridWins > barcelonaWins) {
            System.out.println("Prediction: Real Madrid will win the next match.");
        } else if (barcelonaWins > realMadridWins) {
            System.out.println("Prediction: Barcelona will win the next match.");
        } else {
            System.out.println("Prediction: The next match will likely end in a draw.");
        }

        // Print the number of wins and draws
        System.out.println("Last 3 matches results: Real Madrid Wins: " + realMadridWins + ", Barcelona Wins: " + barcelonaWins + ", Draws: " + draws);
    }

    // Static block to initialize the game history between Real Madrid and Barcelona
    static {
        gameHistory.put("2024-12-07", "Real Madrid won 2-1");
        gameHistory.put("2024-10-28", "Barcelona won 3-2");
        gameHistory.put("2024-05-18", "Draw 2-2");
        gameHistory.put("2024-03-22", "Real Madrid won 4-3");
        gameHistory.put("2024-02-15", "Barcelona won 2-1");
        gameHistory.put("2023-12-14", "Real Madrid won 3-1");
        gameHistory.put("2023-09-30", "Draw 1-1");
        gameHistory.put("2023-08-20", "Barcelona won 2-0");
        gameHistory.put("2023-05-01", "Real Madrid won 2-1");
        gameHistory.put("2023-03-15", "Barcelona won 3-0");
        gameHistory.put("2023-01-20", "Draw 1-1");
        gameHistory.put("2022-11-10", "Real Madrid won 4-2");
        gameHistory.put("2022-09-25", "Draw 2-2");
        gameHistory.put("2022-07-15", "Barcelona won 1-0");
        gameHistory.put("2022-05-05", "Real Madrid won 3-1");
    }
}
