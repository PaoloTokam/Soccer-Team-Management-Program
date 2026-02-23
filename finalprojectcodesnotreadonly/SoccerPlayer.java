public class SoccerPlayer {
    public String name;
    public int rating;
    public String position;
    public int gamesPlayed;
    public int goals;
    public int assists;
    public int fouls;
    public int yellowCards;
    public int redCards;
    public int saves;  // New field for goalkeepers' saves

    // Constructor to initialize the SoccerPlayer object
    public SoccerPlayer(String name, int rating, String position, int gamesPlayed, int goals, int assists, int fouls, int yellowCards, int redCards, int saves) {
        this.name = name;
        this.rating = rating;
        this.position = position;
        this.gamesPlayed = gamesPlayed;
        this.goals = goals;
        this.assists = assists;
        this.fouls = fouls;
        this.yellowCards = yellowCards;
        this.redCards = redCards;
        this.saves = saves;  // Initialize the new field
    }

    @Override
    public String toString() {
        return name + " - Rating: " + rating + ", Position: " + position + ", Games: " + gamesPlayed + ", Goals: " + goals +
               ", Assists: " + assists + ", Fouls: " + fouls + ", Yellow Cards: " + yellowCards + ", Red Cards: " + redCards +
               (position.equals("Goalkeeper") ? ", Saves: " + saves : "");  // Include saves in the string representation for goalkeepers
    }
}
