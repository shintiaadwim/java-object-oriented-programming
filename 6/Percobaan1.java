public class Percobaan1 {
    public String id;
    public String description;
    public String date;
    public String time;

    public Percobaan1(String id, String description, String date, String time) {
        this.id = id;
        this.description = description;
        this.date = date;
        this.time = time;
    }

    public void run() {
        System.out.println("Alarm berbunyi pada " + date + " pukul " + time);
    }

    public void terminate() {
        System.out.println("Alarm dimatikan.");
    }

    public void snooze() {
        System.out.println("Alarm ditunda 5 menit.");
    }

    public static void main(String[] args) {
        Percobaan1 alarm1 = new Percobaan1(null, null, "2025-09-09", "06:00");

        alarm1.run();
        alarm1.snooze();
        alarm1.terminate();
    }
}
