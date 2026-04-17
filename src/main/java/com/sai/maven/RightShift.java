package com.sai.maven;

public class RightShift {
    public static void main(String[] args) {
        int sai[]={1,2,3,4,5};
        if(sai==null||sai.length<2){
            System.out.println("The array is null");
            return;
        }
        int k=4;

        while (k>=1){
            int temp = sai[sai.length - 1];
            int i = sai.length - 1;
            for (int j = i - 1; j >= 0; j--) {
                sai[i] = sai[j];
                i--;

            }
            sai[i]=temp;
            k--;
        }
//        sai[i]=temp;
        for(int right:sai){
            System.out.print(right+" ");
        }
    }
}
