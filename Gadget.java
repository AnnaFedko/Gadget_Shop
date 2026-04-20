/**
 * The Gadget class represents a general electronic gadget.
 * It acts as a base (parent) class for more specific gadgets
 * such as MP3 players and Mobile phones.
 * 
 * Each gadget has common properties like:
 * - model (name of the device)
 * - price (cost in GBP)
 * - weight (in grams)
 * - size (description of dimensions)
 */

public class Gadget 
{

    // Instance variables (attributes shared by all gadgets)
    private String model; // stores the model name of the gadget
    private double price; // stores the price in GBP
    private int weight; // stores the weight in grams
    private String size; // stores the size of the gadget like "20cmX30cmX15Xcm"

    /**
     * Constructor to initialise a Gadget object with values.
     * 
     *  the model name of the gadget
     *  the price of the gadget in GBP
     *  the weight of the gadget in grams
     *  the size description of the gadget
     */

    /**
     * Getter method for the model of the gadget.
     * return model name
     */
    public Gadget(String model,double price, int weight, String size) 
    {   this.model=model;
        this.price=price;
        this.weight=weight;
        this.size=size;
    }

    /**
     * Getter method for the model of the gadget.
     * return model name
     */
    public String getModel() // get model of the gadget
    { 
        return model; 
    }

    /**
     * Getter method for the price of the gadget.
     * return price in GBP
     */
    public double getPrice()// get price of the gadget
    {
        return price;
    }

    /**
     * Getter method for the weight of the gadget.
     * return weight in grams
     */
    public int getWeight()// get weight of the gadget
    {
        return weight;
    }

    /**
     * Getter method for the size of the gadget.
     * return size description
     */
    public String getSize()// get size of the gadget
    {
        return size;
    }

     /**
     * Overrides the default toString() method.
     * Provides a short summary of the gadget.
     * return formatted string with gadget model
     */
    @Override public String toString() 
    { return "<< Gadget model: " +model+" >>"; }

     /**
     * Displays full details of the gadget.
     * This method is used for printing all information
     * about the gadget.
     * return formatted string containing all gadget details
     */
    public String display() 
    { 
        return "Model: " + model + "\n" +
        "Price: GBP " + price + "\n" +
        "Weight: " + weight + "g\n" +
        "Size: " + size + "\n";
    }
}

