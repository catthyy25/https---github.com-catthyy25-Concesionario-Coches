package tp.examen;

import java.util.*;

/**
* Clase Vehículo que representa los vehículos del concesionario
* @author TP
* @version 21/01/2022
*/
public class Vehiculo{
    private String matricula; // matrícula del vehículo
    private String tipo;  // tipo de la vehículo: "Turismo", "Motocicleta", "Camión" o "Autobús"
    private double cuota; // cuota de alquiler

    /**
    * Constructor al que se le pasa el matricula,
    * el tipo de vehículo y la cuota de alquiler
    * @param matricula, matrícula del vehículo
    * @param tipo, tipo de vehículo
    * @param cuota, cuota de alquiler
    */
    public Vehiculo(String matricula, String tipo, double cuota) {
        this.matricula = matricula;
        this.tipo = tipo;
        this.cuota = cuota;
    }
    
    public String getMatricula() {
        return matricula;
    }
    
    public String getTipo() {
        return tipo;
    }

    public double getCuota() {
        return cuota;
    }
    
    @Override
    public String toString() {
        return "[Matricula: " + matricula + " tipo: " + tipo + " cuota: " + cuota + "]";
    }
    
    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (this == null || !(obj instanceof Vehiculo)){
            return false;
        }
        Vehiculo other = (Vehiculo) obj;
        return Objects.equals(this.getMatricula(), other.getMatricula());
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(getMatricula());
    }
    
    public int compareTo(Vehiculo other){
        return this.matricula.compareTo(other.matricula);   //diferente pq no es un entero es una string
    }
}
