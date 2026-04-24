public class MainHub {
    public static void main(String[] args) {

        // Upcasting
        SmartDevice device = new SmartLamp("192.168.1.10");

        // Panggil method
        device.turnOn();

        // Downcasting
        // Mengubah kembali ke SmartLamp agar bisa akses connectWifi()
        SmartLamp lamp = (SmartLamp) device;

        lamp.connectWifi();
    }
}
