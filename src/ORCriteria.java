import java.util.List;

public class ORCriteria implements Criteria{
    private Criteria first;
    private Criteria second;

    public ORCriteria(Criteria first, Criteria second)
    {
        this.first = first;
        this.second = second;
    }

    @Override
    public List<Product> meetCriteria(List<Product> products) {

        List<Product> firstlist = first.meetCriteria(products);
        List<Product> secondlist = second.meetCriteria(products);

        for (Product product : secondlist)
        {
            if(!firstlist.contains(product))
            {
                firstlist.add(product);
            }
        }
        return firstlist;
    }
}
