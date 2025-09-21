package tp.examen;

import java.util.*;

public class Arrendatario{
    private String nombre;
    private List<Vehiculo> vehiculos;
    
    public Arrendatario(String nombre){
        this.nombre = nombre;
        this.vehiculos = new ArrayList<>();
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public void addVehiculo(Vehiculo vehiculo){
        if (!vehiculos.contains(vehiculo)){
                vehiculos.add(vehiculo);
        }
    }
    
    public void removeVehiculo(String matricula){
        Iterator<Vehiculo> iterator = vehiculos.iterator();
        while(iterator.hasNext()){
            Vehiculo vehiculo = iterator.next();
            if (vehiculo.getMatricula() == matricula){
                iterator.remove();
            }
        }
    }
    
    public List<Vehiculo> getVehiculos(){
        List<Vehiculo> listaVehi = new ArrayList<>(vehiculos);
        return listaVehi;
    }
    
    public double cuotaTotal(){
        double count = 0.0;
        for (Vehiculo vehiculo : vehiculos){
            count += vehiculo.getCuota();
        }
        return count;
    }
    
    @Override
    public String toString(){
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < vehiculos.size(); i++) {
            result.append((i + 1)).append(") ").append(vehiculos.get(i)).append("\n");
        }
        return result.toString();
    }
    
    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (this == null || !(obj instanceof Arrendatario)){
            return false;
        }
        Arrendatario other = (Arrendatario) obj;
        return Objects.equals(this.getNombre(), other.getNombre());
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(nombre);
    }
    
    public int compareTo(Arrendatario other){
        return this.nombre.compareTo(other.nombre); //diferente pq no es un entero es una string
    }
    
}