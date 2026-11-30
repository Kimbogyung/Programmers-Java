class Solution {
    public int solution(int[] numbers) {
        int answer = 0;
        int numbers_first = 0;
        int numbers_end = 0;
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] > numbers[j]) {
                    int temp = numbers[i];
                    numbers[i] = numbers[j];
                    numbers[j] = temp;
                }
            }
        }
        numbers_first = numbers[0] * numbers[1];
        numbers_end = numbers[numbers.length-1] * numbers[numbers.length-2];
        if (numbers_first > numbers_end) {
            answer = numbers_first;
        }
        else {
            answer = numbers_end;
        }
        return answer;
    }
}