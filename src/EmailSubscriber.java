public class EmailSubscriber implements Subscriber{
    public String emailSubscriber;

    EmailSubscriber(String emailSubscriber){
        this.emailSubscriber = emailSubscriber;
    }
    @Override
    public void update(String name) {
        System.out.println("EmailObserver has been notified with the new video" + name);
    }
}
