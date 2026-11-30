class Solution {
    public int solution(int hp) {
        int answer = 0;
        int remain = 0;

        while(hp > 0) {
            if (hp >= 5) {
                answer += hp / 5;
                remain += hp % 5;
                hp = hp - (answer * 5);
            }
            if (hp < 5 && hp >= 3) {
                answer += hp / 3;
                answer += hp % 3;
                hp = hp - (answer * 3);
            }
            if (hp < 3 && hp >= 1) {
                answer += hp / 1;
                answer  += hp % 1;
                hp = hp - (answer * 1);
            }
            
        }
        return answer;
    }
}