import java.util.Scanner;

class SundayPractise2{
    void  largest(){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int largest = 0;
        while(num>0){
            int temp = num%10;
            if(temp>largest){
                largest = temp;
                
            }
            num=num/10;
        }System.out.println(largest);
    }
    void  smallest(){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int smallest = num;
        while(num>0){
            int temp = num%10;
            if(temp<smallest){
                smallest = temp;
                
            }
            num=num/10;
        }System.out.println(smallest);
    }
    void findEven(){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int fake=num;
        int i=0;
        int j=0;

        while(fake>0){
            int temp=fake%10;
            fake/=10;
            j++;
        }
        int[] arr = new int[j];
        while(num>0){
            int temp=num%10;
            arr[i]=temp;
            num/=10;
            i++;
        }
        i=0;
        while(i<arr.length){
            
            if(arr[i]%2==0){
                System.out.println(arr[i]);
            }
            i++;
        }
       


    }
    void findEvenAlternative(){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        while(num>0){
            int temp=num%10;
            if(temp%2==0){
                System.out.println(temp);
            }
            num/=10;
        }
    }
    void findOddAlternative(){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        while(num>0){
            int temp=num%10;
            if(temp%2!=0){
                System.out.println(temp);
            }
            num/=10;
        }
    }
    void spyNumber(){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int num2=num;
        int sum=0;
        int sum2=1;
        while(num>0){
            int temp=num%10;
            sum+=temp;
            num/=10;

        }
        while(num2>0){
            int temp=num2%10;
            sum2*=temp;
            num2/=10;
        }
        if(sum==sum2){
            System.out.println("spy");
        }else{
            System.out.println("not spy");
        }
        
    }
    int  factorial(int n){
        int fact=1;
        for(int i=1;i<=n;i++){
            fact = fact*i;
        }return fact;
    }
    void strongNumber(){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int fake=num;
        int sum=0;
        while(num>0){
            int temp=num%10;
            sum+=factorial(temp);
            num/=10;
        }
        if(sum==fake){
            System.out.println("Strong number");
        }else{
            System.out.println("not Strong number");
        }
    }
    void perfectNumber(){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int fake=num;
        int sum=0;
        for(int i=1;i<num;i++){
            if(num%i==0){
                sum+=i;
            }
        }if(sum==fake){
            System.out.println("perfect");
        }else{
            System.out.println("not perfect");

        }

    }
    void neon(){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int neon=num*num;
        int sum=0;
        while(neon>0){
            int temp=neon%10;
            sum+=temp;
            neon/=10;

        }
        if(sum==num){
            System.out.println("neon");
        }else{
            System.out.println("not neon");
        }
    }

    public static void main(String[] args){
        SundayPractise2 obj = new SundayPractise2();
        obj.neon();
    }
}