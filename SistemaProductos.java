import java.io.*;
import java.util.*;

public class SistemaProductos {
    public static void main(String[] args) throws Exception {
        File archivo = new File("productos.txt");
        Scanner sc = new Scanner(archivo);
        double total = 0, maxSubtotal = 0;
        String nombreMayor = "";

        while (sc.hasNext()) {
            String nombre = sc.next();
            double precio = sc.nextDouble();
            int cantidad = sc.nextInt();
            double subtotal = precio * cantidad;

            System.out.println(nombre + " - Subtotal: " + subtotal);
            total += subtotal;

            if (subtotal > maxSubtotal) {
                maxSubtotal = subtotal;
                nombreMayor = nombre;
            }
        }

        sc.close();

        System.out.println("Total: " + total);
        System.out.println("Producto mayor: " + nombreMayor);
    }
}