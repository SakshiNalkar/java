package Unit1;/*
3.A restaurant has a menu where each item has a unique code (e.g., 1 for Pizza, 2 for Burger, 3
for Pasta). Write a program that takes the code as input and displays the corresponding item
name using a switch statement.
 */
import java.util.*;

public class ItemSelection {
    public static void main(String [] arg)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("1.Pizza");
        System.out.println("2.Burger");
        System.out.println("3.Pasta");

        System.out.println("Enter Your Choice:");
        int choice=sc.nextInt();

        switch (choice)
        {
            case 1:
                System.out.println("You Choose 1.Pizza ");
                break;
            case 2:
                System.out.println("You Choose 2.Burger ");
                break;

            case 3:
                System.out.println("You Choose 3.Pasta ");
                break;

            default:
                System.out.println("You Enter A Wrong Choice.");
        }

    }
}
