package com.administradorsucursales.service;

import com.administradorsucursales.model.Franquicia;
import com.administradorsucursales.model.Producto;
import com.administradorsucursales.model.Sucursal;
import com.administradorsucursales.repository.FranquiciaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class FranquiciaService {

    private final FranquiciaRepository repository;

    // 2. Agregar franquicia
    public Mono<Franquicia> agregarFranquicia(String nombre){
        return repository.save(new Franquicia(null, nombre, new ArrayList<>()));
    }

    // 3. Agreagar sucursal
    public Mono<Franquicia> agregarSucursal(String franquicioId, String nombreSucursal){
        return repository.findById(franquicioId)
                .switchIfEmpty(Mono.error(new RuntimeException("Franquicia no encontrada")))
                .flatMap(franquicia -> {
                    franquicia.getSucursales().add(new Sucursal(nombreSucursal, new ArrayList<>()));
                    return repository.save(franquicia);
                });
    }

    // 4. Agregar producto
    public Mono<Franquicia> agregarProducto(String franquiciaId, String nombreSucursal, Producto producto){
        return repository.findById(franquiciaId)
                .switchIfEmpty(Mono.error(new RuntimeException("Franquicia no encontrada")))
                .flatMap(franquicia -> {
                    franquicia.getSucursales().stream()
                            .filter(s -> s.getNombre().equals(nombreSucursal))
                            .findFirst()
                            .orElseThrow(() -> new RuntimeException("Sucursal no encontrada"))
                            .getProductos().add(producto);
                    return repository.save(franquicia);
                });
    }

    // 5. Eliminar producto
    public Mono<Franquicia> eliminarProducto(String franquciaId, String nombreSucursal, String nombreProducto){
        return repository.findById(franquciaId)
                .switchIfEmpty(Mono.error(new RuntimeException("Franquicia no encontrada")))
                .flatMap(franquicia -> {
                    franquicia.getSucursales().stream()
                            .filter(s -> s.getNombre().equals(nombreSucursal))
                            .findFirst()
                            .orElseThrow(()-> new RuntimeException("Sucursal no encontrada"))
                            .getProductos().removeIf(p -> p.getNombre().equals(nombreProducto));
                    return repository.save(franquicia);
                });
    }

    // 6. Modificar stock
    public Mono<Franquicia> modificarStock (String franquiciaId, String nombreSucursal, String nombreProducto, int nuevoStock){
        return repository.findById(franquiciaId)
                .switchIfEmpty(Mono.error(new RuntimeException("Franquicia no encontrada")))
                .flatMap(franquicia -> {
                    franquicia.getSucursales().stream()
                            .filter(s -> s.getNombre().equals(nombreSucursal))
                            .findFirst()
                            .orElseThrow(()-> new RuntimeException("Sucursal no encontrada"))
                            .getProductos().stream()
                            .filter(p -> p.getNombre().equals(nombreProducto))
                            .findFirst()
                            .orElseThrow(()-> new RuntimeException("Producto no encontrado"))
                            .setStock(nuevoStock);
                    return repository.save(franquicia);
                });
    }

    // 7. Producto con mas stock por sucursal
    public Flux<Map.Entry<String, Producto>> productoConMasStockPorSucursal(String franquiciaId){
        return repository.findById(franquiciaId)
                .switchIfEmpty(Mono.error(new RuntimeException("Franquicia no encontrada")))
                .flatMapMany(franquicia -> Flux.fromIterable(franquicia.getSucursales()))
                .flatMap(sucursal -> sucursal.getProductos().stream()
                        .max(Comparator.comparingInt(Producto::getStock))
                        .map(producto -> Flux.just(Map.entry(sucursal.getNombre(), producto)))
                        .orElse(Flux.empty()));
    }

    // Exra 1. Actualizar nombre franquicia
    public Mono<Franquicia> actualizarNombreFranquicia(String franquiciaId, String nuevoNombre) {
        return repository.findById(franquiciaId)
                .switchIfEmpty(Mono.error(new RuntimeException("Franquicia no encontrada")))
                .flatMap(franquicia -> {
                    franquicia.setNombre(nuevoNombre);
                    return repository.save(franquicia);
                });
    }

    // Extra 2. Actualizar nombre sucursal
    public Mono<Franquicia> actualizarNombreSucursal(String franquiciaId, String nombreSucursal, String nuevoNombre) {
        return repository.findById(franquiciaId)
                .switchIfEmpty(Mono.error(new RuntimeException("Franquicia no encontrada")))
                .flatMap(franquicia -> {
                    franquicia.getSucursales().stream()
                            .filter(s -> s.getNombre().equals(nombreSucursal))
                            .findFirst()
                            .orElseThrow(() -> new RuntimeException("Sucursal no encontrada"))
                            .setNombre(nuevoNombre);
                    return repository.save(franquicia);
                });
    }

    // Extra 3. Actualizar nombre producto
    public Mono<Franquicia> actualizarNombreProducto(String franquiciaId, String nombreSucursal, String nombreProducto, String nuevoNombre) {
        return repository.findById(franquiciaId)
                .switchIfEmpty(Mono.error(new RuntimeException("Franquicia no encontrada")))
                .flatMap(franquicia -> {
                    franquicia.getSucursales().stream()
                            .filter(s -> s.getNombre().equals(nombreSucursal))
                            .findFirst()
                            .orElseThrow(() -> new RuntimeException("Sucursal no encontrada"))
                            .getProductos().stream()
                            .filter(p -> p.getNombre().equals(nombreProducto))
                            .findFirst()
                            .orElseThrow(() -> new RuntimeException("Producto no encontrado"))
                            .setNombre(nuevoNombre);
                    return repository.save(franquicia);
                });
    }
}
