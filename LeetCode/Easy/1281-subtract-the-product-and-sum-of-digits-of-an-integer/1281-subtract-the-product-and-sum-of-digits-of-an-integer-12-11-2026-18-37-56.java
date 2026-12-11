class Solution {
    public int subtractProductAndSum(int n) {
       int result=0;
       int mul=1;
       int sub=0;
       int hold=0;
      while(n>0){
         hold=n%10;
         mul*=hold;
        sub+=hold;
        result=mul-sub;
         n/=10;
      }
     
      return result;


        
        
      
        
    }
}