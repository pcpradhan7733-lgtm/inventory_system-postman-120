package studentapp.service;

import studentapp.model.Product;
import studentapp.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

   private final ProductRepository repo;

   public ProductService(ProductRepository repo) {
       this.repo = repo;
   }

   public Product saveProduct(Product p) {
       return repo.save(p);
   }

   public List<Product> getAllProducts() {
       return repo.findAll();
   }

   public Product getProductById(int id) {
       return repo.findById(id).orElse(null);
   }

   public void deleteProduct(int id) {
       repo.deleteById(id);
   }
}

