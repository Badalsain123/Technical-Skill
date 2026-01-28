//given N array element, count no. of equilibrium index. an index is said to be equilibrium index if sum of element on left side is equal to sum of element on right side.
//-7,1,5,2,-4,3,0

class question2{
    public static void main(String[] args){
        int[] arr = {-7,1,5,2,-4,3,0}
        int N = arr.length
        int rightsum = 0;
        for(int i=0; i<N; i++){
            rightsum + = arr[i];

        }
        int leftsum = 0;
        int count = 0;
        for(int i=0; i<N; i++){
            rightsum-=arr[i];
            if(rightsum==leftsum){
                count++;
           }
           leftsum + = arr[i];
        }
        System.out.print(count);
    }
}