public class validpassword {
    static int checkPassword(String str) {
        //1:check if the length of the pass is less than 4
        if (str.length() < 4) {
            return 0;
        }
        //5:starting character must not be a digit 
        if (str.charAt(0) >= '0' && str.charAt(0) <= '9') {
            return 0;
        }
        boolean hasDigit = false;
        boolean hasCapital = false;
        
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            //4:no space or slash
            if (ch == ' ' || ch == '/') {
                return 0;
            }
            //2:atleast one digit
            if (ch >= '0' && ch <= '9') {
                hasDigit = true;
            }
            //3:at least one capital
            if (ch >= 'A' && ch <= 'Z') {
                hasCapital = true;
            }
        }
        if (hasDigit && hasCapital) {
            return 1;
        } else {
            return 0;
        }
    }
    public static void main(String[] args) {
        System.out.println(checkPassword("aA1_67"));
        System.out.println(checkPassword("a987abC012"));
        System.out.println(checkPassword("1aA_"));
        System.out.println(checkPassword("ab12"));
        System.out.println(checkPassword("aA1 "));
    }
}