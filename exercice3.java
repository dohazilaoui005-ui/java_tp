import java.util.*;

public class exercice3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ch = "";
        int choix;

        do{
            System.out.println("1 saisir");
            System.out.println("2 afficher");
            System.out.println("3 inverser");
            System.out.println("4 mots");
            System.out.println("0 quitter");

            choix = sc.nextInt();
            sc.nextLine();

            if(choix == 1){
                ch = sc.nextLine();
            }

            if(choix == 2){
                System.out.println(ch);
            }

            if(choix == 3){
                String inv = "";
                for(int i=ch.length()-1;i>=0;i--){
                    inv += ch.charAt(i);
                }
                System.out.println(inv);
            }

            if(choix == 4){
                String[] t = ch.trim().split("\\s+");
                if(ch.trim().isEmpty()) System.out.println(0);
                else System.out.println(t.length);
            }

            if(choix != 0){
                System.out.println("Frappez une touche");
                sc.nextLine();
            }

        }while(choix != 0);
    }
}