import java.util.Scanner;
public class ChallengePS2 {
    public static void main(String[] args){
    int robotX = 0;
    int robotY = 0;
    boolean endLoop = true;
    boolean didChange;
    Scanner scanner = new Scanner(System.in);
        String command3;
    while(endLoop) {
        System.out.print("Entrez votre commande : ");
        command3 = scanner.nextLine().toLowerCase();
        switch (command3) {
            case "up":
                robotY++;
                didChange = true;
                break;
            case "down":
                robotY--;
                didChange = true;
                break;
            case "left":
                robotX--;
                didChange = true;
                break;
            case "right":
                robotX++;
                didChange = true;
                break;
            case "stop":
                System.out.println("Position finale : ("+robotX+","+robotY+")");
                endLoop = false;
                didChange = false;
                break;
            default:
                System.out.println(" Vous pouver utiliser :UP, LEFT, RIGHT, DOWN et STOP . SEULEMENT !!!");
                didChange = false;
                break;
        }
        if(robotX == 0 && robotY == 0 && didChange){
            System.out.println("Le robot est revenu au point de départ");
        }
    }

    }
}
