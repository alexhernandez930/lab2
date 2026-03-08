import java.util.ArrayList;
import java.util.List;

public class CategoryCriteria implements Criteria{
    private String category;

    public CategoryCriteria(String category)
    {
        this.category = category;
    }

    @Override
    public List<Product> meetCriteria(List<Product> products)
    {
        List<Product> filtered = new ArrayList<>();

        for(Product product : products)
        {
            if(product.getCategory().equalsIgnoreCase(category))
            {
                filtered.add(product);
            }
        }
        return filtered;
    }
}
