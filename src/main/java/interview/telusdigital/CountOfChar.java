package interview.telusdigital;

public class CountOfChar {

    //Input aaabbcaab
    //Output a3b2c1a2b1

    public static String countOfChars(String str){
        char chars[] = str.toCharArray();
        String out = "";
        for(int i=0; i<chars.length; i++){
            int count = 1;
            for(int j=i+1; j<chars.length; j++){
               if(chars[i] == chars[j]){
                   count++;
               }else{
                   out += chars[i]+""+count;
                   i = j-1;
                   break;
               }
            }
        }
        return out;
    }

    public static void main(String[] args) {
        System.out.println(countOfChars("aaabbcaab"));
    }
}


