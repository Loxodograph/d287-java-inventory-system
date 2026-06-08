package com.example.demo.bootstrap;

import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

       /*
        OutsourcedPart o= new OutsourcedPart();
        o.setCompanyName("Western Governors University");
        o.setName("out test");
        o.setInv(5);
        o.setPrice(20.0);
        o.setId(100L);
        outsourcedPartRepository.save(o);
        OutsourcedPart thePart=null;
        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            if(part.getName().equals("out test"))thePart=part;
        }

        System.out.println(thePart.getCompanyName());
        */
//        outsourcedPartRepository.deleteAll();
        if (outsourcedPartRepository.count() == 0) {
            // part 1
            OutsourcedPart o = new OutsourcedPart();
            o.setCompanyName("Intel");
            o.setName("Core Ultra 200S Plus");
            o.setInv(50);
            o.setPrice(300.0);
            o.setId(100L);
            outsourcedPartRepository.save(o);

            // part 2
            o.setCompanyName("Logitech");
            o.setName("MX Keys S");
            o.setInv(25);
            o.setPrice(119.99);
            o.setId(101L);
            outsourcedPartRepository.save(o);

            // part 3
            o.setCompanyName("Fractal Design");
            o.setName("Mid-Tower Case");
            o.setInv(9);
            o.setPrice(165.0);
            o.setId(102L);
            outsourcedPartRepository.save(o);

            // part 4
            o.setCompanyName("Corsair");
            o.setName("RM850x 850W Power Supply");
            o.setInv(5);
            o.setPrice(130.0);
            o.setId(103L);
            outsourcedPartRepository.save(o);

            // part 5
            o.setCompanyName("Samsung");
            o.setName("S30GD Monitor");
            o.setInv(12);
            o.setPrice(90.0);
            o.setId(104L);
            outsourcedPartRepository.save(o);
        }
        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            System.out.println(part.getName()+" "+part.getCompanyName());
        }

//        productRepository.deleteAll();
        if (productRepository.count() == 0) {
            Product desktop = new Product("desktop", 500.0, 10);
            Product laptop = new Product("laptop", 350.0, 18);
            Product gamingDesktop = new Product("gaming desktop", 650.0, 8);
            Product gamingLaptop = new Product("gaming laptop", 550.0, 10);
            Product tablet = new Product("tablet", 200.0, 25);

            productRepository.save(desktop);
            productRepository.save(laptop);
            productRepository.save(gamingDesktop);
            productRepository.save(gamingLaptop);
            productRepository.save(tablet);

        }
        /*
        Product bicycle= new Product("bicycle",100.0,15);
        Product unicycle= new Product("unicycle",100.0,15);
        productRepository.save(bicycle);
        productRepository.save(unicycle);
        */

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}
