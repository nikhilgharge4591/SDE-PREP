import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class TechChannel implements Channel{
    private String name;
    //List
    private final List<Subscriber> subscriberList = new CopyOnWriteArrayList<>();

    TechChannel(String name){
      this.name = name;
    }

    @Override
    public void removeSubscriber(Subscriber subscriber) {
        subscriberList.remove(subscriber);
        System.out.println("Subscriber removed");
    }

    @Override
    public void addSubscriber(Subscriber subscriber) {
        subscriberList.add(subscriber);
        System.out.println("Subscriber added");
    }

    @Override
    public void notifyUpdate(Subscriber subscriber) {
        for(Subscriber s: subscriberList){
           if(s == subscriber){
               s.update(name);
           }
        }
        System.out.println("Subscriber notified");
    }
}
