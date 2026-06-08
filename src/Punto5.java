import java.util.Scanner;

void main() {

    Scanner scanner = new Scanner(System.in);

    System.out.print("Ingrese el valor de x: ");
    int x = scanner.nextInt();

    System.out.print("Ingrese el valor de y: ");
    int y = scanner.nextInt();

    if (x == 0 || y == 0) {
        System.out.println("Los valores no pueden ser cero.");
    } else if (x > 0 && y > 0) {
        System.out.println("El punto se ubica en el 1° cuadrante.");
    } else if (x < 0 && y > 0) {
        System.out.println("El punto se ubica en el 2° cuadrante.");
    } else if (x < 0 && y < 0) {
        System.out.println("El punto se ubica en el 3° cuadrante.");
    } else {
        System.out.println("El punto se ubica en el 4° cuadrante.");
    }
}