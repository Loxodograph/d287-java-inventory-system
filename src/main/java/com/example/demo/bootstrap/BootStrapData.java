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
            OutsourcedPart part1 = new OutsourcedPart();
            part1.setCompanyName("Intel");
            part1.setName("Core Ultra 200S Plus");
            part1.setInv(50);
            part1.setPrice(300.0);
            part1.setId(100L);
            part1.setMinInv(1);
            part1.setMaxInv(50);
            outsourcedPartRepository.save(part1);

            // part 2
            OutsourcedPart part2 = new OutsourcedPart();
            part2.setCompanyName("Logitech");
            part2.setName("MX Keys S");
            part2.setInv(25);
            part2.setPrice(119.99);
            part2.setId(101L);
            part2.setMinInv(1);
            part2.setMaxInv(50);
            outsourcedPartRepository.save(part2);

            // part 3
            OutsourcedPart part3 = new OutsourcedPart();
            part3.setCompanyName("Fractal Design");
            part3.setName("Mid-Tower Case");
            part3.setInv(9);
            part3.setPrice(165.0);
            part3.setId(102L);
            part3.setMinInv(1);
            part3.setMaxInv(50);
            outsourcedPartRepository.save(part3);

            // part 4
            OutsourcedPart part4 = new OutsourcedPart();
            part4.setCompanyName("Corsair");
            part4.setName("RM850x 850W Power Supply");
            part4.setInv(5);
            part4.setPrice(130.0);
            part4.setId(103L);
            part4.setMinInv(1);
            part4.setMaxInv(50);
            outsourcedPartRepository.save(part4);

            // part 5
            OutsourcedPart part5 = new OutsourcedPart();
            part5.setCompanyName("Samsung");
            part5.setName("S30GD Monitor");
            part5.setInv(12);
            part5.setPrice(90.0);
            part5.setId(104L);
            part5.setMinInv(1);
            part5.setMaxInv(50);
            outsourcedPartRepository.save(part5);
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
