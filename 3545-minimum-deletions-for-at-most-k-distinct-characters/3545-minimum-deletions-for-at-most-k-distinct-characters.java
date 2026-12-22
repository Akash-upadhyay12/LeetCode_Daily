class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> m = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            m.put(c, m.getOrDefault(c, 0) + 1);
        }
        
        List<Map.Entry<Character, Integer>> l = new ArrayList<>(m.entrySet());
        l.sort((a, b) -> a.getValue() - b.getValue());
        
        int c = l.size() - k;
        int sum = 0;
        
        for(Map.Entry<Character, Integer> a : l){
            if(c > 0){
                sum += a.getValue();
                c--;
            }
        }
        return sum;
    }
}
