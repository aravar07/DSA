class Solution {
    public String replaceDigits(String s) {
       StringBuilder sb = new StringBuilder(s);

       for(int i=0;i<s.length();i++){
            if(i%2!=0){
                int num = s.charAt(i)-'0';
                sb.setCharAt(i,(char)(sb.charAt(i-1)+num));
            }
        }
        return sb.toString(); 
    }
}