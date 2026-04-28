// Class biasa: SmartLamp.java
// "Melunasi hutang" dari SmartDevice (abstract) DAN Connectable (interface).
// Wajib meng-override SEMUA method abstract dari keduanya.

public class SmartLamp extends SmartDevice implements Connectable {

    // Constructor: memanggil constructor milik SmartDevice (parent)
    // menggunakan keyword 'super'
    public SmartLamp(String ipAddress) {
        super(ipAddress);
    }

    // Override dari SmartDevice — melunasi hutang abstract method turnOn()
    @Override
    public void turnOn() {
        // ipAddress bisa diakses karena atributnya 'protected' di parent
        System.out.println("Lampu menyala terang dengan IP " + ipAddress);
    }

    // Override dari Connectable — melunasi hutang method connectWifi()
    @Override
    public void connectWifi() {
        System.out.println("Lampu terhubung ke WiFi rumah");
    }
}
