import java.util.Scanner;

class SundayPractise{
    //int sum=0;
    //factorial
   /*public static void factorial(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter");
        int num=sc.nextInt();
        int fact=1;
        for(int i=1;i<=num;i++){
            fact=fact*i;
        }
        System.out.println(fact);
    }
   //reverse a number
    public static void reverse(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter");
        int num = sc.nextInt();
        int fake=0;
        while(num>0){
            int temp = num%10;
            fake=(fake*10)+temp;
            num/=10;


        }
        System.out.println(fake);
   }
   void palindrome(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter");
        int num = sc.nextInt();
        int fake=num;
        int sum=0;
        int n=1;
        while(num>0){
            int temp= num%10;
            sum=(sum*1)+temp;
            n*=10;
            num/=10;


        }
        System.out.println(sum);
        if(sum==fake){
            System.out.println("ist a plindrome");
        }else{
            System.out.println("ist not a plindrome");
        }
   }
    public static void gcd(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        while(num2!=0){
            int temp = num2;
            num2 = num1%num2;
            num1=temp;
        }
        System.out.println(num1);
    }*/
    /*public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int sum=0;
        for(int num=1;num<101;num++){

        
            if(num<2){
                
                continue;
            }
            boolean prime = true;
           
                for(int i=2;i<num/2;i++){
                    if(num%i==0){
                        prime=false;
                        break;
                    }
                    
                }
                
            
            if(prime){
                sum+=num;
                
            }
        }System.out.print(sum);
    }*/
   /*public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int binary = 0;
        int place=1;
        while(num>0){
            int remainder = num%2;
            binary+=remainder*place;
            place*=10;
            num/=2;
        }
        System.out.println(binary);
   }*/
    public static void main(String[] args){
        /*Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        int a=0;
        int b=1;
        int a1=a;
        int b1=b;
        System.out.println(a+" "+b+" ");
        for(int i=1;i<=num-2;i++){
            int c=a1+b1;
            System.out.print(c);
            a1=b1;
            b1=c;
            
        }*/
        Scanner sc = new Scanner(System.in);
        System.out.println("enter");
        int num = sc.nextInt();
        int fake=num;
        int sum=0;
        int n=1;
        while(num>0){
            int temp= num%10;
            sum=(sum*10)+temp;
            
            num/=10;


        }
        
        if(sum==fake){
            System.out.println("ist a plindrome");
        }else{
            System.out.println("ist not a plindrome");
        }
    }
}



