public class Main {
    public static void main(String[] args) {
        NumberStringGenerator gen = new NumberStringGenerator(10);
        System.out.println(gen.getNumberString());
        System.out.println(gen.getBigNumCount());
    }
}
