import java.util.Scanner;

void main() {

    Scanner scanner = new Scanner(System.in);

    System.out.print("Ingrese nota del primer parcial: ");
    double parcial1 = scanner.nextDouble();

    System.out.print("Ingrese nota del segundo parcial: ");
    double parcial2 = scanner.nextDouble();

    System.out.print("Ingrese nota del tercer parcial: ");
    double parcial3 = scanner.nextDouble();

    double promedio = (parcial1 + parcial2 + parcial3) / 3;

    if (promedio >= 7) {
        System.out.println("El alumno está promocionado. Promedio: " + promedio);
    } else {
        System.out.println("El alumno no está promocionado. Promedio: " + promedio);
    }
}
