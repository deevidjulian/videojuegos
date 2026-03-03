
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ejer2 personaje = null;
        int opcion;

        do {
            System.out.println("1. Crear personaje");
            System.out.println("2. Mostrar estado");
            System.out.println("3. Ganar experiencia");
            System.out.println("4. Subir nivel");
            System.out.println("5. Recibir daño");
            System.out.println("6. Curarse");
            System.out.println("7. Salir");
            System.out.print("Opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // Limpia el buffer

            switch (opcion) {

                case 1:
                    System.out.print("Nombre del personaje: ");
                    String nombre = sc.nextLine();
                    personaje = new ejer2(nombre);
                    break;

                case 2:
                    if (personaje != null) personaje.mostrarEstado();
                    else System.out.println("Primero debes crear un personaje.");
                    break;




