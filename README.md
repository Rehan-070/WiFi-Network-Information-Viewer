# 📡 WiFi & Network Information Viewer (Java)

A Java console application that retrieves and displays detailed network interface information including WiFi name, MAC address, IP address, host name, and canonical name.

---

## 🚀 Features

- 🌐 Lists all active network interfaces
- 📶 Displays connected WiFi interface name
- 🔐 Shows MAC address
- 🖥️ Displays IP address
- 🏷️ Shows host name and canonical host name
- ⚡ Uses Java Networking API

---

## 🧠 How It Works

1. Retrieves all network interfaces using `NetworkInterface.getNetworkInterfaces()`
2. Filters only active and non-loopback interfaces
3. Displays:
   - Interface display name
   - Interface system name
   - MAC address
4. Iterates through IP addresses assigned to the interface
5. Prints:
   - Device IP
   - Host name
   - Canonical host name

---

## 🗂️ Project Files

WifiInfo.java  

Main file contains logic for retrieving and displaying network details.

---

## 🛠️ Requirements

Make sure you have **Java JDK** installed.

Check Java version:

`java -version`

Check Java compiler:

`javac -version`

---

## ▶️ How to Run

# compile the file  
`javac WifiInfo.java`

# run the program  
`java WifiInfo`

---

## 🧪 Example Output

- Interface Name  
- Connected WiFi Name  
- MAC Address  
- Device IP  
- Device NAME  
- Device CNAME  

Displays details for all active network interfaces.

---

## 📚 Technologies Used

`Java`  
`java.net.NetworkInterface`  
`java.net.InetAddress`  

---

## 🤝 Contributing

- Fork the repository
- Add filtering for WiFi only
- Display subnet mask and gateway
- Add GUI version
- Export output to file
- Create a pull request

---

## 📜 License

This project is open-source and free to use for learning purposes.

---

## Author

Rehan Shaikh
