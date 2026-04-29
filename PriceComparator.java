package comparator;

import com.assignment.productmgmt.model.Product;
import java.util.Comparator;

public class PriceComparator implements Comparator<Product> {
  
    public int compare(Product p1, Product p2) {
      
        int priceCompare = Double.compare(p1.getprice(), p2.getprice());
        
       
        if (priceCompare == 0) {
            return Double.compare(p1.getrating(), p2.getrating());
        }
        
        return priceCompare;
    }
}