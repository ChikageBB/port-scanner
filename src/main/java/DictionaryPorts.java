import java.util.HashMap;
import java.util.Map;

public class DictionaryPorts {

    public static final Map<Integer, String> COMMON_SERVICES = new HashMap<>();

    static {
        // Основные интернет-протоколы
        COMMON_SERVICES.put(21, "FTP");
        COMMON_SERVICES.put(22, "SSH");
        COMMON_SERVICES.put(23, "Telnet");
        COMMON_SERVICES.put(25, "SMTP");
        COMMON_SERVICES.put(53, "DNS");
        COMMON_SERVICES.put(67, "DHCP Server");
        COMMON_SERVICES.put(68, "DHCP Client");
        COMMON_SERVICES.put(69, "TFTP");
        COMMON_SERVICES.put(80, "HTTP");
        COMMON_SERVICES.put(110, "POP3");
        COMMON_SERVICES.put(123, "NTP");
        COMMON_SERVICES.put(143, "IMAP");
        COMMON_SERVICES.put(161, "SNMP");
        COMMON_SERVICES.put(162, "SNMP Trap");
        COMMON_SERVICES.put(389, "LDAP");
        COMMON_SERVICES.put(443, "HTTPS");
        COMMON_SERVICES.put(465, "SMTPS");
        COMMON_SERVICES.put(587, "SMTP Submission");
        COMMON_SERVICES.put(636, "LDAPS");
        COMMON_SERVICES.put(993, "IMAPS");
        COMMON_SERVICES.put(995, "POP3S");

        // Веб-сервисы и прокси
        COMMON_SERVICES.put(8080, "HTTP Proxy");
        COMMON_SERVICES.put(8443, "HTTPS Alternative");
        COMMON_SERVICES.put(8888, "HTTP Alternative");
        COMMON_SERVICES.put(9000, "PHP-FPM");
        COMMON_SERVICES.put(9090, "WebSphere");

        // Базы данных
        COMMON_SERVICES.put(1433, "MSSQL");
        COMMON_SERVICES.put(1521, "Oracle DB");
        COMMON_SERVICES.put(3306, "MySQL");
        COMMON_SERVICES.put(5432, "PostgreSQL");
        COMMON_SERVICES.put(27017, "MongoDB");
        COMMON_SERVICES.put(6379, "Redis");
        COMMON_SERVICES.put(9200, "Elasticsearch");
        COMMON_SERVICES.put(11211, "Memcached");

        // Удаленное управление
        COMMON_SERVICES.put(3389, "RDP");
        COMMON_SERVICES.put(5900, "VNC");
        COMMON_SERVICES.put(5901, "VNC-1");
        COMMON_SERVICES.put(5985, "WinRM HTTP");
        COMMON_SERVICES.put(5986, "WinRM HTTPS");

        // Файловые службы
        COMMON_SERVICES.put(2049, "NFS");
        COMMON_SERVICES.put(139, "NetBIOS");
        COMMON_SERVICES.put(445, "SMB");
        COMMON_SERVICES.put(548, "AFP");

        // Игровые серверы
        COMMON_SERVICES.put(25565, "Minecraft");
        COMMON_SERVICES.put(27015, "Steam/CS:GO");
        COMMON_SERVICES.put(7777, "Unreal Tournament");
        COMMON_SERVICES.put(28960, "Call of Duty");

        // Медиа и стриминг
        COMMON_SERVICES.put(1935, "RTMP");
        COMMON_SERVICES.put(554, "RTSP");
        COMMON_SERVICES.put(8000, "Internet Radio");
        COMMON_SERVICES.put(8081, "Video Streaming");

        // Системные службы
        COMMON_SERVICES.put(111, "RPC");
        COMMON_SERVICES.put(135, "MSRPC");
        COMMON_SERVICES.put(137, "NetBIOS Name");
        COMMON_SERVICES.put(138, "NetBIOS Datagram");
        COMMON_SERVICES.put(445, "Microsoft DS");
        COMMON_SERVICES.put(631, "IPP/CUPS");

        // Разработка и контейнеры
        COMMON_SERVICES.put(3000, "Node.js");
        COMMON_SERVICES.put(4200, "Angular");
        COMMON_SERVICES.put(5000, "Flask");
        COMMON_SERVICES.put(8000, "Django");
        COMMON_SERVICES.put(8080, "Tomcat");
        COMMON_SERVICES.put(8081, "Webpack");
        COMMON_SERVICES.put(9000, "Portainer");
        COMMON_SERVICES.put(2375, "Docker");
        COMMON_SERVICES.put(2376, "Docker TLS");

        // Безопасность и мониторинг
        COMMON_SERVICES.put(514, "Syslog");
        COMMON_SERVICES.put(902, "VMware Console");
        COMMON_SERVICES.put(5666, "Nagios");
        COMMON_SERVICES.put(10050, "Zabbix Agent");
        COMMON_SERVICES.put(10051, "Zabbix Server");

        // VoIP и коммуникации
        COMMON_SERVICES.put(5060, "SIP");
        COMMON_SERVICES.put(5061, "SIP TLS");
        COMMON_SERVICES.put(5222, "XMPP");
        COMMON_SERVICES.put(5269, "XMPP Server");
        COMMON_SERVICES.put(3478, "STUN");

        // Принтеры и периферия
        COMMON_SERVICES.put(515, "LPD");
        COMMON_SERVICES.put(631, "IPP");
        COMMON_SERVICES.put(9100, "JetDirect");

        // P2P и торренты
        COMMON_SERVICES.put(6881, "BitTorrent");
        COMMON_SERVICES.put(6889, "BitTorrent");

        // Корпоративные приложения
        COMMON_SERVICES.put(1723, "PPTP");
        COMMON_SERVICES.put(1812, "RADIUS");
        COMMON_SERVICES.put(1813, "RADIUS Accounting");
        COMMON_SERVICES.put(5000, "UPnP");
    }
}
