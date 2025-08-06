package com.example.Adpcoursework;

import org.springframework.web.bind.annotation.*;

import java.util.*;


@RestController
public class HelloController {

    private ProductRepository productRepository;

    public HelloController (ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

//    @GetMapping("/products")
//    public Product[] products() {
//        return new Product[] {
//           new Product(1001L,"Stainless Steel Water Bottle", 0.75, true, 12.5, false),
//                new Product(3025L,"Bluetooth Noise-Cancelling Headphones", 0.32, false, 45.5, true)
//        };
//    }



    @GetMapping("/products/{id}/{description}/{weight}/{instock}/{heCode}/{ihValue}")
    public Product products(@PathVariable("id") long id,
                            @PathVariable("description") String description,
                            @PathVariable("weight") Double weight,
                            @PathVariable("instock") Boolean instock,
                            @PathVariable("heCode") Double heCode,
                            @PathVariable("ihValue") Boolean ihValue) {
        return new Product( id, description, weight, instock, heCode, ihValue);
    }

//    @PostMapping("/products")
//    public Product postproducts(@RequestBody Product body){
//        return body;
//    }

//    private final TreeMap<Long,Product> map = new TreeMap<>();
//    @GetMapping("/products")
//    public Collection<Product> getAll() {
//        return map.values();
//    }

      @GetMapping("/products")
      public Collection<Product> getAll() {
          return this.productRepository.findAll();
      }
//    @GetMapping("/products/{id}")
//    public Product getById(@PathVariable("id") Long id) {
//        return map.get(id);
//    }

    @GetMapping("/products/{id}")
    public Product getbyId(@PathVariable("id") Long id) {
//          return this.productRepository.findById(id).orElse(new Product());
        return this.productRepository.findById(id).orElseThrow(ResourceNotFoundException::new);
    }

//    @PostMapping("/products")
//    public Product postproducts(@RequestBody Product body) {
//        long nextId = 1;
//        if(!this.map.isEmpty()) {
//            nextId = ((SortedSet<Long>) this.map.keySet()).last() + 1;
//        }
//        Product newItem = new Product(nextId, body.getDescription(), body.getWeight(), body.getInstock(), body.getHeCode(), body.getIhValue());
//        this.map.put(nextId,newItem);
//        return newItem;
//    }

//      @PostMapping("/products")
//      public Product postproducts(@RequestBody Product body) {
//        body.setId(0);
//        return this.productRepository.save(body);
//      }

      @PostMapping("/products")
      public List<Product> postABunch (@RequestBody List<Product> list) {
        List<Product> returnList = new ArrayList<>(list.size());
        for(Product product: list) {
            product.setId(0);
            returnList.add(this.productRepository.save(product));
        }
        return returnList;
      }

//      @PostMapping("/products")
//      public List<Product> postABunch(@RequestBody List<Product> list) {
//        List<Product> returnList = new ArrayList<>(list.size());
//        for(Product product: list) {
//            product.setId(0);
//            returnList.add(this.productRepository.save(product));
//        }
//        return returnList;
//      }

//    @PutMapping("/products")
//    public Product putproducts(@RequestBody Product body) {
//        this.map.put(body.getId(), body);
//        return body;
//    }

    @PutMapping("/products")
    public Product putproducts(@RequestBody Product body) {
          return this.productRepository.save(body);
    }

//    @DeleteMapping("/products/{id}")
//    public String[] deleteproducts(@PathVariable long id){
//        if(this.map.remove(id) != null) {
//            return new String[] {"item removed"};
//        } else {
//            return new String[] {"item not found"};
//        }
//    }

    @DeleteMapping("/products/{id}")
    public String[] deleteproducts(@PathVariable long id){
          if (this.productRepository.existsById(id)){
              this.productRepository.deleteById(id);
              return new String[] {"item removed"};
          } else {
              return new String[] {"item not found"};
          }
    }





}
