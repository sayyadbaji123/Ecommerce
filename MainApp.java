package app;

import com.assignment.productmgmt.model.Product;
import Service.ProductService;

import java.util.*;

public class MainApp {
    public static void main(String[] args) {
        ProductService service = new ProductService();

       
        service.addProducts();


        service.printProducts("Original Product List", service.removeDuplicates());

  
        List<Product> uniqueProducts = service.removeDuplicates();
        service.printProducts("After Removing Duplicates", uniqueProducts);

       
        List<Product> priceList = new ArrayList<>(uniqueProducts);
        service.sortByPrice(priceList);
        service.printProducts("Sorted by Price", priceList);

 
        List<Product> ratingList = new ArrayList<>(uniqueProducts);
        service.sortByRating(ratingList);
        service.printProducts("Sorted by Rating", ratingList);

        List<Product> nameList = new ArrayList<>(uniqueProducts);
        service.sortByName(nameList);
        service.printProducts("Sorted by Name", nameList);

      
        List<Product> priceRatingList = new ArrayList<>(uniqueProducts);
        service.sortByPriceThenRating(priceRatingList);
        service.printProducts("Sorted by Price then Rating", priceRatingList);

        List<Product> filteredByPrice = service.filterByPrice(10000);
        service.printProducts("Filtered by Price >= 10000", filteredByPrice);

        List<Product> filteredByRating = service.filterByRating(3.0);
        service.printProducts("Filtered by Rating >= 3.0", filteredByRating);

   
        List<Product> filteredByCategory = service.filterByCategory("Electronics");
        service.printProducts("Filtered by Category = Electronics", filteredByCategory);

      
        System.out.println("Highest Priced Product: " + service.getHighestPricedProduct());

        System.out.println("Lowest Rated Product: " + service.getLowestRatedProduct());

    
        Map<String, List<Product>> grouped = service.groupByCategory();
        System.out.println("\nGrouped by Category:");
        for (String category : grouped.keySet()) {
            System.out.println(category + " -> " + grouped.get(category));
        }
    }
}
