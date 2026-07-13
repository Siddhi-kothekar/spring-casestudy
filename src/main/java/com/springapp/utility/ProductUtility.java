package com.springapp.utility;

import com.springapp.dto.ProductDto;
import com.springapp.model.Category;
import com.springapp.model.Product;
import com.springapp.model.Vendor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class ProductUtility implements RowMapper<ProductDto> {
    @Override
    public ProductDto mapRow(ResultSet rs, int rowNum) throws SQLException {

        return new ProductDto(
                rs.getInt("product_id"),
                rs.getString("category_name"),
                rs.getString("vendor_name")
        );

    }
}
