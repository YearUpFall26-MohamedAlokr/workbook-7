package com.pluralsight;

import com.pluralsight.models.product;
import java.util.List;

public class UserInterface {
    public void start() {
        productDOA productDAO = new productDOA();
            try{

                List<product> myProductd = productDAO.getProducts();
                myProductd.forEach(System.out::println);
            }
            catch (Exception e){
                System.out.println("There was an error: " + e.getMessage());
            }

            //this would be after the catch!


    }
}
