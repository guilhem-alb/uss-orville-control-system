package orville.util;

public interface Subscriber<T> {
    public void update(T notification);
}
