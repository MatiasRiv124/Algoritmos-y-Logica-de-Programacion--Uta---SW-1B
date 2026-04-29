import java.io.*;
import java.util.*;

public class SistemaNotasArchivo {
    public static void main(String[] args) throws Exception {
        File archivo = new File("estudiantes.txt");
        Scanner sc = new Scanner(archivo);
        int total = 0, aprobados = 0;
        double suma = 0;

        while (sc.hasNext()) {
            String nombre = sc.next();
            double n1 = sc.nextDouble();
            double n2 = sc.nextDouble();
            double n3 = sc.nextDouble();
            double promedio = (n1 + n2 + n3) / 3.0;

            if (promedio >= 9)
                System.out.println(nombre + " - Promedio: " + promedio + " - Excelente");
            else if (promedio >= 7)
                System.out.println(nombre + " - Promedio: " + promedio + " - Bueno");
            else
                System.out.println(nombre + " - Promedio: " + promedio + " - Reprobado");

            suma += promedio;
            total++;
            if (promedio >= 7) aprobados++;
        }

        sc.close();

        System.out.println("Total: " + total);
        System.out.println("Aprobados: " + aprobados);
        System.out.println("Promedio general: " + (suma / total));
    }
}