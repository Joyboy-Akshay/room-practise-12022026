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

    public static void main(String[] args){
        MoveZeroes obj = new MoveZeroes();
        obj.moveZeroes();
    }
}