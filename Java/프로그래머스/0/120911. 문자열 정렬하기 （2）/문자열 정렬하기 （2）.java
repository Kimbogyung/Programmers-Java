class Solution {
    public String solution(String my_string) {
        String answer = "";
        char[] my_char = my_string.toCharArray();
        
        for (int i = 0; i < my_string.length(); i++) {
            char c = my_string.charAt(i);
            if (Character.isUpperCase(c)) {
                my_char[i] = Character.toLowerCase(my_char[i]);
            }
        }
        
        for (int i = 0; i < my_char.length; i++) {
            for (int j = i + 1; j < my_char.length; j++) {
                if (my_char[i] > my_char[j]) {
                    char temp = my_char[i];
                    my_char[i] = my_char[j];
                    my_char[j] = temp;
                }
            }
        }
        answer = new String(my_char);
        return answer;
    }
}