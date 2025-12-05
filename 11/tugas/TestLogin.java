public class TestLogin {
    public static void main(String[] arguments) {
        Mahasiswa fadilah = new Mahasiswa("fadilah", "123456");
        fadilah = new Mahasiswa("fadilah", "123456", "083853501388", "1B", null);

        boolean result = fadilah.loginPhone("083853501388", "123456");
        if (result) {
            System.out.println("Login berhasil (Mahasiswa)");
        } else {
            System.out.println("Login gagal (Mahasiswa)");
        }

        Dosen fahrul = new Dosen("fahrul", "123456", "19990129");

        result = fahrul.loginUsername("fahrul", "123456", "19990129");
        if (result) {
            System.out.println("Login berhasil (Dosen)");
        } else {
            System.out.println("Login gagal (Dosen)");
        }
    }
}
