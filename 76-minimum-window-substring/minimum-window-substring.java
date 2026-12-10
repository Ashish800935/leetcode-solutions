class Solution {
    public String minWindow(String s, String t) {
        if(t.length()>s.length()) return "";
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<t.length();i++){
            char ch =t.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)-1);
        }
        int l=0;
        int r=0;
        int idx=-1;
        int count=0;
        int ans=Integer.MAX_VALUE;
        while(r<s.length()){
            char ch=s.charAt(r);
            map.put(ch,map.getOrDefault(ch,0)+1);
            if(map.get(ch)<=0){
                count++;
            }
            while(count==t.length()){
                if(r-l+1<ans){
                    ans=r-l+1;
                    idx=l;
                }
                map.put(s.charAt(l),map.get(s.charAt(l))-1);
                if(map.get(s.charAt(l))<0){
                    count--;
                }
                l++;
            }
            r++;
        }
        return idx==-1?"":s.substring(idx,idx+ans);
    }
}