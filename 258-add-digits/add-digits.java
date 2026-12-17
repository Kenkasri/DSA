class Solution {

    public int findSum(int num) {
        if(num == 0) {
            return 0;
        }

        return num % 10 + findSum(num / 10);
    }

    public int addDigits(int num) {

        if(num < 10) {
            return num;
        }

        return addDigits(findSum(num));
    }
}