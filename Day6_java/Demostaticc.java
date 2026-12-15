class Demostaticc {

    static {
        System.out.println("Static block");
    }

    {
        System.out.println("Instance block");
    }

    Demostaticc() {
        System.out.println("Constructor");
    }

    public static void main(String[] args) {

        System.out.println("Main starts");

        new Demostaticc();
    }
}