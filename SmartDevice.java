// Abstract Class: SmartDevice.java
// Merepresentasikan "cetak biru" umum untuk semua perangkat pintar.
// Tidak bisa di-instansiasi langsung karena bersifat abstract.

public abstract class SmartDevice {

    // Atribut protected: bisa diakses oleh class turunan (child class)
    protected String ipAddress;

    // Constructor: dijalankan saat objek turunan dibuat
    public SmartDevice(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    // Abstract method: WAJIB di-override oleh setiap class turunan
    // Tidak ada implementasi di sini, hanya "kontrak"
    public abstract void turnOn();
}
