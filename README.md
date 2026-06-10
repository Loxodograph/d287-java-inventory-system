<strong>** DO NOT DISTRIBUTE OR PUBLICLY POST SOLUTIONS TO THESE LABS. MAKE ALL FORKS OF THIS REPOSITORY WITH SOLUTION CODE PRIVATE. PLEASE REFER TO THE STUDENT CODE OF CONDUCT AND ETHICAL EXPECTATIONS FOR COLLEGE OF INFORMATION TECHNOLOGY STUDENTS FOR SPECIFICS. ** </strong>

# WESTERN GOVERNORS UNIVERSITY
## D287 – JAVA FRAMEWORKS
Welcome to Java Frameworks! This is an opportunity for students to implement user interfaces and learn to leverage existing frameworks, assets, and content for object-oriented programming.
FOR SPECIFIC TASK INSTRUCTIONS AND REQUIREMENTS FOR THIS ASSESSMENT, PLEASE REFER TO THE COURSE PAGE.
## BASIC INSTRUCTIONS
For this project, you will use the Integrated Development Environment (IDE) link in the web links section of this assessment to install the IDE, IntelliJ IDEA (Ultimate Edition). All relevant links are on the course page. Please refer to the course of study for specific links. You will sign up for a free student license using your WGU.edu email address. Please see the “IntelliJ Ultimate Edition Instructions” attachment for instructions on how do this. Next you will download the “Inventory Management Application Template Code” provided in the web links section and open it in IntelliJ IDEA (Ultimate Edition). You will upload this project to a private external GitLab repository and backup regularly. As a part of this, you have been provided with a base code (starting point).

## SUPPLEMENTAL RESOURCES
1.	How to clone a project to IntelliJ using Git?

> Ensure that you have Git installed on your system and that IntelliJ is installed using [Toolbox](https://www.jetbrains.com/toolbox-app/). Make sure that you are using version 2022.3.2. Once this has been confirmed, click the clone button and use the 'IntelliJ IDEA (HTTPS)' button. This will open IntelliJ with a prompt to clone the proejct. Save it in a safe location for the directory and press clone. IntelliJ will prompt you for your credentials. Enter in your WGU Credentials and the project will be cloned onto your local machine.

2. How to create a branch and start Development?

- GitLab method
> Press the '+' button located near your branch name. In the dropdown list, press the 'New branch' button. This will allow you to create a name for your branch. Once the branch has been named, you can select 'Create Branch' to push the branch to your repository.

- IntelliJ method
> In IntelliJ, Go to the 'Git' button on the top toolbar. Select the new branch option and create a name for the branch. Make sure checkout branch is selected and press create. You can now add a commit message and push the new branch to the local repo.

## SUPPORT
If you need additional support, please navigate to the course page and reach out to your course instructor.
## FUTURE USE
Take this opportunity to create or add to a simple resume portfolio to highlight and showcase your work for future use in career search, experience, and education!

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