import java.util.Arrays;

class MoveZeroes{

    public void moveZeroes(){
            int[] arr = {0,0,0,0,0,1,2,3,0,0,5,0,8,1,0};
            
            for (int i = 0; i < arr.length; i++) {
                for(int j=0;j<arr.length-1;j++){
                    if(arr[j]==0){
                        int temp = arr[j];
                        arr[j]=arr[j+1];
                        arr[j+1]=temp;
                    }
                }
                
            }
            System.out.println(Arrays.toString(arr));
   }

    public void OptimizedMoveZeroes(){
        int[] arr = {0,0,0,0,0,1,2,3,0,0,5,0,8,1,0};

        int j=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!=0){
                arr[j]=arr[i];
                j++;
            }
            
        }
        while(j<arr.length){
            arr[j]=0;
            j++;
        }
        System.out.println(Arrays.toString(arr));
   }

    public void moveZeroesToFront(){
        int[] arr = {0,0,0,0,0,1,2,3,0,0,5,0,8,1,0};
        for (int i = 0; i < arr.length; i++) {
            for (int j = arr.length-1; j >0; j--) {
                if(arr[j]==0){
                    int temp = arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                }
                
            }
            
        }
         System.out.println(Arrays.toString(arr));
    }
    public void OptimizedMoveZeroesToFront(){
        int[] arr = {0,0,0,0,0,1,2,3,0,0,5,0,8,1,0};
        int j=arr.length-1;
        for (int i = arr.length-1; i >=0; i--) {
            
                if(arr[i]!=0){
                    arr[j]=arr[i];
                    j--;
                }
            
        }
        while(j>=0){
                arr[j]=0;
                j--;
            }
        System.out.println(Arrays.toString(arr));
    }

    public static void main(String[] args){
        MoveZeroes obj = new MoveZeroes();
        obj.OptimizedMoveZeroesToFront();
    }
}