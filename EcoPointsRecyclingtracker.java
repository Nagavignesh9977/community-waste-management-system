import java.io.*;
import java.util.*;
public class EcoPointsRecyclingtracker {
    private static Scanner sc = new Scanner(System.in);
    static HashMap<String,Household> households = new HashMap<>();
    private  static void Registerhousehold()
    {
        System.out.println("Enter the house holds Id ");
        String id = sc.nextLine().trim();
        if(households.containsKey(id))
        {
            System.out.println("Error: House Holds Id is already exists.");
            return;
        }
        System.out.println("Eneter the households name:");
        String name = sc.nextLine().trim();

        System.out.println("enter the address ");
        String address = sc.nextLine().trim();

        Household household = new Household(id,name,address);
        households.put(id,household);
        System.out.println("HouseHold registered successfully on"+household.getJoinDate());
    }
    private static void logRecyclingEvent()
    {
        System.out.println("Enter the house hold Id:");
        String id = sc.nextLine().trim();

        Household household = households.get(id);
        if(household == null)
        {
            System.out.println("Error:HouseHold Id is not found");
            return;
        }
        System.out.println("Enter the Material type(plastic/glass/metal/paper):");
        String material = sc.nextLine().trim();
        double weight = 0.0;
        while (true) { 
            try {
                System.out.println("ENter the weight in Kilogram");
                weight = Double.parseDouble(sc.nextLine());
                if(weight <=0) throw new IllegalArgumentException();
                    break;
                 
            } catch (NumberFormatException e) {
                System.out.println("Invalid weight.must be a position number .");
            }
            catch(IllegalArgumentException a)
            {
                System.out.println("Invalid weight,Must be a positive weights");
            }
            ReCyclingEvent cycle = new ReCyclingEvent( material, weight);
            household.addEvent(cycle);
            System.out.println("Recycling event Logged!points earned:"+cycle.getEchoPoints());
        }
    }
    private static void displayHousehold()
    {
        if(households.isEmpty())
        {
            System.out.println("No Households registered");
            return ;
        }
        System.out.println("\nRegistered HouseHolds");
        for(Household h : households.values())
        {
            System.out.println("ID:"+h.getId()+
        "\nName :"+h.getName()+
    "\n Address"+h.getAddress()+
"\n joined :"+h.getJoinDate());
        }
    }
    private static void displayHouseholdevents()
    {
        System.out.println("Enter the house holds ID");
        String id = sc.nextLine().trim();
        Household household = households.get(id);
        if(household == null)
        {
            System.out.println("Error the id is not found");

        }
        System.out.println("\n Recycling Events for"+household.getName()+":");
        if(household.getEvents().isEmpty())
        {
            System.out.println("No events logged");
        }
        else{
            for(ReCyclingEvent e : household.getEvents())
            {
                System.out.println(e);
            }
            System.out.println("Total Weights: "+household.getTotalweight());
            System.out.println("Total points are:"+household.getpoints());
        }  
    } 
    private static void genrateReports()
    {
        if(households.isEmpty())
        {
            System.out.println("No houseHolds registered");
            return ;
        }
        Household top = null;
        for(Household  h : households.values())
        {
            if(top == null || h.getpoints() > top.getpoints())
            {
                top = h;
            }
        }
        System.out.println("\n HouseHolds with the highest points :");
        System.out.println("ID :"+top.getId()
                        +"\n Name :"+top.getName() +
                    "\n Total points :"+top.getpoints());

        double totalweight = 0.0;
        for(Household h :households.values())
        {
            totalweight += h.getTotalweight();
        }
        System.out.println("The total trash of the community :"+totalweight+"kg");
    }
   private static void saveHouseholdsToFile() {
    try (
        ObjectOutputStream out =
            new ObjectOutputStream(new FileOutputStream("households.ser"))
    ) {
        out.writeObject(households);

        System.out.println("Household data saved.");

    } catch (IOException e) {
        System.out.println("Error saving data: " + e.getMessage());
    }
}
   @SuppressWarnings("unchecked")
private static void loadHouseholdsFromFile() {
    try (
        ObjectInputStream in =
            new ObjectInputStream(new FileInputStream("households.ser"))
    ) {
        households = (HashMap<String, Household>) in.readObject();

        System.out.println("Household data loaded.");

    } catch (FileNotFoundException e) {
        System.out.println("No saved data found. Starting fresh.");

    } catch (IOException | ClassNotFoundException e) {
        System.out.println("Error loading data: " + e.getMessage());
    }
}
    public static void main(String[] args)
    {
        boolean running = true;
        while(running)
        {
            System.out.println("\n ==== Eco-Points Recycling Tracker====");
            System.out.println("1. Register Household");
            System.out.println("2. Log Recycling Event");
            System.out.println("3.Display HouseHolds");
            System.out.println("4.Display HouseHold Recycling Events");
            System.out.println("5. Genrate Reports");
            System.out.println("6. Save and Exit");
            System.out.println("Chosse any Option");
            String choice = sc.nextLine();
            			switch (choice) {
                case "1":
                    Registerhousehold();
                    break;
                case "2":
                    logRecyclingEvent();
                    break;
                case "3":
                    displayHousehold();
                    break;
                case "4":
                    displayHouseholdevents();
                    break;
                case "5":
                    genrateReports();
                    break;
                case "6":
                    saveHouseholdsToFile();
                    running = false;
                    System.out.println("Data saved. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1-6.");
            }

        }
    }
}
