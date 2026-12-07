class Solution {
    public boolean backspaceCompare(String s, String t) {
        // char[] sc=s.toCharArray();
        // char[] tc=t.toCharArray();
        // if(sc.length!=tc.length) return false;
        // char[] scs= new char[sc.length];
        // char[] tcs= new char[tc.length];
        // for(int i=0;i<sc.length-1;i++){
        //     if(sc[i+1]=='#'||sc[i]=='#') continue;
        //     scs[i]=sc[i];
        // }
        // for(int i=0;i<tc.length-1;i++){
        //     if(tc[i+1]=='#'||tc[i]=='#') continue;
        //     tcs[i]=tc[i];
        // }
        // if(scs.length!=tcs.length) return false;
        // for(int i=0;i<scs.length;i++){
        //     if(scs[i]!=tcs[i]) return false;
        // }
        // return true;

        return buildString(s).equals(buildString(t));
    }

    private String buildString(String str){
        char[] array=new char[str.length()];
        int idx=0;
        for(char c: str.toCharArray()){
            if(c!='#') array[idx++]=c;
            else if(idx>0) idx--;
        }
        return new String(array,0,idx);
    }
}