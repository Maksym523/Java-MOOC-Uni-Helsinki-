import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class SportStatistics {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("File:");
        String searchedFile = scan.nextLine();
        System.out.println("Name:");
        String searchedTeam = scan.nextLine();
        int wins = 0;
        int losses = 0;
        int gamesTotal = 0;
        int teamPoints = 0;
        int opponentTeamPoints = 0;
        
        try (Scanner fileReader = new Scanner(Paths.get(searchedFile))) {
            while (fileReader.hasNextLine()) {
                String allInfo = fileReader.nextLine();
                String[] parts = allInfo.split(",");
                String nameOfTeam = parts[0];
                String nameOfOpponentTeam = parts[1];
                
                if (nameOfTeam.equals(searchedTeam)) {
                    gamesTotal++;
                    teamPoints = Integer.valueOf(parts[2]);
                    opponentTeamPoints = Integer.valueOf(parts[3]);
                    if (teamPoints > opponentTeamPoints) {
                        wins++;
                    } else if (teamPoints < opponentTeamPoints) {
                        losses++;
                    }
                } else if (nameOfOpponentTeam.equals(searchedTeam)) {
                    gamesTotal++;
                    teamPoints = Integer.valueOf(parts[3]);
                    opponentTeamPoints = Integer.valueOf(parts[2]);
                    if (teamPoints > opponentTeamPoints) {
                        wins++;
                    } else if (teamPoints < opponentTeamPoints) {
                        losses++;
                    }
                }
                
            }
        } catch (IOException ex) {
            System.out.println("Error " + ex);
        }
        
        System.out.println("Games: " + gamesTotal);
        System.out.println("Wins: " + wins);
        System.out.println("Losses: " + losses);
    }

}
