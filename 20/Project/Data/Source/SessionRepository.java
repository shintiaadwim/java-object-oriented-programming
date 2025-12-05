package Data.Source;

public interface SessionRepository<T> {
    public static final String SHARED_PREFERENCE_NAME = "Shintia";
    void setSession(T t);
    T getSession();
    void destroySession();
    void UpdateSession(T t);
}