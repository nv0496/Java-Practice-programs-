import java.util.Scanner;

public class Car {
    String model, color;
    int year;
    Scanner input = new Scanner(System.in);

    public void getInfo() {
        System.out.println("Enter the model of the car");
        model = input.nextLine();

        System.out.println("Enter the color of the car");
        color = input.nextLine();

        System.out.println("Enter the year of purchase of the car");
        year = input.nextInt();
    }

    public void carInfo() {
        System.out.println("The model of the car: " + model);
        System.out.println("The color of the car: " + color);
        System.out.println("The year of purchase of the car: " + year);
    }

    public static void main(String[] args) {
        Car c1 = new Car();
        c1.getInfo();
        c1.carInfo();
    }
}
