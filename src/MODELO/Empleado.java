
package MODELO;

public class Empleado extends Persona {
    private double salario;
    private String username;
    private String password;
    
    public Empleado(double salario, String username, String password, int id, String tipo_documento, String documento, String nombre, String apellido, String correo, int edad){
        super(id, tipo_documento, documento, nombre, apellido, correo, edad);
        this.salario = salario;
        this.username = username;
        this.password = password;
    }

    public double getSalario() {
        return salario;
    }
    
    public void setSalario(double salario){
        this.salario = salario;
    }

    public String getUsername() {
        return username;
    }
    
    public void getUserName(String username){
        this.username = username;
    }

    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password){
        this.password = password;
    }

    @Override
    public String toString() {
        return super.toString() + """ 
            USERNAME:        %s
            PASSWORD:        %s
            SALARIO:         %s
            """. formatted(username, password, salario); 
    }
    
    
}
