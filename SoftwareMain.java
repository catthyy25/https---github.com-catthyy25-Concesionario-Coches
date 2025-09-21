import tp.examen.Concesionario;
import tp.examen.Arrendatario;
import tp.examen.Vehiculo;


public class SoftwareMain {
    public static void main(String[] args){
        Concesionario miConcesionario = new Concesionario("PepitoRentaCar", 18000);
        initConcesionario(miConcesionario);
        System.out.println(miConcesionario);
        // RESULTADO MOSTRADO EN LA CONSOLA:
        // Ana: 9.5
        // 1) [Matricula: ml tipo: Motocicleta cuota: 2.0]
        // 2) [Matricula: t1 tipo: Turismo cuota: 7.0]
        // 3) [Matricula: c3 tipo: Camión cuota: 0.5]
        //
        // Carla:17.0
        // 1) [Matricula: t2 tipo: Turismo cuota: 9.0]
        // 2) [Matricula: m2 tipo: Motocicleta cuota: 2.0]
        // 3) [Matricula: t4 tipo: Turismo cuota: 5.0]
        // 4) [Matricula: c2 tipo: Camión cuota: 1.0]
        // Pablo:9.5
        // 1) [Matricula: m3 tipo: Motocicleta cuota: 1.51
        // 2) [Matricula: t3 tipo: Turismo cuota: 7.0]
        // 3) [Matricula: cl tipo: Camión cuota: 1.0]
        //
        // Yasmina: 21.0
        // 1) [Matricula: al tipo: Autobús cuota: 9.0]
        // 2) [Matricula: a2 tipo: Autobús cuota: 12.0]
        }
        /**
        * Inicializa el concesionario con varios arrendatario
        * con sus correspondientes vehiculos
        */
        private static void initConcesionario (Concesionario concesionarioPP){
        Arrendatario p1 = new Arrendatario("Carla");
        Arrendatario p2 = new Arrendatario("Ana");
        Arrendatario p3 = new Arrendatario("Yasmina");
        Arrendatario p4 = new Arrendatario("Pablo");
        p1.addVehiculo(new Vehiculo("t2", "Turismo", 7));
        p2.addVehiculo(new Vehiculo("t2", "Turismo", 9));
        p3.addVehiculo(new Vehiculo("t3", "Turismo", 7));
        p2.addVehiculo(new Vehiculo("t4", "Turismo", 5));
        p4.addVehiculo(new Vehiculo("a1", "Autobús", 9));
        p4.addVehiculo(new Vehiculo("a2", "Autobus", 12));
        p1.addVehiculo(new Vehiculo("m1", "Motocicleta", 2));
        p2.addVehiculo(new Vehiculo ("m2", "Motocicleta", 2));
        p3.addVehiculo(new Vehiculo("m3", "Motocicleta", 1.5));
        p3.addVehiculo(new Vehiculo("c1", "Camión", 1));
        p2.addVehiculo(new Vehiculo("c2", "Camión", 1));
        p1.addVehiculo(new Vehiculo("c3", "Camión", 0.5)); 
        
        concesionarioPP.addArrendatario(p4);
        concesionarioPP.addArrendatario(p3);
        concesionarioPP.addArrendatario(p2);
        concesionarioPP.addArrendatario(p1);
        
    }
}
