
public class Animal {
    private String name;
    private String favfood;
    private int age;
    private String color;

    public Animal() {
        this.name = "Ivy";
        this.favfood = "steak and fries";
        this.age = 4;
        this.color = "brown";
    }

    public void printInfo() {
        System.out.println("Name: " + name + ", Favorite Food: " + favfood + ", Age: " + age + ", Color: " + color);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFavfood() {
        return favfood;
    }

    public void setFavfood(String favfood) {
        this.favfood = favfood;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.printInfo();
    }
}
