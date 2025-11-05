import java.util.Scanner;
public class ChallengePS1 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez le nombre d’unités consommées (en kWh) : ");
        double units = scanner.nextDouble();
        double total;
        if(units <= 100) {
            total = units*0.8;
        }else if(units <= 300){
            total = 80+(units-100)*1.2;
        }else{
            total = 80+200*1.2+(units-300)*1.5;
        }
        System.out.println("Facture avant taxe : "+total+" MAD");
        double tax = total*0.1;
        total += tax;
        System.out.println("Taxe (10%) : "+tax+" MAD");
        System.out.println("Facture totale : "+total+" MAD");
        scanner.close();
    }
}
