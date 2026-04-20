/**
 * The Mobile class represents a mobile phone gadget.
 * It extends the Gadget class, meaning it inherits
 * common properties such as model, price, weight, and size.
 * Additional features specific to Mobile include:
 * - credit balance (used for calls)
 * - a list of phone contacts
 */
import java.util.ArrayList;

public class Mobile extends Gadget
{
    // Instance variables specific to Mobile
    private int credit; // stores available call credit (in minutes)
    private ArrayList<String> phoneContacts; // stores contact list (max 10 contacts)  

    /**
     * Constructor to initialise a Mobile object.
     * Calls the parent (Gadget) constructor and sets mobile-specific fields.
     * mobile model name
     * price in GBP
     * weight in grams
     * size description
     * initial credit balance (minimum 0)
     */
    public Mobile(String model,double price, int weight, String size, int credit) 
    { 
        super(model,price,weight,size); // call parent constructor, as using super call method
        this.credit=Math.max(0,credit); // Ensure credit is not negative
        this.phoneContacts = new ArrayList<>(); // Initialise empty contact list for adding contacts to mobile instances 
    }

    /**
     * Getter method for current credit balance.
     * return credit balance in minutes
     */
    public int getBalance()
    {
        return credit;
    }

    /**
     * Getter method for current credit balance.
     * return credit balance in minutes
     */
    public String topUpBalance(int amount)
    {
        if(amount>0)
        {
            credit=credit+amount;
            return "Top-up succesful. New balance is: " +credit+ " minutes";
            /*System.out.println("Top-up succesful. New balance is: "+credit+" minutes"); - this was used only for testing 
             * program in the terminal window
             */
        }
        else
        { 
            return "Invalid top-up amount. Please, try again.";
            /*System.out.println("Invalid top-up amount. Please, try again. ");
             * - this was used only for testing 
             * program in the terminal window
             */
        }
    }

    /**
     * Overrides the toString() method.
     * Provides a short summary of the mobile device.
     * return formatted string with model and credit balance
     */
    @Override public String toString()
    {
        return "Mobile: " + getModel()+" | Credit balance: "+credit+" minutes"; 
    }

    /**
     * Simulates making a phone call.
     * Deducts credit if sufficient balance is available.
     * return result message (success or failure)
     */
    public String makeCall(String phoneNumber, int duration)
    {
        // Validate duration, duration can't be less or equal 0
        if (duration <=0)
        {
            //System.out.println("Duration of the call must be more then 0. "); 
            //- this was used only for testing program in the terminal window
            return "Error. Call duration must be more than 0 ";
        }

        // Check if enough credit is available, if yes - call performs
        else if (duration<=credit)
        {
            credit=credit-duration;
            //System.out.println("Call to "+phoneNumber+" successful. "); 
            //- used only for testing in terminal window
            return "call to "+phoneNumber+" for "+duration+" min.\nRemaining balance is "+credit+" min.";
        }
        // not enough credit  - call can't be performed
        else 
        {
            //System.out.println(" Your balance is low. Please, top-up your phone to make a call. ");
            return " Call failed. You need: "+duration+" min. on balance. Your balance is: "+credit+" min.";
        }
    }
    // Method to add a contact to the specific mobile (to the instance of the class)
    /**
     * Adds a new contact to the mobile phone.
     * Maximum of 10 contacts allowed.
     * return success or error message
     */
    public String addContact(String name, String number) {
        if (phoneContacts.size() < 10) {
            phoneContacts.add(name + " : " + number);
            return "Contact added to " + getModel();
        } else {
            return "Error: Contact limit reached for this mobile.";
        }
    }

    // Method to get all contacts as a single string for display
    public String getAllContacts() {
        if (phoneContacts.isEmpty()) return "No contacts found.";
        return String.join("\n", phoneContacts);
    }

    /**
     * Overrides the display() method from Gadget.
     * Adds mobile-specific information (credit balance).
     * return full details of the mobile
     */
    public String display()
    {
        return super.display() + 
        "Remaining balance: " + credit + " min.\n";
    }
}
