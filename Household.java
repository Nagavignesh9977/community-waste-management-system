import java.io.Serializable;
import java.time.LocalDate;
import java.util.*;

public class Household implements Serializable{
    private String id;
    private String name;
    private String address;
    private LocalDate joinDate;
    private List<ReCyclingEvent> event;
    private double totalpoints;
    public Household(String id,String name,String address)
    {
        this.id = id;
        this.name = name;
        this.address = address;
        this.joinDate = LocalDate.now();
    }
    public String getId()
    {
        return id;
    }
    public String getName()
    {
        return name;
    }
    public String getAddress()
    {
        return address;
    }
    public LocalDate getJoinDate()
    {
        return joinDate;
    }
    public List<ReCyclingEvent> getEvents()
    {
        return event;
    }
    public double getpoints()
    {
        return totalpoints;
    }
    public void addEvent(ReCyclingEvent event)
    {
        this.event.add(event);

    }
    public double getTotalweight()
    {
        double total = 0.0;
        for(ReCyclingEvent i: event)
        {
            total += i.getWeights();
        }
        return total;
    }

}
