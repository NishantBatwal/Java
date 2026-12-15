
class ExecutionOrderDemo {

    static {
        System.out.println("Static Block Executed");
    }

    {
        System.out.println("Instance Block Executed");
    }

    ExecutionOrderDemo() {
        System.out.println("Constructor Executed");
    }

    public static void main(String[] args) {

        System.out.println("Main Method Started");

        System.out.println("Creating First Object");
        ExecutionOrderDemo obj1 = new ExecutionOrderDemo();

        System.out.println("Creating Second Object");
        ExecutionOrderDemo obj2 = new ExecutionOrderDemo();
    }
}
