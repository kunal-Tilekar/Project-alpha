public class ex {
    static void main(String[] args) {
        int[] arr = {20,23,9,46,28};

        int max=0;

        for(int i =0;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }

        }
        System.out.println(max);
    }
}
