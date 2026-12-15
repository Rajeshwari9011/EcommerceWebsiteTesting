import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import Service.Product;
import Service.ProductDetails;

public class ProductTest {

    @BeforeMethod
    public void initialize() {
        System.out.println("\nProduct Test Started");
    }

    @Test
    public void verifyProducts() {
        Product p = new Product();

        p.displayProducts();
    }

    @Test
    public void verifyProductSelection() {
        ProductDetails product =
            new ProductDetails(101, "Laptop", 45000);

        Product p = new Product();

        p.selectProduct(product);
    }

    @AfterClass
    public void close() {
        System.out.println("Product Testing Completed");
    }
}
