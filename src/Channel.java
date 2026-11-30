public interface Channel {
    void removeSubscriber(Subscriber subscriber);
    void addSubscriber(Subscriber subscriber);
    void notifyUpdate(Subscriber subscriber);
}
