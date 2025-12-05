public class Dosen extends User {
    private String pangkat;
    private String golongan;
    private String key;

    public Dosen() {}

    public Dosen(String username, String password) {
        super(username, password);
    }

    public void setPangkat(String pangkat) {
        this.pangkat = pangkat;
    }

    public String getPangkat() {
        return pangkat;
    }

    public void setGolongan(String golongan) {
        this.golongan = golongan;
    }

    public String getGolongan() {
        return golongan;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getKey() {
        return key;
    }

    public boolean loginUsername(String username, String password, String key) {
        return super.loginUsername(username, password) && this.key != null && this.key.equals(key);
    }

    public boolean loginPhone(String phone, String password, String key) {
        return super.loginPhone(phone, password) && this.key != null && this.key.equals(key);
    }
}
