package Day_1;

import java.util.Scanner;

public class adventure_project 
{
    private static void startStory(Scanner scanner)
    {
        System.out.println("You wake up in a room… choose left or right");
        String option = scanner.nextLine().toLowerCase();
        while (option != "left" || option != "right") System.out.println("Invalid, pick left or right (no spaces/symbol)");
        if (option == "left") slideScene(scanner);
        else if (option == "right") System.out.println("Poisonous gas leaks in, and you suffocate. The end.");
    }

    private static void slideScene(Scanner scanner)
    {
        System.out.println("You go down a slide.");
        System.out.println("There's a large bulldog. Do you fight? y/n");
        String option = scanner.nextLine().toLowerCase();
        while (option != "y" || option != "n") System.out.println("Invalid response. Pick y/n");
        if (option == "y") System.out.println("A fierce fight occurs but you lose. The end.");
        else if (option == "n") finalScene(scanner);
    }

    private static void finalScene(Scanner scanner)
    {
        System.out.println("You sneak past it, and you see a key. Do you grab it? y/n");
        String option = scanner.nextLine().toLowerCase();
        while (option != "y" || option != "n") System.out.println("Invalid response. Pick y/n");
        if (option == "y") System.out.println("There's a deadly spike trap! You fall into it. The end.");
        else if (option == "n") 
        {
            System.out.println("You waited for a bit, and a trap appeared. You walk around it.");
            System.out.println("You grab the key, and find a door, and wake up. Hope you enjoyed the game!");
        }
    }

    public static void main(String[] args)
    {
        
        Scanner scanner = new Scanner(System.in);        
        startStory(scanner);
        scanner.close();
    }
}
