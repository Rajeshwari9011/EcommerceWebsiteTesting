package Service;

public class Product {

    public String displayProducts() {
        return "Available Products";
    }

    public String selectProduct(ProductDetails product) {

        if (product.getProductId() > 0 &&
            product.getProductName() != null &&
            !product.getProductName().isEmpty() &&
            product.getPrice() > 0) {

            return "Product selected successfully";
        } else {
            return "Invalid Product";
        }
    }
}
