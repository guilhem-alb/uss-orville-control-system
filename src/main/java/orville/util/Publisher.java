package orville.util;

public interface Publisher<T> {
    public void subscribe(Subscriber<T> subscriber);
    public void unsubscribe(Subscriber<T> subscriber);
    public void notifySubscribers();
}
