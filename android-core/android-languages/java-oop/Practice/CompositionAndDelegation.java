public class CompositionAndDelegation {

    interface Logger {
        void log(String message);
    }

    static class ConsoleLogger implements Logger {
        @Override
        public void log(String message) {
            System.out.println("console: " + message);
        }
    }

    static class Service {
        private final Logger logger;

        Service(Logger logger) {
            this.logger = logger;
        }

        void start() {
            logger.log("started");
        }
    }

    // TASK 1 (Basic): Create a Service with a ConsoleLogger and call start().

    // TASK 2 (Intermediate): Create class PrefixedLogger implements Logger.
    // Its constructor takes another Logger. Its log() method forwards "[app] " + message to it.

    // TASK 3 (Intermediate): Create class SilentLogger implements Logger whose log() does nothing.
    // Use it to build a Service in main that produces no output on start().

    // TASK 4 (Interview): Explain in a comment why composition would be preferred over inheritance
    // when a Service needs logging behaviour from several different logger types.

    public static void main(String[] args) {
        Service service = new Service(new ConsoleLogger());
        service.start();
    }
}
