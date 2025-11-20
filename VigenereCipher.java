import java.util.ArrayList;
public class VigenereCipher
{
    public static void main (String[] args) {
        System.out.println(encode("ATTACK!ATDAWN", "LEMON")); // check encode with nonletter
        System.out.println(decode("LXFOPV!EFRNHR", "LEMON")); // check decode with non letter
    }
    
    public static String encode(String plainText, String keyword) {
        String code = "";
        String key = "";
        int ind = 0;
        int k = 0;
        
        // make repeated key 
        while (ind < plainText.length()) {
            if (Character.isLetter(plainText.charAt(ind))) {
            key += keyword.charAt(k%keyword.length());
            k++; // add letter
        } else key += plainText.charAt(ind); // add nonletter without increasing index of key
        ind++;
        }
        
        for (int i = 0; i < plainText.length(); i++) {
            char t = plainText.charAt(i);
            char n = key.charAt(i);
            
            if (Character.isLetter(t)) {
                int baset = 97;
                
                if (n >= 97) n -=97;
                else n-=65;
                
                if (t >= 97) baset = 97;
                else baset = 65;
                
                t -= baset;
                t = (char)((t + n)%26 + baset); // convert letter
            }
            
            code += t; 
        }
        
        return code;
    }
    
    public static String decode (String cipherText, String keyword) {
        String ans = "";
        String key = "";
        int ind = 0;
        int k = 0;
        // make repeatede key by looping the keyword
        while (ind < cipherText.length()) {
            if (Character.isLetter(cipherText.charAt(ind))) {
            key += keyword.charAt(k%keyword.length());
            k++;
        } else key += cipherText.charAt(ind); // add nonletters without increasing key index
            ind++;
        }
        
        for (int i = 0; i < cipherText.length(); i++) {
            char t = cipherText.charAt(i);
            char n = key.charAt(i);
            
            if (Character.isLetter(t)) {
                int base = 97;
                
                if (n >= 97) n -=97;
                else n-=65;
                
                if (t >= 97) base = 97;
                else base = 65;
                
                t -= base;
                t = (char)((t + (26-n))%26 + base); // convert letter
            }
            
            ans += t;
        }
        
        
        return ans;
    }
    
}