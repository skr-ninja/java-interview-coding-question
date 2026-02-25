package com.interview.string;

public class RobotReturn {

    public static void main(String[] args) {

        String s= "UDLR";
        System.out.println(judgeCircle(s));
    }

    public static boolean judgeCircle(String s){
         int y=0,x=0;
        for(char c: s.toCharArray()){
            switch(c){
                case 'U':y++;break;
                case 'D':y--;break;
                case 'L':x--;break;
                case 'R':x++;break;
            }
        }

        return x==0 && y==0;
    }
}
