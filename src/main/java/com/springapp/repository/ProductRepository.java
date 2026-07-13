package com.springapp.repository;

import com.springapp.dto.ProductDto;
import com.springapp.dto.VendorDto;
import com.springapp.model.Product;
import com.springapp.utility.ProductUtility;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class ProductRepository {
    private final JdbcTemplate jdbcTemplate;
    private final ProductUtility productUtility;

    public ProductRepository(JdbcTemplate jdbcTemplate, ProductUtility productUtility) {
        this.jdbcTemplate = jdbcTemplate;
        this.productUtility = productUtility;
    }

    public void save(Product product) {
        String sql = """
                insert into product (name,price,stock_quantity,category_id,vendor_id) values(?,?,?,?,?);
                """;
        jdbcTemplate.update(sql,
                product.getName(),
                product.getPrice(),
                product.getStockQuantity(),
                product.getCategory().getId(),
                product.getVendor().getId());
    }

    public ProductDto getById(int id) {
        String sql = """
                SELECT
                                                   p.id AS product_id,
                                                   c.name AS category_name,
                                                   v.name AS vendor_name
                                               FROM product p
                                               JOIN category c ON p.category_id = c.id
                                               JOIN vendor v ON p.vendor_id = v.id
                                               WHERE p.id = ?
                """;
        return jdbcTemplate.queryForObject(sql,productUtility,id);
    }


    public void updateStock(int id, int quantity) {
        String sql = """
                update product 
                set stock_quantity = ?
                where id = ?
                """;
        jdbcTemplate.update(sql, quantity, id);


    }

    public Map<String, Integer> countProductsByVendor() {

        String sql = """
            SELECT v.name,
                   COUNT(p.id) AS count_products
            FROM vendor v
            JOIN product p
            ON v.id = p.vendor_id
            GROUP BY v.name
            """;

        return jdbcTemplate.query(sql, rs -> {

            Map<String, Integer> result = new HashMap<>();

            while (rs.next()) {
                result.put(
                        rs.getString("name"),
                        rs.getInt("count_products")
                );
            }

            return result;
        });
    }
}
