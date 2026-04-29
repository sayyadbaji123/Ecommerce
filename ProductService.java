package Service;

import com.assignment.productmgmt.model.Product;
import comparator.RatingComparator;
import comparator.NameComparator;
import comparator.PriceComparator;

import java.util.*;

public class ProductService {
    private List<Product> productList = new ArrayList<>();
    public void addProducts() {
        productList.add(new Product(1, "Laptop", 50000, 4.5, "Electronics"));
        productList.add(new Product(2, "Phone", 30000, 4.2, "Electronics"));
        productList.add(new Product(3, "Tablet", 20000, 3.8, "Electronics"));
        productList.add(new Product(4, "Headphones", 2000, 4.0, "Accessories"));
        productList.add(new Product(5, "Shoes", 1500, 3.5, "Fashion"));
        productList.add(new Product(6, "Watch", 2500, 4.1, "Fashion"));
        productList.add(new Product(7, "Camera", 40000, 4.7, "Electronics"));
        productList.add(new Product(8, "Book", 500, 3.9, "Stationery"));

        // Duplicate IDs with ratings
        productList.add(new Product(1, "Gaming Laptop", 60000, 4.6, "Electronics"));
        productList.add(new Product(2, "Smartphone", 35000, 4.3, "Electronics"));
    }


  
    public void printProducts(String title, List<Product> list) {
        System.out.println("----- " + title + "---");
        for (Product p : list) {
            System.out.println(p);
        }
        System.out.println();
    }


    public List<Product> removeDuplicates() {
        Set<Product> set = new LinkedHashSet<>(productList);
        List<Product> result = new ArrayList<>();
        for (Product p : set) {
            result.add(p);
        }
        return result;
    }

    public void sortByPrice(List<Product> list) {
        Collections.sort(list);
    }

  
    public void sortByRating(List<Product> list) {
        Collections.sort(list, new RatingComparator());
    }

    
    public void sortByName(List<Product> list) {
        Collections.sort(list, new NameComparator());
    }

  
    public void sortByPriceThenRating(List<Product> list) {
        Collections.sort(list, new PriceComparator());
    }


    public List<Product> filterByPrice(double price) {
        List<Product> result = new ArrayList<>();
        for (Product p : productList) {
            if (p.getprice() >= price) {
                result.add(p);
            }
        }
        return result;
    }


    public List<Product> filterByRating(double rating) {
        List<Product> result = new ArrayList<>();
        for (Product p : productList) {
            if (p.getrating() >= rating) {
                result.add(p);
            }
        }
        return result;
    }

    public List<Product> filterByCategory(String category) {
        List<Product> result = new ArrayList<>();
        for (Product p : productList) {
            if (p.getcategory().equalsIgnoreCase(category)) {
                result.add(p);
            }
        }
        return result;
    }

    
    public Product getHighestPricedProduct() {
        Product highest = productList.get(0);
        for (Product p : productList) {
            if (p.getprice() > highest.getprice()) {
                highest = p;
            }
        }
        return highest;
    }

   
    public Product getLowestRatedProduct() {
        Product lowest = productList.get(0);
        for (Product p : productList) {
            if (p.getrating() < lowest.getrating()) {
                lowest = p;
            }
        }
        return lowest;
    }

   
    public Map<String, List<Product>> groupByCategory() {
        Map<String, List<Product>> map = new HashMap<>();
        for (Product p : productList) {
            if (!map.containsKey(p.getcategory())) {
                map.put(p.getcategory(), new ArrayList<>());
            }
            map.get(p.getcategory()).add(p);
        }
        return map;
    }
}
