import java.util.Scanner;

public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.print("a = ");
    double a = scanner.nextDouble();
    System.out.print("b = ");
    double b = scanner.nextDouble();
    System.out.print("c = ");
    double c = scanner.nextDouble();

    QuadraticEquation equation = new QuadraticEquation(a, b, c);
    double delta;

    delta = equation.getDiscriminant();

    if (delta > 0) {
        System.out.printf("The equation has two roots: %.2f and %.2f\n", equation.getRoot1(), equation.getRoot2());
    } else if (delta == 0) {
        System.out.printf("The equation has one double root: %.2f\n", equation.getRoot1());
    } else {
        System.out.println("The equation has no roots!");
    }


}