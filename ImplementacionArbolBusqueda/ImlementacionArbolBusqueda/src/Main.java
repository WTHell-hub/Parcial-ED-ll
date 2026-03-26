import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArbolBusqueda<Integer> arbol = new ArbolBusqueda<>();

        System.out.println("Insertando los datos");

        for (int i = 0; i < 10000000; i++) {
            arbol.insertar((int)(Math.random() * 100000000));
        }

        System.out.println("Size: " + arbol.size());
        System.out.println("Min: " + arbol.minimo());
        System.out.println("Max: " + arbol.maximo());

        int buscar = (int)(Math.random() * 100000000);
        boolean encontrado = arbol.buscar(buscar);

        System.out.println("Buscar " + buscar + ": " + encontrado);

        Scanner scanner = new Scanner(System.in);

        System.out.print("¿Quieres ver el recorrido inorden del árbol?: ");
        String respuesta = scanner.next();

        if (respuesta.equalsIgnoreCase("s")) {
            arbol.recorridoInorden();
        }

        scanner.close();
    }
}