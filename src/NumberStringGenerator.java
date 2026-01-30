public class NumberStringGenerator {

    private String numberString;
    private int bigNumCount;

    public NumberStringGenerator(int numberCount) {
        bigNumCount = 0;
        numberString = "";

        for (int i = 0; i < numberCount; i++) {
            int num = generateRandomNumber();
            if (num > 50) {
                bigNumCount++;
            }
            numberString = numberString + num + "_";
        }
    }

    public String getNumberString() {
        return numberString;
    }

    public int getBigNumCount() {
        return bigNumCount;
    }

    // helper method that returns a random number
    // between 0 and 99
    public int generateRandomNumber() {
        return (int) (Math.random() * 100);
    }
}

