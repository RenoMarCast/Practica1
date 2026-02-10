package ito.poo;
public class Mascota {
    private String nombre;
    private int edad;
    private String especie;
    private String raza;

    public Mascota(String nombre,int edad, String especie, String raza){
        this.nombre = nombre;
        this.edad = edad;
        this.especie = especie;
        this.raza = raza;
    }
    public void cumpleAños(){
        this.edad++;
    }
    public String getNombres(){
        return nombre;
    }
    public int getEdad(){
        return edad;
    }
    public String getRaza(){
        return raza;
    }
    public String toString(){
        return "Mascota:{"+nombre+","+edad+","+especie+","+raza+"}";
    }
}
