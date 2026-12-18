import java.util.*;

class Solution {
    public String[] solution(String myString) {
        String[] parts = myString.split("x");

        ArrayList<String> list = new ArrayList<>();
        for (int i = 0; i < parts.length; i++) {
            if (!parts[i].isEmpty()) {
                list.add(parts[i]);
            }
        }

        Collections.sort(list);

        String[] answer = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            answer[i] = list.get(i);
        }
        return answer;
    }
}