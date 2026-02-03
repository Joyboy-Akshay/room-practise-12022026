class enterElement{
     static int eleMentLast(int[]arr,int n,int length,int capacity){
        if(length<capacity){
            arr[length]=n;
            length++;
        }
        return length;
    }
    

    public static void main(String[] args) {
        
   
        int[] arr=new int[5];
        int length=0;
        int capacity=5;
        length=eleMentLast(arr,10,length,capacity);
        length=eleMentLast(arr,11,length,capacity);
        length=eleMentLast(arr,12,length,capacity);
        length=eleMentLast(arr,13,length,capacity);
        length=eleMentLast(arr,14,length,capacity);

        
            System.out.println(arr.toString(arr));
        
    }
}