package com.example.demo.mapper.producto;

import com.example.demo.dto.producto.ProductoDTO;
import com.example.demo.entity.producto.Producto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductoMapper {
    ProductoDTO toDTO(Producto producto);
}
