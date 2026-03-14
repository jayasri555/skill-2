
package com.example.hibernate;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        Product p1 = new Product("Laptop","Dell Laptop",65000,5);
        Product p2 = new Product("Mouse","Wireless Mouse",500,20);

        dao.saveProduct(p1);
        dao.saveProduct(p2);

        Product product = dao.getProduct(1);
        if(product!=null){
            System.out.println("Product: "+product.getName());
        }

        dao.updateProduct(1,60000,10);
        dao.deleteProduct(2);

        System.out.println("CRUD Operations Completed");
    }
}
