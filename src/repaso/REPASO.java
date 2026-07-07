
package repaso;

import MODELO.Cliente;
import MODELO.Empleado;
import MODELO.Persona;

public class REPASO {

    
    public static void main(String[] args) {
    /*
        POO:
        ABSTRACCION: Aqui se define de que manera una clase se comportará, que funciones o métodos
        tendrá, me procupo solo por conocer el funcionamiento y mpas adelante entregariua o programaria la lógica.
        
        ENCAPSULAMIENTO:public, protectec, private & default
        
        HERENCIA: 
        */
       
        Empleado e2 = new Empleado(4600000, "KevinPro", "325471",3, "C.C.", "1008", "Kevin", "Madona", "MadonaPro@gmail.com", 15);
        Cliente c3 = new Cliente(30,2, "C.C.", "1007", "Irma", "velazques", "Velocasques@gmail.com", 24);
        Empleado e = new Empleado(5000000, "Davinson", "Davicrack321", 1, "C.C.", "1006", "Davinson", "Sanchez", "Davicrack@gmail.com", 30);
        
        
        System.out.println(e);
        System.out.println(e2);
        System.out.println(c3);
        
        
    }
    
}
