package com.administradorsucursales.handler;

import com.administradorsucursales.dto.*;
import com.administradorsucursales.model.Producto;
import com.administradorsucursales.service.FranquiciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class FranquiciaHandler {
    private final FranquiciaService service;

    public Mono<ServerResponse> agregarFranquicia (ServerRequest request){
        return request.bodyToMono(NombreRequest.class)
                .flatMap(body -> service.agregarFranquicia(body.getNombre()))
                .flatMap(f -> ServerResponse.ok().bodyValue(f));
    }

    public Mono<ServerResponse> agregarSucursal (ServerRequest request){
        String franquiciaId = request.pathVariable("franquiciaId");
        return request.bodyToMono(NombreRequest.class)
                .flatMap(body -> service.agregarSucursal(franquiciaId, body.getNombre()))
                .flatMap(f -> ServerResponse.ok().bodyValue(f));
    }

    public Mono<ServerResponse> agregarProducto(ServerRequest request) {
        String franquiciaId = request.pathVariable("franquiciaId");
        String nombreSucursal = request.pathVariable("nombreSucursal");
        return request.bodyToMono(ProductoRequest.class)
                .flatMap(body -> service.agregarProducto(franquiciaId, nombreSucursal,
                        new Producto(body.getNombre(), body.getStock())))
                .flatMap(f -> ServerResponse.ok().bodyValue(f));
    }

    public Mono<ServerResponse> eliminarProducto(ServerRequest request) {
        String franquiciaId = request.pathVariable("franquiciaId");
        String nombreSucursal = request.pathVariable("nombreSucursal");
        String nombreProducto = request.pathVariable("nombreProducto");
        return service.eliminarProducto(franquiciaId, nombreSucursal, nombreProducto)
                .flatMap(f -> ServerResponse.ok().bodyValue(f));
    }

    public Mono<ServerResponse> modificarStock(ServerRequest request) {
        String franquiciaId = request.pathVariable("franquiciaId");
        String nombreSucursal = request.pathVariable("nombreSucursal");
        String nombreProducto = request.pathVariable("nombreProducto");
        return request.bodyToMono(StockRequest.class)
                .flatMap(body -> service.modificarStock(franquiciaId, nombreSucursal, nombreProducto, body.getStock()))
                .flatMap(f -> ServerResponse.ok().bodyValue(f));
    }

    public Mono<ServerResponse> productoMaxStockPorSucursal(ServerRequest request) {
        String franquiciaId = request.pathVariable("franquiciaId");
        return ServerResponse.ok().body(
                service.productoConMasStockPorSucursal(franquiciaId)
                        .map(e -> new ProductoMaxStockResponse(e.getKey(), e.getValue().getNombre(), e.getValue().getStock())),
                ProductoMaxStockResponse.class
        );
    }

    public Mono<ServerResponse> actualizarNombreFranquicia(ServerRequest request) {
        String franquiciaId = request.pathVariable("franquiciaId");
        return request.bodyToMono(NombreRequest.class)
                .flatMap(body -> service.actualizarNombreFranquicia(franquiciaId, body.getNombre()))
                .flatMap(f -> ServerResponse.ok().bodyValue(f));
    }

    public Mono<ServerResponse> actualizarNombreSucursal(ServerRequest request) {
        String franquiciaId = request.pathVariable("franquiciaId");
        return request.bodyToMono(NombreUpdateRequest.class)
                .flatMap(body -> service.actualizarNombreSucursal(franquiciaId, body.getNombreActual(), body.getNuevoNombre()))
                .flatMap(f -> ServerResponse.ok().bodyValue(f));
    }

    public Mono<ServerResponse> actualizarNombreProducto(ServerRequest request) {
        String franquiciaId = request.pathVariable("franquiciaId");
        String nombreSucursal = request.pathVariable("nombreSucursal");
        return request.bodyToMono(NombreUpdateRequest.class)
                .flatMap(body -> service.actualizarNombreProducto(franquiciaId, nombreSucursal, body.getNombreActual(), body.getNuevoNombre()))
                .flatMap(f -> ServerResponse.ok().bodyValue(f));
    }
}
