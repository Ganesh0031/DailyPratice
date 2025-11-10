package TwoD;

import java.util.Stack;

public class ValidPr {
    public static void main(String[] args) {
        String s="[{()}]";
        Stack<Character>st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
             if(c=='['){
                 st.push(']');
             }
             else if(c=='{'){
                 st.push('}');
             }
             else if(c=='('){
                 st.push(')');
             }

        }
    }
}
