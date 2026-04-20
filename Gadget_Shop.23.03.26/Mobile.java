
import java.util.ArrayList;

public class Mobile extends Gadget
{
    private int credit;
    private ArrayList<String> phoneContacts;

    public Mobile(String model,double price, int weight, String size, int credit) 
    { 
        super(model,price,weight,size);
        this.credit=Math.max(0,credit);
        this.phoneContacts = new ArrayList<>();
    }

    public int getBalance()
    {
        return credit;
    }

    public String topUpBalance(int amount)
    {
        if(amount>0)
        {
            credit=credit+amount;
            return "Top-up succesful. New balance is: " +credit+ " minutes";
            //System.out.println("Top-up succesful. New balance is: "+credit+" minutes");
        }
        else
        { 
            return "Invalid top-up amount. Please, try again.";
            //System.out.println("Invalid top-up amount. Please, try again. ");
        }
    }

    @Override public String toString()
    {
        return "Mobile: " + getModel()+" | Credit balance: "+credit+" minutes"; 
    }

    public String makeCall(String phoneNumber, int duration)
    {
        if (duration <=0)
        {
            //System.out.println("Duration of the call must be more then 0. ");
            return "Error. Call duration must be more then 0 ";
        }

        else if (duration<=credit)
        {
            credit=credit-duration;
            //System.out.println("Call to "+phoneNumber+" succesful. ");
            return "call to "+phoneNumber+" for "+duration+" min.\nRemaining balance is "+credit+" min.";
        }
        else 
        {
            //System.out.println(" Your balance is low. Please, top-up your phone to make a call. ");
            return " Call failed. You need: "+duration+" min. on balance. Your balance is: "+credit+" min.";
        }
    }
    // Method to add a contact to this specific mobile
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

    public String display()
    {
        return super.display() + 
        "Remaining balance: " + credit + " min.\n";
    }
}
