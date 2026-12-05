class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>(); 
        for(String s: strs){
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            String key=new String(arr);

            if(map.containsKey(key)){
                List<String> list = map.get(key);
                list.add(s);
            }
            else{
                List<String> list2 = new ArrayList<>();
                list2.add(s);

                map.put(key,list2);
            }
        }
        return new ArrayList<>(map.values());

    }
}