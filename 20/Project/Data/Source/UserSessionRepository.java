package Data.Source;
import Data.Model.User;

public class UserSessionRepository implements SessionRepository<User> {
    @Override
    public void setSession(User session) {
        System.out.println("Sesi User disimpan...");
    }

    @Override
    public User getSession() {
        System.out.println("Mengambil sesi user...");
        return new User();
    }

    @Override
    public void destroySession() {
        System.out.println("Sesi user dihapus...");
    }

    @Override
    public void UpdateSession(User session) {
        System.out.println("Sesi user diperbarui...");
    }
}