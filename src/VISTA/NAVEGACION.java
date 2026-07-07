
package VISTA;

import MODELO.Cliente;
import MODELO.Empleado;
import java.util.ArrayList;
import java.util.Scanner;


public class NAVEGACION {
    
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private ArrayList<Empleado> empleados = new ArrayList<>();
    
    public void MenuPrincipal(){
        int op = 0;
        do {
            try {
                System.out.println("""
                                   ====  BIENVENIDO  ====
                                   1. Gestionar cliente.
                                   2. Gestionar empleado
                                   3. Salir
                                   """);
                op = new Scanner(System.in).nextInt();
                switch (op) {
                    case 1:
                        GestionarCliente gn = new GestionarCliente(clientes);
                        break;
                    default:
                        System.out.println("Opcion no encontrada");
                }
            } catch (Exception e) {
            System.out.println("Error. Tipo de dato no valido");
            }
        } while (op != 3);
        
    }
}
