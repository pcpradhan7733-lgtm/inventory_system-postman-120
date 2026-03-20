package studentapp.controller;

import studentapp.model.Product;
import studentapp.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

   private final ProductService service;

   public ProductController(ProductService service) {
       this.service = service;
   }

   @PostMapping
   public Product addProduct(@RequestBody Product p) {
       p.setId(null);
       return service.saveProduct(p);
   }

   @GetMapping
   public List<Product> getAll() {
       return service.getAllProducts();
   }

   @GetMapping("/{id}")
   public Product getById(@PathVariable int id) {
       return service.getProductById(id);
   }

   @DeleteMapping
   public String deleteByBody(@RequestBody Product product) {
       if (product.getId() == null) {
           throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Product id is required");
       }
       service.deleteProduct(product.getId());
       return "Deleted successfully";
   }

   @DeleteMapping({"/{id}", "/{id}/delete"})
   public String delete(@PathVariable int id) {
       service.deleteProduct(id);
       return "Deleted successfully";
   }
   
   @PostMapping("/{id}/delete")
   public String deleteViaPost(@PathVariable int id) {
       service.deleteProduct(id);
       return "Deleted successfully";
   }
}
