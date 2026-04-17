package com.sai.maven;

public class RemDup {
    public static void main(String [] args) {
        int sai[]={1,1,2,2,2,3,4,4,5};
        if(sai.length==0||sai==null){
            System.out.println("The array is not suitable to perform the information");
            return;
        }
        int i=0;
        for (int j=1;j<sai.length;j++)
        {
         if(sai[i]!=sai[j]){
             i++;
             sai[i]=sai[j];
         }
        }
        for (int after=0;after<=i;after++){
            System.out.print(sai[after]+" ");
        }
    }
}
