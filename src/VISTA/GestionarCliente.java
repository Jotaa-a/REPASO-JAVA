
package VISTA;

import MODELO.Cliente;
import java.util.ArrayList;
import java.util.Scanner;


public class GestionarCliente {
    
    private ArrayList<Cliente> clientes;
    
    private int calcularId(){
        return !clientes.isEmpty()?clientes.get(clientes.size()-1).getId()+1 : 1;
    }
    
    public GestionarCliente(ArrayList<Cliente> clientes){
        this.clientes = clientes;
    }
    
    private void agregarCleinte(){
        try{
            int id = calcularId();
            
            System.out.println("Ingrese el nombre");
            String nombre = new Scanner(System.in).next();
            
            System.out.println("Ingrese el tipo de documento");
            String tipo_documento = new Scanner(System.in).next();
            
            System.out.println("Ingrese el documento");
            String documento = new Scanner(System.in).next();
            
            System.out.println("Ingrese el apellido");
            String apellido = new Scanner(System.in).next();
            
            System.out.println("Ingrese el correo");
            String correo = new Scanner(System.in).next();
            
            System.out.println("Ingrese la edad");
            int edad = new Scanner(System.in).nextInt();
            
            System.out.println("Ingrese los puntos del cliente");
            int puntos = new Scanner(System.in).nextInt();
            
            Cliente c = new Cliente(puntos, id, tipo_documento, documento, nombre, apellido, correo, edad);
            clientes.add(c);
            
        }catch (Exception e){
            System.out.println("Operacion cancelada");
        }
    }
    
    private void actualizarCliente(int id){
        try {
            System.out.println("Actualizacion d datos");
            for(Cliente cliente: clientes){
                if(cliente.getId() == id){
                    System.out.println("Ingrese el nuevo nombre: ");
                    String nombre = new Scanner(System.in).next();
                    cliente.setNombre(nombre);
                    
                    System.out.println("Ingrese el nuevo nombre: ");
                    String tipo_documento = new Scanner(System.in).next();
                    cliente.setTipoDocumento(tipo_documento);
                    
                    System.out.println("Ingrese el nuevo nombre: ");
                    String documento = new Scanner(System.in).next();
                    cliente.setDocumento(documento);
                    
                    System.out.println("Ingrese el nuevo nombre: ");
                    String apellido = new Scanner(System.in).next();
                    cliente.setApellido(apellido);
                    
                    System.out.println("Ingrese el nuevo nombre: ");
                    String correo = new Scanner(System.in).next();
                    cliente.setCorreo(correo);
                    
                    System.out.println("Ingrese el nuevo nombre: ");
                    int edad = new Scanner(System.in).nextInt();
                    cliente.setEdad(edad);
                    
                    System.out.println("Ingrese el nuevo nombre: ");
                    int puntos = new Scanner(System.in).nextInt();
                    cliente.setPuntos(puntos);
                    
                }
            }
            
        } catch (Exception e) {
            System.out.println("Error, operaciion cancelada");
        }
    }
    
    private void eliminarCliente(int id){
        String password = "Admin2026";
        try {
            System.out.println("Eliminar cliente");
            for(Cliente cliente : clientes){
                for (int i = 0; i < 3; i++) {
                    System.out.println("Ingrese la contraseña");
                }
            }
        } catch (Exception e) {
        }
    }
    
    public void GestionCliente(){
        int op = 0;
        do {
            try {
                System.out.println("""
                                   ====  BIENVENIDO  ====
                                   1. Agregar.
                                   2. Actualizar
                                   3. Eliminar
                                   4. Buscar
                                   5. Salir
                                   """);
                op = new Scanner(System.in).nextInt();
                switch (op) {
                    case 1:
                        agregarCleinte();
                        break;
                    case 2:
                        System.out.println("Ingrese el id a actualizar");
                        int id = new Scanner(System.in).nextInt();
                        actualizarCliente(id);
                        break;
                    case 3:
                        break;
                    case 4:
                        break;
                    case 5:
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
