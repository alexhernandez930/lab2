import java.util.ArrayList;
import java.util.List;

public class CustomerRatingCriteria implements Criteria{
    private double minRating;

    public CustomerRatingCriteria(double minRating)
    {
        this.minRating = minRating;
    }

    public List<Product> meetCriteria(List<Product> products)
    {
        List<Product> filtered = new ArrayList<>();

        for(Product product: products)
        {
            if(product.getRating() >= minRating)
            {
                filtered.add(product);
            }
        }
        return filtered;
    }
}
