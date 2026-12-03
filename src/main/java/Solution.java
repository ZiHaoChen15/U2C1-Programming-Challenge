public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        String retuStr = "";
        for (int i = 0; i < str.length(); i += 2) {
            if (!(str.substring(i, i + 1).equals(" "))) {
                retuStr += str.substring(i, i + 1);
            }
        }
        return retuStr;
    }

    public int halvingSteps(int num) {
        int modNum = num;
        int count = 0;
        while (modNum != 1) {
            if ((modNum/2) == 0) {
                modNum = 1;
            } else {
                modNum /= 2;
                count += 1;
            }
        }
        return count;
    }

    public double factorial(int num) {
        double retuVal = 1.0;
        if (num == 0) {
            return retuVal;
        } else {
            for (int i = 1; i <= num; i++) {
                retuVal *= i;
            }
            return retuVal;
        }
    }

    public String rightTriangle(int rows, String symbol) {
        String retuStr = "";
        for (int i = 0; i < rows; i++) {
            for (int g = 0; g <= i; g++) {
                retuStr += symbol;
            }
            retuStr += "\n";
        }
        return retuStr;
    }
}