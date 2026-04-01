package basics;

import java.util.*;
public class takeinput {
    public static void main(String[] args){
        System.out.print("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        System.out.println("You entered "+ number);
        sc.nextLine();
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        System.out.println(str);
        sc.close();
    }
}
