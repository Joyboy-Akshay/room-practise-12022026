class extract{
    void extractD() {
        int num = 356;
        while(num>0){
        int temp = num%10;
        System.out.println(temp);
        num=num/10;
        }
    }
    void sumOfDigit() {
        
        int sum=0;
        int n = -356;
        n= (n<0)? -n:n;
        while(n>0){
            int temp=n%10;
            sum=sum+temp;
            n=n/10;

        }
        System.out.println(sum);
    }
    void addZero(){
        int sum=0;
        int n = 0000;
        n= (n<0)? -n:n;
        int count=0;
        if (n==0) {
            count=1;
            
        }
        while(n>0){
            int temp=n%10;
            count++;
            n=n/10;
            

        }
        System.out.println(count);
    }
    void reverse(){
        int n = 1234;
        n= (n<0)? -n:n;
        int sum=0;
        
        
        while(n>0){
            int temp=n%10;
            sum=(sum*10)+temp;
            n/=10;

        }
        System.out.println(sum);
    }
    void armstrong(){
        int n = 93084;
        n= (n<0)? -n:n;
        int sum=0;
        int m=n;
        int count=0;
         while(n>0){
            int temp=n%10;
            count++;
            n=n/10;
        }
        
        n=m;
        while(n>0){
            int temp=n%10;
            sum+=Math.pow(temp,count);
            n/=10;

        }
        if(sum==m){
            System.out.println("armstrong");
        }else{
            System.out.println("not armstrong");
        }
        
    }
    void palindrome(){
        int n = 1234321;
        n= (n<0)? -n:n;
        int sum=0;
        int m=n;
        
        
        while(n>0){
            int temp=n%10;
            sum=(sum*10)+temp;
            n/=10;

        }if(sum==m){
            System.out.println("palindrome");
        }else{
            System.out.println("not a palindrome");
        }
    }
    public static void main(String[] args) {
        extract obj = new extract();
        //obj.sumOfDigit();
        //obj.extractD();
        //obj.addZero();
        obj.armstrong();
    }
}