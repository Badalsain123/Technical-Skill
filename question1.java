

class question1{
    public static void main(String[] args){
        int[] arr = {-1,-5,0,1,2,3};
        int n = arr.length;
        int max = arr[0];
        int count = 0;
        for(int i = 1; i < n; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        for(int i = 0; i < n; i++){
            if(arr[i] < max){
                count++;
            }
        }
        System.out.println("greater element: " + count);
    }
}