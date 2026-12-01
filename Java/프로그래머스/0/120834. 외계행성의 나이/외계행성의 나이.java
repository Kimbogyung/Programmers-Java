class Solution {
    public String solution(int age) {
        String answer = "";
        int len = String.valueOf(age).length();
        int temp = age;
        int index = len - 1;
        
        int[] num = new int [len];
        
        while (temp > 0) {
            num[index--] = temp % 10;
            temp /= 10;
        }
        
        for (int i = 0; i < num.length; i++) {
            char c = (char) (num[i] + 'a');
            answer += c;
        }
        
        return answer;
    }
}