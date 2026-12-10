package com.administradorsucursales.router;

import com.administradorsucursales.handler.FranquiciaHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class FranquiciaRouter {

    @Bean
    public RouterFunction<ServerResponse> routes (FranquiciaHandler handler){
        return RouterFunctions.route()
                // Franquicia
                .POST("/franquicias", handler::agregarFranquicia)
                .PATCH("/franquicias/{franquiciaId}/nomre", handler::actualizarNombreFranquicia)

                // Sucursales
                .POST("/franquicias/{franquiciaId}/sucursales", handler::agregarSucursal)
                .PATCH("/franquicias/{franquiciaId}/sucursales/nombre", handler::actualizarNombreSucursal)

                // Productos
                .POST("/franquicias/{franquiciaId}/sucursales/{nombreSucursal}/productos", handler::agregarProducto)
                .DELETE("/franquicias/{franquiciaId}/sucursales/{nombreSucursal}/productos/{nombreProducto}", handler::eliminarProducto)
                .PATCH("/franquicias/{franquiciaId}/sucursales/{nombreSucursal}/productos/{nombreProducto}/stock", handler::modificarStock)
                .PATCH("/franquicias/{franquiciaId}/sucursales/{nombreSucursal}/productos/nombre", handler::actualizarNombreProducto)

                // Consultas
                .GET("/franquicias/{franquiciaId}/productos/max-stock", handler::productoMaxStockPorSucursal)
                .build();
    }
}
