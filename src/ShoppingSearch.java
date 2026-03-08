import java.util.ArrayList;
import java.util.List;

public class ShoppingSearch {
    public static void main(String[] args)
    {
        List<Product> inventory = new ArrayList<>();

        inventory.add(new Product(1,"Air Forces", 60.0,"Nike","Shoes",4.0));
        inventory.add(new Product(2,"Speed cat og",45.0,"puma","shoes",2.0));
        inventory.add(new Product(3,"One star pro", 55.0,"converse","shoes",4.8));
        inventory.add(new Product(4,"White flare",4.99,"pokemon","cards",3.7));
        inventory.add(new Product(5,"Black bolt",4.99,"Pokemon","cards",4.2));
        inventory.add(new Product(5,"151 ETB",50.99,"Pokemon","cards",5.0));

        Criteria price = new PriceRangeCriteria(50,80);
        Criteria brand = new BrandCriteria("Pokemon");
        Criteria category = new CategoryCriteria("Shoes");
        Criteria rating = new CustomerRatingCriteria(4.5);

        System.out.println("Products with a price between 50$ to 80$:");
        printProducts(price.meetCriteria(inventory));

        System.out.println("\n\nPokemon products are:");
        printProducts(brand.meetCriteria(inventory));

        System.out.println("\n\nShoes are:");
        printProducts(category.meetCriteria(inventory));

        System.out.println("\n\nProducts with a at least a rating of 4.5");
        printProducts(rating.meetCriteria(inventory));

        Criteria PokemonAndPrice = new ANDCriteria(price, brand);
        System.out.println("\n\nPokemon products that are between 50$ and 80$");
        printProducts(PokemonAndPrice.meetCriteria(inventory));

        Criteria ShoesOrPokemon = new ORCriteria(brand,category);
        System.out.println("\n\nPokemon products or shoes");
        printProducts(ShoesOrPokemon.meetCriteria(inventory));

    }

    public static void printProducts(List<Product> products)
    {
        if(products.isEmpty())
        {
            System.out.println("None Exits");
            return;
        }

        for (Product product : products)
        {
            System.out.println(product);
        }
    }
}
