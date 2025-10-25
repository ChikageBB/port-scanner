public class Main {
    public static void main(String[] args) throws InterruptedException {

        if (args.length == 0 || args[0] == "-h") {
            System.out.println("Usage: java PortScanner <host> [options]");
            System.out.println("Options:");
            System.out.println("  -p <ports>    Specific ports (80,443,1000-2000)");
            System.out.println("  -t <threads>  Number of threads (default: 100)");
            System.out.println("  -timeout <ms> Timeout in ms (default: 100)");
            System.out.println("  -v            Verbose output");
            System.out.println("  -h            Show this help");
            return;
        }


        String host = "localhost";
        String portsArg = "1-65535";
        int threads = 100;
        int timeout = 100;
        boolean verbose = false;


        try {
            for (int i = 1; i < args.length; i++) {
                switch (args[i]) {
                    case "-p":
                        if (i + 1 < args.length) {
                            portsArg = args[++i];
                        } else {
                            throw new IllegalArgumentException("Missing port number after -p");
                        }
                        break;
                    case "-t":
                        if (i + 1 < args.length) {
                            threads = Integer.parseInt(args[++i]);
                            if (threads <= 0) {
                                throw new IllegalArgumentException("Thread count must be positive");
                            }
                        } else {
                            throw new IllegalArgumentException("Missing thread count after -t");
                        } break;
                    case "-timeout":
                        if (i + 1 < args.length) {
                            timeout = Integer.parseInt(args[++i]);
                            if (timeout <= 0) {
                                throw new IllegalArgumentException("Timeout must be positive");
                            }
                        } else {
                            throw new IllegalArgumentException("Missing timeout after -timeout");
                        } break;
                    case "-v":
                        verbose = true;
                        break;
                    case "-h":
                        printHelp();
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown option: " + args[i]);

                }
            }

            PortScanner.scan(host, portsArg, threads, timeout, verbose);
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
            System.out.println("Use -h for help");
            System.exit(1);
        }
    }


    public static void printHelp() {
        System.out.println("Java Port Scanner - Multi-threaded port scanning tool");
        System.out.println();
        System.out.println("Usage: java PortScanner <host> [options]");
        System.out.println();
        System.out.println("Examples:");
        System.out.println("  java PortScanner google.com");
        System.out.println("  java PortScanner 192.168.1.1 -p 80,443,8080");
        System.out.println("  java PortScanner localhost -p 1-1000 -t 50 -timeout 200");
        System.out.println();
        System.out.println("Options:");
        System.out.println("  -p <ports>    Ports to scan: 80,443 or 1-1000 or 80,443,1000-2000");
        System.out.println("  -t <threads>  Number of threads (default: 100)");
        System.out.println("  -timeout <ms> Connection timeout in milliseconds (default: 100)");
        System.out.println("  -v            Verbose output");
        System.out.println("  -h            Show this help message");
    }

}
