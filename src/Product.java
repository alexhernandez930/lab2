public class Product {
    private int id;
    private String name;
    private double price;
    private String brand;
    private String category;
    private double rating;

    public Product(int id,String name, double price, String brand, String category, double rating)
    {
        this.id = id;
        this.name = name;
        this.price = price;
        this.brand = brand;
        this.category = category;
        this.rating = rating;

    }

    public int getid()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public double getPrice()
    {
        return price;
    }

    public String getBrand()
    {
        return brand;
    }

    public String getCategory()
    {
        return category;
    }

    public double getRating()
    {
        return rating;
    }

    @Override
    public String toString()
    {
        return "Product id: " + id + ", name = " + name
                + ", price = " + price +
                ", brand = " + brand +
                ", Category = " + category +
                ", rating = " + rating;
    }
}
