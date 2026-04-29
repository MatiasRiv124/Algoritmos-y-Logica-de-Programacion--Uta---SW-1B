#include <iostream>
#include <fstream>
using namespace std;

int main() {
    ifstream archivo("productos.txt");
    string nombre, nombreMayor;
    double precio, total = 0, maxSubtotal = 0;
    int cantidad;

    while (archivo >> nombre >> precio >> cantidad) {
        double subtotal = precio * cantidad;
        cout << nombre << " - Subtotal: " << subtotal << endl;
        total += subtotal;

        if (subtotal > maxSubtotal) {
            maxSubtotal = subtotal;
            nombreMayor = nombre;
        }
    }

    archivo.close();

    cout << "Total: " << total << endl;
    cout << "Producto mayor: " << nombreMayor << endl;

    return 0;
}
