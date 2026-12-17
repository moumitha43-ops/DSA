class Solution {
    public void f(int l,List<Integer> temp,int[] vis,int[] arr, List<List<Integer>> ans){
        if(l==arr.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=0;i<arr.length;i++){
            if(vis[i]==1){
                continue;
            }
            vis[i]=1;
            temp.add(arr[i]);
            f(l+1,temp,vis,arr,ans);
            temp.remove(temp.size()-1);
            vis[i]=0;
        }
    }
    public List<List<Integer>> permute(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        int[] vis = new int[arr.length];
        f(0,temp,vis,arr,ans);
        return ans;
    }
}