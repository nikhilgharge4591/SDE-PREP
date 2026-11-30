public class PhoneSubscriber implements Subscriber{

    public String name;

    PhoneSubscriber(String phoneSubscriber){
        this.name = phoneSubscriber;
    }


    @Override
    public void update(String name) {
        System.out.println("Video uploaded by Code with Nikhil " + name);
    }
}
