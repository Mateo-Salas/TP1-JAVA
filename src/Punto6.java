import java.util.Scanner;

void main() {

    Scanner scanner = new Scanner(System.in);

    System.out.print("Ingrese la cantidad de triángulos: ");
    int n = scanner.nextInt();

    int equilateros = 0;
    int isosceles = 0;
    int escalenos = 0;

    for (int i = 1; i <= n; i++) {
        System.out.println(" | Triángulo " + i + " | ");
        System.out.print("Ingrese lado 1: ");
        int lado1 = scanner.nextInt();
        System.out.print("Ingrese lado 2: ");
        int lado2 = scanner.nextInt();
        System.out.print("Ingrese lado 3: ");
        int lado3 = scanner.nextInt();

        if (lado1 == lado2 && lado2 == lado3) {
            System.out.println("Es equilátero.");
            equilateros++;
        } else if (lado1 == lado2 || lado2 == lado3 || lado1 == lado3) {
            System.out.println("Es isósceles.");
            isosceles++;
        } else {
            System.out.println("Es escaleno.");
            escalenos++;
        }
    }

    System.out.println("\n--- Resumen ---");
    System.out.println("Equiláteros: " + equilateros);
    System.out.println("Isósceles: " + isosceles);
    System.out.println("Escalenos: " + escalenos);

    int menorCantidad = Math.min(equilateros, Math.min(isosceles, escalenos));

    if (equilateros == menorCantidad) {
        System.out.println("Tipo con menor cantidad: Equilátero.");
    }
    if (isosceles == menorCantidad) {
        System.out.println("Tipo con menor cantidad: Isósceles.");
    }
    if (escalenos == menorCantidad){
        System.out.println("Tipo con menor cantidad: Escaleno.");
    }
}