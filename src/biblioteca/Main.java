package biblioteca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Bienvenidos al sistema de biblioteca");
        System.out.println("1. Salir");
        System.out.println("2. Seleccionar una opcion");
        try {
            int opcion = sc.nextInt();
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
