// Class Arena: MainHub.java
// Di sinilah semua komponen IoT dijalankan dan diuji.

public class MainHub {

    public static void main(String[] args) {

        // =====================================================
        // UPCASTING: Menyimpan SmartLamp ke dalam wadah SmartDevice
        // SmartLamp IS-A SmartDevice, jadi ini aman dan otomatis
        // Keuntungan: bisa mengelola banyak jenis device dalam 1 tipe
        // Kekurangan: hanya bisa akses method milik SmartDevice
        // =====================================================
        SmartDevice device = new SmartLamp("192.168.1.10");

        // Memanggil turnOn() — tersedia di SmartDevice, tidak ada masalah
        device.turnOn();

        // =====================================================
        // DOWNCASTING: Mengakses kemampuan spesifik SmartLamp
        // 'device' sebenarnya menyimpan objek SmartLamp di memori,
        // tapi wadahnya SmartDevice — sehingga connectWifi() tidak terlihat.
        // Solusi: cast manual ke Connectable agar tombol connectWifi() muncul.
        // =====================================================

        // [DOWNCASTING - Baris 1]
        // 'instanceof' adalah operator pengecekan tipe saat runtime.
        // Kita tanya ke Java: "Apakah objek di dalam 'device' mengimplementasikan Connectable?"
        // Jika TIDAK dicek dan ternyata tipenya salah, Java akan lempar ClassCastException → program crash.
        if (device instanceof Connectable) {

            // [DOWNCASTING - Baris 2]
            // Sintaks: (Connectable) device
            // Artinya: "Paksa Java untuk melihat 'device' bukan sebagai SmartDevice,
            // melainkan sebagai Connectable — sehingga method connectWifi() bisa diakses."
            // Hasilnya disimpan ke variabel baru bertipe Connectable bernama 'connectableDevice'.
            Connectable connectableDevice = (Connectable) device;

            // [DOWNCASTING - Baris 3]
            // Sekarang 'connectableDevice' bertipe Connectable, bukan SmartDevice.
            // Java sudah "membuka kunci" akses ke connectWifi() milik interface Connectable.
            // Method ini tidak bisa dipanggil lewat 'device' langsung karena SmartDevice tidak mengenalnya.
            connectableDevice.connectWifi();
        }

        // =====================================================
        // Output yang diharapkan:
        // Lampu menyala terang dengan IP 192.168.1.10
        // Lampu terhubung ke WiFi rumah
        // =====================================================
    }
}
