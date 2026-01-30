public class VowelCounter {

    private int vowelCount;

    // constructor
    // Precondition: str.length() > 0, str is all lowercase
    public VowelCounter(String str) {
        int count = 0;

        for (int i = 0; i < str.length(); i++){
            if(isVowel(str.substring(i,i+1))){
                count++;
            }
        }

        vowelCount = count;
    }

    public int getVowelCount() {
        return vowelCount;
    }

    // Precondition: c.length() == 1
    public boolean isVowel(String c) {
        if (c.equals("a") || c.equals("e") || c.equals("i") || c.equals("o") || c.equals("u")) {
            return true;
        } else {
            return false;
        }
    }
}

