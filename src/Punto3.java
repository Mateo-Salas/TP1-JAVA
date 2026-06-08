import java.util.Scanner;

void main() {

    Scanner scanner = new Scanner(System.in);

    System.out.print("Ingrese un número (1-99): ");
    int numero = scanner.nextInt();

    if (numero < 1 || numero > 99) {
        System.out.println("El número ingresado no es válido.");
    } else if (numero >= 10) {
        System.out.println("El número tiene dos dígitos.");
    } else {
        System.out.println("El número tiene un dígito.");
    }
}
