import java.util.List;

public class ANDCriteria implements Criteria{
    private Criteria first;
    private Criteria second;

    public ANDCriteria(Criteria first, Criteria second)
    {
        this.first = first;
        this.second = second;
    }

    @Override
    public List<Product> meetCriteria(List<Product> products)
    {
        List<Product> firstCriteria = first.meetCriteria(products);
        return second.meetCriteria(firstCriteria);
    }
}
