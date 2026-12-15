class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        ArrayList<int[]>res= new ArrayList<>();

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){

                if(land[i][j]==1){
                    int topR = i;
                    int leftC = j;
                    int bottomR = i;
                    int rightC = j;
                    

                    while(j<n && land[i][j]==1){ //pehle right
                        rightC=j;
                        j++;
                    }
                    int r= topR; //ab down
                    int l = leftC; 
                    while(r<m && land[r][l]==1){
                        bottomR=r;
                        r++;
                    }
                    res.add(new int[]{topR, leftC, bottomR, rightC});
                    for(int a=topR;a<=bottomR;a++){
                        for(int b=leftC;b<=rightC;b++){
                            land[a][b]=0;
                        }
                    }


                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}