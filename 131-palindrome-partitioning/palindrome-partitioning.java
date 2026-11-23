class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>>ans= new ArrayList<>();
        solve(0,s,new ArrayList<>(),ans);
        return ans;
    }
void solve(int index,String s,List<String>temp,List<List<String>>ans){
    if(index==s.length()){
        ans.add(new ArrayList<>(temp));
        return ;
    }
for(int i=index;i<s.length();i++){
    String sub=s.substring(index,i+1);
    if(isPalindrome(sub)){
        temp.add(sub);
        solve(i+1,s,temp,ans);
        temp.remove(temp.size()-1);
    }
}
}
boolean isPalindrome(String s){
    int l=0;int r=s.length()-1;
    while(l<r){
        if(s.charAt(l++)!=s.charAt(r--))
        return false;
    }
    return true;
}
}