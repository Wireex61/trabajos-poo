package pe.edu.upeu.repository;

import pe.edu.upeu.enums.EstadoCaso;
import pe.edu.upeu.model.Vehiculo;

import java.util.ArrayList;
import java.util.List;

public class VehiculoRepository {

    // Patrón Singleton (Idéntico a tu ClienteRepository)
    public static VehiculoRepository instance = new VehiculoRepository();

    public static VehiculoRepository getInstance() {
        if(instance == null){
            instance = new VehiculoRepository();
        }
        return instance;
    }

    // Nuestra "Base de datos" en memoria
    List<Vehiculo> vehiculos = new ArrayList<>();

    // Create
    public void save(Vehiculo vehiculo){
        vehiculos.add(vehiculo);
    }

    // Report
    public List<Vehiculo> finAll(){
        return vehiculos;
    }

    // Update
    public void update(Vehiculo v, int index){
        vehiculos.set(index, v);
    }

    // Delete
    public void delete(int index){
        vehiculos.remove(index);
    }

    // Cargar datos de prueba para no empezar con la tabla vacía
    public void cargarDatos(){
        vehiculos.add(new Vehiculo("ABC-123", "Toyota", "Yaris", "DEN-001", EstadoCaso.EN_INVESTIGACION));
        vehiculos.add(new Vehiculo("XYZ-789", "Nissan", "Frontier", "DEN-002", EstadoCaso.RECUPERADO));
        vehiculos.add(new Vehiculo("WQH-456", "Hyundai", "Elantra", "DEN-003", EstadoCaso.CERRADO));
    }
}