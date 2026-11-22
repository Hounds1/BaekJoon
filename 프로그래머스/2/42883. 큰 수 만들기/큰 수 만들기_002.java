import java.util.*;

class Solution {
    public String solution(String number, int k) {
        StringBuilder sb = new StringBuilder();
        
        // 아직 버릴 수 있고 (k > 0) | 쌓인 문자가 있고 (sb.length() > 0) | 마지막 문자가 대상보다 작음 (n > sb.charAt(sb.length - 1))
        // 버림 조건
        
        for (int i = 0; i < number.length(); i++) {
            // 이번 차시 대상 잡기
            char cursor = number.charAt(i);
            
            // 아직 버릴 수 있고 (k > 0) | 쌓인 문자가 있고 (sb.length() > 0) | 마지막 문자가 대상보다 작음 (n > sb.charAt(sb.length - 1))
            while (k > 0 && sb.length() > 0 && cursor > sb.charAt(sb.length() - 1)) {
                
                sb.deleteCharAt(sb.length() - 1); // 버림
                k -= 1; // 횟수 차감
            }
        
            sb.append(cursor);
        }
        
        // 제거 없이 이득만 봤으면, 마지막까지 가서 버릴 횟수가 남았으면 (k > 0)
        // 남은 횟수 만큼 뒤에서 날려야 됨.
        String result = sb.toString();
        if (k > 0) {
            int idx = result.length() - k;
            result = result.substring(0, idx);
        }
        
        
        return result;
    }
}