class Solution {
    List<String> res = new ArrayList<>();
    public List<String> restoreIpAddresses(String s) {
        int idx=0;
        int sgements=0;
        String curr="";

        backtrack(s,0,0,"");

        return res;

    }
    public void backtrack(String s, int idx, int segment, String curr){
        
        
        
        if(segment==4){
            if(idx==s.length()){
                res.add(curr);
            }
            return;
        }
        for(int len=1;len<=3;len++){
            
            if(idx+len>s.length()){
                break;
            }
            
            String part = s.substring(idx,idx+len);
            int num = Integer.parseInt(part);

            if(num>255){
                break;
            }
            if(part.length()>1 && part.charAt(0)=='0'){
                break;
            }
            String newCurr = curr.isEmpty() ? part : curr+"."+part;
            backtrack(s,idx+len,segment+1,newCurr);
        }
    }
}