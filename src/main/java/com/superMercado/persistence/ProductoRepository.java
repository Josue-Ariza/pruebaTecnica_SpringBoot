package com.superMercado.persistence;

import com.superMercado.domain.Product;
import com.superMercado.domain.repository.ProductRepository;
import com.superMercado.persistence.crud.ProductoCrudRespository;
import com.superMercado.persistence.entity.Producto;
import com.superMercado.persistence.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProductoRepository  implements ProductRepository {
    @Autowired
    private ProductoCrudRespository productoCrudRespository;
    @Autowired
    private ProductMapper mapper;

@Override
    public List<Product> getAll(){
        List<Producto> productos = (List<Producto>) productoCrudRespository.findAll();
        return mapper.toProducts(productos);
    }


    @Override
    public Optional<List<Product>> getByCategory(int categoryId) {
        List<Producto> productos= productoCrudRespository.findByIdCategoriaOrderByNombreAsc(categoryId);

    return Optional.of(mapper.toProducts(productos));

    }

    @Override
    public Optional<List<Product>> getScarseProducts(int quantity) {
    Optional <List<Producto>> productos=productoCrudRespository.findByCantidadStockLessThanAndEstado(quantity, true);

        return productos.map(prods -> mapper.toProducts(prods));
    }

    @Override
    public Optional<Product> getProduct(int productId) {

    return productoCrudRespository.findById(productId).map(producto -> mapper.toProduct((producto)));
    }

    @Override
    public void delete(int productId){
        productoCrudRespository.deleteById(productId);
    }


}
