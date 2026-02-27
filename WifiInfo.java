import java.net.*;
import java.util.Enumeration;


public class WifiInfo {

    public static void main(String[] args) {
        try {
            Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();

            while (interfaces.hasMoreElements()) {
                NetworkInterface networkInterface = interfaces.nextElement();

                if (networkInterface.isUp() && !networkInterface.isLoopback()) {
                    System.out.println("--------------------------------------------------------------- ");
                    System.out.println("--------------------------------------------------------------- ");
                    System.out.println("Interface Name: " + networkInterface.getDisplayName());
                    System.out.println("Connected WiFi Name: " + networkInterface.getName());
                   // Get the hardware (MAC) address
                    byte[] macAddress = networkInterface.getHardwareAddress();
                    // Display the MAC address
                    if (macAddress != null) {
                        System.out.print("MAC Address: ");
                        for (int i = 0; i < macAddress.length; i++) {
                            System.out.format("%02X%s", macAddress[i], (i < macAddress.length - 1) ? "-" : "");
                        }
                        System.out.println(" ");
                    } 
                    


                     System.out.println("--------------------------------------------------------------- ");
                     System.out.println("--------------------------------------------------------------- ");


                    Enumeration<InetAddress> addresses = networkInterface.getInetAddresses();
                    while (addresses.hasMoreElements()) {
                        InetAddress address = addresses.nextElement();
                        System.out.println("Device IP: " + address.getHostAddress());
                        System.out.println("Device NAME: " + address.getHostName());
                        System.out.println("Device CNAME: " + address.getCanonicalHostName());
                        System.out.println("--------------------------------------------------------------- ");
                    }
                }
            }

        } catch (SocketException e) {
            e.printStackTrace();
        }
    }
}