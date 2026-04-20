public class Gadget 
{
    private String model;
    private double price;
    private int weight;
    private String size;

    public Gadget(String model,double price, int weight, String size) 
    {   this.model=model;
        this.price=price;
        this.weight=weight;
        this.size=size;
    }

    public String getModel() // get model of the gadget
    { 
        return model; 
    }

    public double getPrice()// get price of the gadget
    {
        return price;
    }

    public int getWeight()// get weight of the gadget
    {
        return weight;
    }

    public String getSize()// get size of the gadget
    {
        return size;
    }

    @Override public String toString() 
    { return "<< Gadget model: " +model+" >>"; }

    public String display() 
    { 
        return "Model: " + model + "\n" +
        "Price: GBP " + price + "\n" +
        "Weight: " + weight + "g\n" +
        "Size: " + size + "\n";
    }
}

