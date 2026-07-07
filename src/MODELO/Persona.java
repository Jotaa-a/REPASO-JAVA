
package MODELO;



public abstract class Persona {
    private int id;
    private String tipo_documento;
    private String documento;
    private String nombre;
    private String apellido;
    private String correo;
    private int edad;
    private boolean mayor_edad;
    
    public Persona(int id, String tipo_documento, String documento, String nombre, String apellido, String correo, int edad){
        this.id = id;
        this.tipo_documento = tipo_documento;
        this.documento = documento;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.edad = edad;
        this.mayor_edad = edad >= 18;
    }

    
    
    public int getId() {
        return id;
    }
    
    public void setId(int id){
        this.id = id;
    }
    
    public String getTipo_documento() {
        return tipo_documento;
    }
    
    public void setTipoDocumento(String tipoDocumento){
        this.tipo_documento = tipoDocumento;
    }

    public String getDocumento() {
        return documento;
    }
    
    public void setDocumento(String documento){
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }
    
    public void setApellido(String apellido){
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }
    
    public void setCorreo(String correo){
        this.correo = correo;
    }

    public int getEdad() {
        return edad;
    }
    
    public void setEdad(int edad){
        this.edad = edad;
    }
    
    public String presentacion(){
        return"""
               %s %s es %s""".formatted(nombre, apellido, mayor_edad?"Mayor de edad" : "Menor de edad");
    }
    
    @Override
    public String toString() {
        return """
               ***************************
               ID:              %s
               TIPO DOCUMENTO   %s
               DOCUEMNTO        %s
               NOMBRE:          %s
               APELLIDO         %s
               EDAD:            %s
               MAYOR DE EDAD:   %s
               """.formatted(id, tipo_documento, documento, nombre, apellido, edad, presentacion());
    }
    
    
}
