import java.util.ArrayList;
import java.util.List;

public class PriceRangeCriteria implements Criteria{
    private double minPrice;
    private double maxPrice;

    public PriceRangeCriteria(double minPrice, double maxPrice)
    {
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
    }

    @Override
    public List<Product> meetCriteria(List <Product> products)
    {
        List<Product> filtered = new ArrayList<>();

        for(Product product : products)
        {
            if(product.getPrice() >= minPrice && product.getPrice() <= maxPrice)
            {
                filtered.add(product);
            }
        }
        return filtered;
    }
}
