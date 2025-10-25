import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class PortScanner {
    private static final int TIMEOUT = 100;
    private static final int MIN_PORT_NUMBER = 0;
    private static final int MAX_PORT_NUMBER = 65535;

    public static void scan(String host, String portsArg, int threads, int timeout, boolean verbose) throws InterruptedException {

        List<Integer> ports = parsePorts(portsArg);

        if (verbose) {
            System.out.println("Scanning " + ports.size() + " ports on " + host);
        }

        ExecutorService executor = Executors.newFixedThreadPool(threads);
        AtomicInteger completed = new AtomicInteger(0);

        for (int port : ports) {
            executor.execute(() -> {
                InetSocketAddress inetSocketAddress = new InetSocketAddress(host, port);

                try (Socket socket = new Socket()) {
                    socket.connect(inetSocketAddress, timeout);
                    String service = DictionaryPorts.COMMON_SERVICES.getOrDefault(port, "unknown");
                    System.out.printf("%s✓%s Host: %s, port %d (%s) is OPEN\n", ConsoleUtils.GREEN, ConsoleUtils.RESET, host, port, service);
                } catch (IOException e) {
                    // closed/filtered/timeout — молчим (или лог если verbose)
                    if (verbose) {
                        System.out.printf("✗ %s:%d closed/filtered%n", host, port);
                    }
                } finally {
                    int done = completed.incrementAndGet();
                    if (verbose && (done % 100 == 0 || done == ports.size())) {
                        System.out.printf("✗ Progress: %d/%d ports scanned\n", done, ports.size());
                    }
                }
            });
        }
        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.MINUTES);
        System.out.println("Finished scanning!!!");
    }

    /*
    парсим порты 1 - 65535
    и 4, 2, 413
     */
    private static List<Integer> parsePorts(String portsArg) {

        if (portsArg == null || portsArg.isEmpty()) {
            throw new IllegalArgumentException("portsArg is null or empty");
        }

        Set<Integer> portsSet = new HashSet<>();
        String[] parts = portsArg.split(",");

        for (String rawPort : parts) {
            String part = rawPort.trim();
            if (part.isEmpty()) continue;

            try {

                if (part.contains("-")) {
                    String[] range = part.split("-", 2);
                    if (range.length != 2) throw new IllegalArgumentException("Invalid range: " + part);
                    int start =  Integer.parseInt(range[0].trim());
                    int end =  Integer.parseInt(range[1].trim());

                    if (start > end) throw new IllegalArgumentException("Range start > end: " + part);
                    if (start < MIN_PORT_NUMBER || end > MAX_PORT_NUMBER) throw new IllegalArgumentException("Port range out of bounds: " + part);

                    for (int p = start; p <= end; p++) {
                        portsSet.add(p);
                    }
                } else {
                    int p = Integer.parseInt(part);
                    if (p < MIN_PORT_NUMBER || p > MAX_PORT_NUMBER) throw new IllegalArgumentException("Port range out of bounds: " + part);
                    portsSet.add(p);
                }

            }catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number in portsSet argument: " + part);
            }

        }
        List<Integer> ports = new ArrayList<>(portsSet);
        Collections.sort(ports);
        return ports;
    }
}
