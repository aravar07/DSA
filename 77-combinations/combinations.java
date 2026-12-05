class Solution {
    List<List<Integer>> res = new ArrayList<>();
    List<Integer> curr = new ArrayList<>();
    
    public List<List<Integer>> combine(int n, int k) {
        goBack(1,n,k);
        return res;
        

    }

    public void goBack(int start, int n, int k){

        if(k==0){
            res.add(new ArrayList<>(curr));
            return;
        }
        for(int i=start;i<=n;i++){
            curr.add(i);
            goBack(i+1,n,k-1);
            curr.remove(curr.size()-1);
        }
    }
}