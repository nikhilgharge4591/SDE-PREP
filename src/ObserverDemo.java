public class ObserverDemo {
    public static void main(String[] args){
        TechChannel techChannel = new TechChannel("CodeWithNikhil");

        EmailSubscriber emailSubscriber = new EmailSubscriber("nikhilgharge93@gamil.com");
        PhoneSubscriber phoneSubscriber = new PhoneSubscriber("9821865898");

        techChannel.addSubscriber(emailSubscriber);
        techChannel.addSubscriber(phoneSubscriber);

        techChannel.notifyUpdate(emailSubscriber);
        //techChannel.notifyUpdate(phoneSubscriber);

        // Remove Subscriber
        //techChannel.removeSubscriber(phoneSubscriber);

    }
}
