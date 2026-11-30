import java.util.*;

class Solution {
    
    private String[] answer;
    private boolean destinated = false;
    
    public String[] solution(String[][] tickets) {
        List<String> list = new LinkedList<>();
        boolean[] visited = new boolean[tickets.length];
        
        final String icn = "ICN";
        list.add(icn);
        
        Arrays.sort(tickets, (a, b) -> {
            if (a[0].equals(b[0])) {
                return a[1].compareTo(b[1]);
            }
            
            return a[0].compareTo(b[0]);
        });
        
        dfs(icn, list, visited, tickets, 0);
        
        return answer;
    }
    
    public void dfs(String cur, List<String> list, boolean[] visited, String[][] tickets, int cnt) {
        if (destinated) return;
        
        if (cnt == tickets.length) {
            answer = list.toArray(new String[0]);
            destinated = true;
            return;
        }
        
        for (int i = 0; i < tickets.length; i++) {
            if (!visited[i] && tickets[i][0].equals(cur)) {
                visited[i] = true;
                
                String next = tickets[i][1];
                System.out.println("current: " + cur + ", next: " + next);
                list.add(next);
                
                dfs(next, list, visited, tickets, cnt + 1);
                
                list.remove(list.size() - 1);
                visited[i] = false;
            }
        }
    }
}