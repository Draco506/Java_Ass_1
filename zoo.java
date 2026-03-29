import java.util.Scanner;

public class Zoo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the animal's name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter the animal's color: ");
        String color = scanner.nextLine();
        
        System.out.print("Enter the animal's favorite food: ");
        String favfood = scanner.nextLine();
        
        System.out.print("Enter the animal's age: ");
        int age = scanner.nextInt();
        
        // Create an instance of Animal
        Animal animal = new Animal();
        animal.setName(name);
        animal.setFavfood(favfood);
        animal.setAge(age);
        animal.setColor(color);
        
        System.out.println("\nAnimal Details:");
        animal.printInfo();
        
        scanner.close();
    }
}
