package com.example.demo.service.producto;

import com.example.demo.exception.common.RecursoNoEncontradoException;
import com.example.demo.mapper.producto.ProductoMapper;
import com.example.demo.dto.producto.ProductoDTO;
import com.example.demo.dto.producto.ProductoRequest;
import com.example.demo.entity.producto.Producto;
import com.example.demo.repository.producto.ProductoRepository;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@Transactional
public class ProductoService {
    private final ProductoRepository repository;
    private final ProductoMapper mapper;
    private final Validator validator;

    public ProductoService(ProductoRepository repository, ProductoMapper mapper, Validator validator) {
        this.repository = repository;
        this.mapper = mapper;
        this.validator = validator;
    }

    /** Lista todos los productos registrados. */
    @Transactional(readOnly = true)
    public List<ProductoDTO> listar() {
        return repository.findAll().stream().map(mapper::toDTO).toList();
    }

    /** Busca un producto o informa que no existe. */
    @Transactional(readOnly = true)
    public ProductoDTO buscar(Long id) {
        return mapper.toDTO(obtener(id));
    }

    /** Valida y guarda un producto nuevo. */
    public ProductoDTO crear(ProductoRequest request) {
        Producto producto = new Producto();
        aplicar(producto, request);
        return mapper.toDTO(repository.save(producto));
    }

    /** Valida y guarda los cambios de un producto existente. */
    public ProductoDTO actualizar(Long id, ProductoRequest request) {
        Producto producto = obtener(id);
        aplicar(producto, request);
        return mapper.toDTO(repository.save(producto));
    }

    /** Elimina un producto existente. */
    public void eliminar(Long id) {
        repository.delete(obtener(id));
    }

    private Producto obtener(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el producto con id " + id));
    }

    private void aplicar(Producto producto, ProductoRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Debes enviar los datos del producto");
        }
        producto.setNombre(request.getNombre() == null ? null : request.getNombre().trim());
        producto.setDescripcion(request.getDescripcion() == null ? null : request.getDescripcion().trim());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        producto.setTipoProducto(request.getTipoProducto() == null ? null : request.getTipoProducto().trim());

        Set<ConstraintViolation<Producto>> violations = validator.validate(producto);
        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
    }
}
