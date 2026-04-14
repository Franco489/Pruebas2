<<<<<<< HEAD
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 *
 * @author USUARIO
 */
public class Marca {
    public static String Nombre;
    public String Pais;

    public Marca(String Nombre, String Pais) {
        this.Nombre = Nombre;
        this.Pais = Pais;
    }

    public String getNombre() {
        return Nombre;
    }

    public String getPais() {
        return Pais;
    }
    
    
    
=======
package domain;

public class Marca {
    private String descripcion;

    public Marca(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return nombre;
    }
>>>>>>> feature/marcas
}
