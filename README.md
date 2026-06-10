<strong>** DO NOT DISTRIBUTE OR PUBLICLY POST SOLUTIONS TO THESE LABS. MAKE ALL FORKS OF THIS REPOSITORY WITH SOLUTION CODE PRIVATE. PLEASE REFER TO THE STUDENT CODE OF CONDUCT AND ETHICAL EXPECTATIONS FOR COLLEGE OF INFORMATION TECHNOLOGY STUDENTS FOR SPECIFICS. ** </strong>

# WESTERN GOVERNORS UNIVERSITY
## D287 – JAVA FRAMEWORKS
### Nicholas Paldino - 013106773

# Tasks
## Task C
### Change the shop name on the main screen of the HTML template
- src/main/resources/templates/mainscreen.html
  - Line 14
    - Title tag - updated from My Bicycle Shop to new title for new shop 
    - ```<title>Quantum Core Systems — Hardware & Design</title>```
  - Line 19
    - h1 tag - updated Shop to Quantum Core Systems
    - ```<h1>Quantum Core Systems — Hardware & Design</h1>```

## Task D
### Using Thymeleaf, add a button or link labeled "About" on the main screen
- "src/main/resources/templates/mainscreen.html"
  - Line 20 - Added buttton to about page
    - ```<a th:href="@{/about}" class="btn btn-primary btn-sm mb-3">About</a>```


- "src/main/resources/templates/about.html"
  - Create the whole about.html page


- "src/main/java/com/example/demo/controllers/MainScreenControllerr.java"
  - Line 55-58 create getmapping to redirect to about page
  - ```@GetMapping("/about")
    public String aboutPage() {
        return "about";
    }

## Task E
### Write Java code to generate sample inventory for the web application

- "src/main/java/com/example/demo/bootstrap/BootStrapData.java"
  - Lines 58-120
    - ```OutsourcedPart o = new OutsourcedPart();
            o.setCompanyName("Intel");
            o.setName("Core Ultra 200S Plus");
            o.setInv(50);
            o.setPrice(300.0);
            o.setId(100L);
            outsourcedPartRepository.save(o);
      ```
    - Repeated above for 5 different parts
    - ```Product desktop = new Product("desktop", 500.0, 10);
          Product laptop = new Product("laptop", 350.0, 18);
          Product gamingDesktop = new Product("gaming desktop", 650.0, 8);
          Product gamingLaptop = new Product("gaming laptop", 550.0, 10);
          Product tablet = new Product("tablet", 200.0, 25);

          productRepository.save(desktop);
          productRepository.save(laptop);
          productRepository.save(gamingDesktop);
          productRepository.save(gamingLaptop);
          productRepository.save(tablet);
      
## Task F
### Add a "Buy Now" button to your product list

- "src/main/resources/templates/mainscreen.html"
  - Line 89
    - ```<a th:href="@{/buyNow(productID=${tempProduct.id})}" class="btn btn-primary btn-sm mb-3">Buy Now</a>```
    - Added buy now button that links to buyNow function in addProductController
- "src/main/java/com/example/demo/controllers/AddProductController.java"
  - Line 179-194
  - ```
    @GetMapping("/buyNow")
    public String buyNow(@RequestParam("productID") int theID, Model theModel){
        ProductService productService = context.getBean(ProductServiceImpl.class);

        Product product = productService.findById(theID);

        int inventory = product.getInv();

        if (inventory == 0) {
            return "failure";
        } else {
            product.setInv(inventory - 1);
            productService.save(product);
            return "success";
        }
    }
    ```
- "src/main/resources/templates/success.html"
- "src/main/resources/templates/failure.html"
  - created these two html files to redirect after successful/unsucessful operation of Buy Now button.

## Task G
### Modify the code to track maximum and minimum part inventory 


- "src/main/resources/templates/mainscreen.html"
  - Lines 41 & 42 added 2 new columns to table
  - Lines 51 & 52 added minInv and maxInv info to columns


- "src/main/java/com/example/demo/domain/Part.java"
  - Lines 31 - 34
    - added minInv and maxInv variables to Part class
  - Lines 90 - 104
    - added getters and setters for minInv and maxInv to Part Class
 

- "src/main/java/com/example/demo/bootstrap/BootStrapData.java"
  - Lines (67 & 68), (78, 79), (89, 90), (100, 101), (111, 112)
    - added setMinInv and setMaxInv data to created outsourcedPart objects.


- "src/main/resources/templates/InhousePartForm.html" & "src/main/resources/templates/OutsourcedPartForm.html"
  - between lines 18 - 31 in both files - Added labels to input fields to make it easier to understand
  - between lines 24 - 29 added an input field for min and max inventory.


- "src/main/resources/application.properties"
  - Line 6 - created new database file name with my username, the course number, and my studentId

## Task H
### Create a validator or validators that contain errors messages

- "src/main/java/com/example/demo/validators/InventoryPartsValidator.java"
- "src/main/java/com/example/demo/validators/ValidInventory.java"
  - Files created, all code in files added.

- "src/main/java/com/example/demo/domain/Part.java"
  - Line 23
    - "@ValidInventory" added to code to associate inventory validator with Part class

- "src/main/resources/templates/OutsourcedPartForm.html"
  - Line 33 - 39
- "src/main/resources/templates/InhousePartForm.html"
  - Line 31 - 37
  - For Both Files - following code was added
    
    ```
    <div th:if="${#fields.hasAnyErrors()}">
    <ul>
        <li th:each="err : ${#fields.allErrors()}" th:text="${err}">

        </li>
    </ul>
    </div>
```
```
## Task I
### Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.

- "src/test/java/com/example/demo/domain/PartTest.java"
  - added setMinInv()/getMinInv() and setMaxInv()/getMaxInv() tests following this general format:
  - ```java 
    @Test
    void setMinInv() {
      int minInv = 5;
      partIn.setMinInv(minInv);
      assertEquals(minInv,partIn.getMinInv());
      partOut.setMinInv(minInv);
      assertEquals(minInv,partOut.getMinInv());
    }
```