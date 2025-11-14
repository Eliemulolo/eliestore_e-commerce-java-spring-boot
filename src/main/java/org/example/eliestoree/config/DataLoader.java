package org.example.eliestoree.config;

import org.springframework.boot.CommandLineRunner;


import org.example.eliestoree.model.Category;
import org.example.eliestoree.model.Product;
import org.example.eliestoree.model.Customer;
import org.example.eliestoree.repository.CategoryRepository;
import org.example.eliestoree.repository.ProductRepository;
import org.example.eliestoree.repository.CustomerRepository;

import org.springframework.stereotype.Component;
import org.springframework.boot.CommandLineRunner;

@Component
public class DataLoader implements CommandLineRunner {

    private final CategoryRepository catRepo;
    private final ProductRepository prodRepo;
    private final CustomerRepository customerRepo;

    public DataLoader(CategoryRepository catRepo,
                      ProductRepository prodRepo,
                      CustomerRepository customerRepo) {
        this.catRepo = catRepo;
        this.prodRepo = prodRepo;
        this.customerRepo = customerRepo;
    }

    @Override
    public void run(String... args) throws Exception {

        if (catRepo.count() == 0) {

            // Create a category
            Category c1 = new Category();
            c1.setName("Electronics");
            catRepo.save(c1);

            // Create a product
            Product p1 = new Product();
            p1.setName("T-Shirt");
            p1.setPrice(19.99);
            p1.setStock(50);
            p1.setCategory(c1);
            prodRepo.save(p1);

            // Create a demo customer
            Customer demo = new Customer();
            demo.setFirstName("Demo");
            demo.setLastName("User");
            demo.setEmail("demo@example.com");
            demo.setPassword("password");
            customerRepo.save(demo);
        }
    }
}
