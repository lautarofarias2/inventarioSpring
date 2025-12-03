package com.example.demo.service;

import com.example.demo.models.Producto;
import com.example.demo.repository.IProductoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {
    private final IProductoRepository repositorio;

    public ProductoService(IProductoRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<Producto> listar() {
        return repositorio.findAll();
    }

    public Optional<Producto> buscarPorId(Integer id) {
        return repositorio.findById(id);
    }

    @Transactional
    public Producto crear(Producto producto) {
        return repositorio.save(producto);
    }

    @Transactional
    public Producto actualizar(Integer id, Producto producto) {
        return repositorio.findById(id).map(existing -> {
            existing.setNombre(producto.getNombre());
            existing.setDescripcion(producto.getDescripcion());
            existing.setStock(producto.getStock());
            existing.setPrecio(producto.getPrecio());
            return repositorio.save(existing);
        }).orElseThrow(() -> new RuntimeException("No existe el producto con el id: " + id));
    }

    @Transactional
    public void eliminar(Integer id) {
        repositorio.deleteById(id);
    }
}
