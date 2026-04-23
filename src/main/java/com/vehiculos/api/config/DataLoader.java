package com.vehiculos.api.config;

import com.vehiculos.api.model.Cliente;
import com.vehiculos.api.model.Servicio;
import com.vehiculos.api.model.Vehiculo;
import com.vehiculos.api.repository.ClienteRepository;
import com.vehiculos.api.repository.ServicioRepository;
import com.vehiculos.api.repository.VehiculoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(ClienteRepository clienteRepository,
                                   VehiculoRepository vehiculoRepository,
                                   ServicioRepository servicioRepository) {
        return args -> {
            // 1. Precargar Servicios
            Servicio s1 = new Servicio();
            s1.setNombre("Lavado Básico");
            s1.setDescripcion("Lavado exterior y aspirado simple");
            s1.setPrecio(20000.0);
            
            Servicio s2 = new Servicio();
            s2.setNombre("Lavado Premium SUV");
            s2.setDescripcion("Lavado profundo con cera para camionetas");
            s2.setPrecio(55000.0);
            s2.setTipoVehiculo("SUV");

            Servicio s3 = new Servicio();
            s3.setNombre("Polichado");
            s3.setDescripcion("Brillado de carrocería");
            s3.setPrecio(80000.0);

            servicioRepository.saveAll(List.of(s1, s2, s3));

            // 2. Precargar Cliente
            Cliente c1 = new Cliente();
            c1.setNombre("Juan Perez");
            c1.setTelefono("3105551234");
            c1.setEmail("juan@perez.com");
            clienteRepository.save(c1);

            // 3. Precargar Vehículo
            Vehiculo v1 = new Vehiculo();
            v1.setPlaca("XYZ-789");
            v1.setTipo("SUV");
            v1.setCliente(c1);
            vehiculoRepository.save(v1);

            System.out.println(">> Datos de prueba precargados correctamente.");
        };
    }
}
