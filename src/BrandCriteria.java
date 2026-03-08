import java.util.ArrayList;
import java.util.List;

public class BrandCriteria implements Criteria{
    private  String brand;

    public BrandCriteria(String brand)
    {
        this.brand = brand;
    }

    @Override
    public List<Product> meetCriteria(List<Product> products)
    {
        List<Product> filtered = new ArrayList<>();

        for (Product product : products)
        {
            if(product.getBrand().equalsIgnoreCase(brand))
            {
                filtered.add(product);
            }

        }
        return filtered;
    }
}
