class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        int frenquency[]=new int[2001];
        for(int i=0;i<arr.length;i++){
            frenquency[arr[i]+1000]++;
        }
        boolean unique[]=new boolean[1001];
        for(int i=0;i<frenquency.length;i++){
            if(frenquency[i]>0){
                if(unique[frenquency[i]]==true){
                return false;
            }
            unique[frenquency[i]]=true;
            }
            
        }
        return true;
    }
}