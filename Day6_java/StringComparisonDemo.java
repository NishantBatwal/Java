
class StringComparisonDemo {

    public static void main(String[] args) {

        String str1 = new String("Java");
        String str2 = new String("Java");

        System.out.println("Using == : " + (str1 == str2));

        System.out.println("Using equals() : " + str1.equals(str2));
    }

}
