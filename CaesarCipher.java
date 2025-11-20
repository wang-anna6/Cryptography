import java.util.ArrayList;
public class CaesarCipher {
    public static void main (String[] args) {
        System.out.println(encode("Zoo",1)); // check encode
        System.out.println(decode("App",1)); // check decode
        findKey("Migyncgym cn cm nby jyijfy hi ihy wuh cguachy uhsnbcha iz qbi xi nby nbcham hi ihy wuh cguachy.");
        /* ^^ key is 20, 
         * spells out "Sometimes it is the people no one can imagine anything 
         * of who do the things no one can imagine."
        */
    }
    
    public static String encode(String plainText, int key) {
        String crypt = "";
        int base = 97;
        for (int i = 0; i < plainText.length(); i++) {
            char x = plainText.charAt(i);
            if (Character.isLetter(x)) {
            if (x >= 97) base = 97;
            else if (x >= 65) base = 65;
            char n = (char)((((x-base) + key))%26 + base);
            
            crypt += n; // add letter
        } else crypt += x; // add non letter
        }
        
        return crypt;
        
    }
    
    public static String decode(String cipherText, int key) {
        String txt = "";
        int base = 97;
        for (int i = 0; i < cipherText.length(); i++) {
            char x = cipherText.charAt(i);
            if (Character.isLetter(x)) {
            if (x >= 97) base = 97;
            else if (x >= 65) base = 65;
            char n = (char)(((x-base)+(26-key)) % 26 + base);
            txt += n; // add letter
        } else txt += x; // add nonletter
        }
        return txt;
    }
    
    public static void findKey(String cipherText) {
        int key = -1;
        for (int num = 0; num < 26; num++) {
            System.out.println(decode(cipherText, num));
        } // list out all possibilities of the key and read which one is english
        
    }
    
}