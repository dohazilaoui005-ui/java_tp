import java.util.*;

public class exercice2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String v = sc.next();

        if(!v.endsWith("er")){
            System.out.println("Erreur");
            return;
        }

        String r = v.substring(0, v.length()-2);

        System.out.println("je " + r + "e");
        System.out.println("tu " + r + "es");
        System.out.println("il " + r + "e");
        System.out.println("nous " + r + "ons");
        System.out.println("vous " + r + "ez");
        System.out.println("ils " + r + "ent");
    }
}