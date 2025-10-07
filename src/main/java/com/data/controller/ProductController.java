package com.data.controller;

import com.data.dto.request.ProductCreateRequest;
import com.data.dto.request.ProductUpdateRequest;
import com.data.entity.Product;
import com.data.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ProductController {
    @Autowired
    private ProductRepository productRepo;
    @GetMapping("/products")
    public ResponseEntity<?> getAll() {
        List<Product> products = productRepo.findAll();
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

//    xem thông tin sản phẩm
    @GetMapping("/products/{id}")
    public ResponseEntity<?> getByID(@PathVariable(value = "id") Integer id) {
        Optional<Product> opProduct =productRepo.findById(id);
        if (opProduct.isEmpty()) {
            return new ResponseEntity<>("Not found product, id : " + id, HttpStatus.BAD_REQUEST);
        }
        Product product = opProduct.get();
        return ResponseEntity.ok(product);
    }

//    Tạo thông tin sản phẩm mới
    @PostMapping("/products")
    public ResponseEntity<?> create (@RequestBody ProductCreateRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setBrand(request.getBrand());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());

        productRepo.save(product);
        return  new ResponseEntity<>("Create successfully: " + request.getName(), HttpStatus.OK);
    }

//    Sửa thông tin sản phẩm
    @PutMapping("/products/{id}")
    public ResponseEntity<?> update (@PathVariable(value = "id") Integer id,
                                     @RequestBody ProductUpdateRequest request) {
        Optional<Product> opProduct = productRepo.findById(id);
        if (opProduct.isEmpty()) {
            return new ResponseEntity<>("Not found product, id = " + id, HttpStatus.BAD_REQUEST);
        }
        Product product = opProduct.get();
        product.setName(request.getName());
        product.setBrand(request.getBrand());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        productRepo.save(product);
        return new ResponseEntity<>("Update successfully: " + request.getName(), HttpStatus.OK);
    }

//    Xoá thông tin sản phẩm
    @DeleteMapping("/products/{id}")
    public ResponseEntity<?> delete (@PathVariable(value = "id") Integer id) {
        Optional<Product> opProduct = productRepo.findById(id);
        if (opProduct.isEmpty()) {
            return new ResponseEntity<>("Not found product, id = " + id, HttpStatus.BAD_REQUEST);
        }
        Product product = opProduct.get();
        productRepo.delete(product);

        return new ResponseEntity<>("Delete successfully, id = " + id, HttpStatus.OK);
    }
}
