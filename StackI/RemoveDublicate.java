package StackI;

import java.util.Stack;

public class RemoveDublicate {
    public static void main(String[] args) {
        String a="aabcdeeefghiiiiiea";
        Stack<Character>st=new Stack<>();
        StringBuilder ans=new StringBuilder("");
        for(int i=0;i<a.length();i++){

            char ch=a.charAt(i);
            if(st.isEmpty()){
                st.push(ch);
            }
            else if(st.peek()!=ch){
                st.push(ch);
            }
        }
        System.out.println(st);
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        int i=0;int j=ans.length()-1;
        while(i<j){
            char ch=ans.charAt(i);
            ans.setCharAt(i,ans.charAt(j));
            ans.setCharAt(j,ch);
            i++;
            j--;
        }
        System.out.println(ans);
    }
}
