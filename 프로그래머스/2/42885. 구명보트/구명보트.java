import java.util.*;

class Solution {
    public int solution(int[] people, int limit) {
        int answer = 0;
        
        // 정렬 -> 가벼운 사람, 무거운 사람 구분 -> 둘 태울 수 있으면 둘 다 태우기 OR 무거운 한 명만 태우기
        Arrays.sort(people);
        int light = 0;
        int fat = people.length - 1;
        
        while (light <= fat) {
            if(people[light] + people[fat] <= limit) {
                light += 1;
            }
            
            fat -= 1;
            answer += 1;
        }
        
        return answer;
    }
}