import java.util.*;

public class exercice4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String ch = sc.nextLine().toLowerCase();

        int[] tab = new int[26];

        for(int i=0;i<ch.length();i++){
            char c = ch.charAt(i);
            if(c >= 'a' && c <= 'z'){
                tab[c - 'a']++;
            }
        }

        for(int i=0;i<26;i++){
            if(tab[i] > 0){
                char lettre = (char)(i + 'a');
                System.out.println(tab[i] + " fois la lettre " + lettre);
            }
        }
    }
}