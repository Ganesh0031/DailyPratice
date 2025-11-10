package StackI;

import java.util.Stack;

public class Span {

    public static void main(String[] args) {
      String s="azxxzy";
        Stack<Character>st=new Stack<>();
        char ch=s.charAt(0);
        st.push(ch);
        int n=s.length();
        System.out.println(st);
        for(int i=1;i<n;i++){
          char ch2=s.charAt(i);
          if(st.peek()!=ch2){
              st.push(ch2);
          }
        }
        System.out.println(st);
        StringBuilder ans=new StringBuilder("");
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
     //   System.out.println(ans);
        ans.reverse();
        System.out.println(ans);


    }
}
