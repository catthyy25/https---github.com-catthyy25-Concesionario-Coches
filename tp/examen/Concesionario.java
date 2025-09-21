package tp.examen;

import java.util.*;

public class Concesionario {
    private String nombre;
    private double presupuesto;
    private List<Arrendatario> arrendatarios;
    
    public Concesionario(String nombre, double presupuesto) {
        this.nombre = nombre;
        this.presupuesto = presupuesto;
        this.arrendatarios = new ArrayList<>();
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public double getPresupuesto() {
        return presupuesto;
    }
    
    public void addArrendatario(Arrendatario arrendatario) {
        removeArrendatario(arrendatario.getNombre());
        arrendatarios.add(arrendatario);
    }
    
    public void removeArrendatario(String nombre) {
        Iterator<Arrendatario> iterator = arrendatarios.iterator();
        while(iterator.hasNext()) {
            Arrendatario arrendatario = iterator.next();
            if (arrendatario.getNombre().equals(nombre)) {
                iterator.remove();
            }
        }
    }
    
    public double cuotaMensual(Arrendatario arrendatario) {
        return arrendatario.cuotaTotal();
    }
    
    public Arrendatario getArrendatario(String nombre) {
        for (Arrendatario arrendatario : arrendatarios) {
            if (arrendatario.getNombre().equals(nombre)) {
                return arrendatario;
            }
        }
        return null;
    }
    
    public List<String> getVehiculosDistintos() {
        List<String> tipos = new ArrayList<>();
        int autobuses = 0;
        int camiones = 0;
        int motocicletas = 0;
        int turismos = 0;
        for (Arrendatario arrendatario: arrendatarios) {
            for (Vehiculo vehiculo: arrendatario.getVehiculos()) {
                if (vehiculo.getTipo().equals("autobús")) {
                    autobuses++;
                }
                if (vehiculo.getTipo().equals("camión")) {
                    camiones++;
                }
                if (vehiculo.getTipo().equals("motocicleta")) {
                    motocicletas++;
                }
                if (vehiculo.getTipo().equals("turismo")) {
                    turismos++;
                }

            }
            tipos.add("autobús: " + autobuses + "\n");
            tipos.add("camión: " + camiones + "\n");
            tipos.add("motocicleta" + motocicletas + "\n");
            tipos.add("turismo: " + turismos + "\n");
        }
        return tipos;
    }   
    
    @Override
    public String toString() {
        arrendatarios.sort((a1, a2) -> a1.getNombre().compareTo(a2.getNombre()));   ///////////
        
        String resultado = "";
        for (Arrendatario arrendatario : arrendatarios) {
            resultado += arrendatario.toString();
        }
        
        return resultado;
    }
}