import java.util.Scanner;
public class ChallengePS3 {
    public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    System.out.print("Entrez le nombre d'étudiants : ");
    int N = scanner.nextInt();
    System.out.print("Entrez le nombre de bancs : ");
    int M = scanner.nextInt();
    int rest = N-M*2;
    int student = 1;
    for(int i=1;i<=M;i++){
        System.out.println("Banc "+i+" : Étudiant "+student+", Étudiant "+(student+1));
        student += 2;
    }
    if(rest == 0){
        System.out.println("Le nombre de places est proportionnel au nombre d'Étudiant !!! ");
    }else if(rest == 1) {
        System.out.println("Étudiant " + (student) + " ne trouve pas de place");
    }else{
        System.out.println("les Étudiant de " + (student) +" à "+N+" ne trouvent pas de place");
    }
    }
}
