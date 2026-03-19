import java.util.Scanner;

public class Game {
    Scanner scanner = new Scanner(System.in);
    String motSecret = "coquelicot";
    String motCache = "__________";
    int nbrEssais = 10;

    public void start(){
        while(nbrEssais > 0 && !motCache.equals(motSecret))
        {
            System.out.println("Essais : " + nbrEssais);
            System.out.println(motCache);
            String lettre = scanner.nextLine();

            String nouveauMot = "";

            for(int i = 0; i < motSecret.length(); i++)
            {
                if(motSecret.charAt(i) == lettre.charAt(0))
                {
                    nouveauMot += lettre.charAt(0);
                }
                else
                {
                    nouveauMot += motCache.charAt(i);
                }
            }
        }
    }

}
