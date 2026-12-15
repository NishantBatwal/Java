class StaticBlockDemo {

    static String configMessage;

    static {
        configMessage = "College Management System Initialized";
        System.out.println("Static Block Executed");
    }

    public static void main(String[] args) {

        System.out.println("Main Method Started");

        System.out.println("Configuration Message: " + configMessage);
    }
}