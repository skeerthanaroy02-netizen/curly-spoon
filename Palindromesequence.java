import java.util.*;


public class Palindromesequence {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your term:");
        String term=sc.nextLine();
        
        String newterm="";
        for(int i=term.length()-1;i>=0;i--){
            char character=term.charAt(i);
            newterm+=character;
            
        }
        
        if(term.equals(newterm)){
            System.out.println("This is a palindrome");
        }else{
            System.out.println("This is not a palindrome");
        }
    }
}
