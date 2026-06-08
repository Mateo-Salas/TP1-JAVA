import java.util.Scanner;

void main() {

    Scanner scanner = new Scanner(System.in);

    System.out.print("Ingrese el día: ");
    int dia = scanner.nextInt();

    System.out.print("Ingrese el mes: ");
    int mes = scanner.nextInt();

    System.out.print("Ingrese el año: ");
    int año = scanner.nextInt();

    if (dia < 1 || dia > 31 || mes < 1 || mes > 12 || año < 1) {
        System.out.println("Fecha inválida.");
    } else if (mes >= 1 && mes <= 3) {
        System.out.println("La fecha " + dia + "/" + mes + "/" + año + " corresponde al primer trimestre del año.");
    } else if (mes >= 4 && mes <= 6) {
        System.out.println("La fecha " + dia + "/" + mes + "/" + año + " corresponde al segundo trimestre del año.");
    } else if (mes >= 7 && mes <= 9) {
        System.out.println("La fecha " + dia + "/" + mes + "/" + año + " corresponde al tercer trimestre del año.");
    } else {
        System.out.println("La fecha " + dia + "/" + mes + "/" + año + " corresponde al cuarto trimestre del año.");
    }
}