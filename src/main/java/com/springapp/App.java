package com.springapp;

import com.springapp.dto.ProductDto;
import com.springapp.model.Category;
import com.springapp.model.Product;
import com.springapp.model.Vendor;
import com.springapp.service.ProductService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Map;

public class App {
    static void main() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        ProductService productService = context.getBean(ProductService.class);
        System.out.println("----------Insert op-----------");
        Category category = new Category();
        category.setId(1);
        Vendor vendor = new Vendor();
        vendor.setId(2);
        Product product = new Product("Mobile",200000,10,category,vendor);
        productService.save(product);
        System.out.println(product);

        System.out.println("------------Get product by Id------------");
        ProductDto dto = productService.getById(1);
        System.out.println(dto);

        System.out.println("------update stock-------");
        productService.updateStock(3,3);
        System.out.println("Product updated");

        System.out.println("-----------Count Products by Vendor--------");
        Map<String,Integer> map = productService.countProductsByVendor();
        map.forEach((vendor_vane, count) ->
                System.out.printf("Vendor: %-15s Products: %d%n", vendor, count)
        );
    }
}
