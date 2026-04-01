import java.util.*;

public class exercice1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre d'etudiants: ");
        int n = sc.nextInt();

        double[] notes = new double[n];

        for(int i=0;i<n;i++){
            notes[i] = sc.nextDouble();
        }

        Arrays.sort(notes);

        for(double x : notes){
            System.out.print(x + " ");
        }
        System.out.println();

        double somme = 0;
        for(double x : notes){
            somme += x;
        }
        System.out.println("Moyenne: " + (somme/n));

        System.out.println("Min: " + notes[0]);
        System.out.println("Max: " + notes[n-1]);

        System.out.print("Note a chercher: ");
        double val = sc.nextDouble();

        int c = 0;
        for(double x : notes){
            if(x == val) c++;
        }
        System.out.println("Nombre: " + c);
    }
}