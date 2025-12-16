public class LargestNub {
      public static int getLargest(int numbers[]){
        int largest = Integer.MIN_VALUE;  // -INFINITY
        int smallest = Integer.MAX_VALUE; // +infinity
        for(int i = 0; i< numbers.length; i++){
            if(largest < numbers[i]){
                largest = numbers[i];
            }
            if(smallest > numbers[i]){
                smallest = numbers[i];
            }
        }
        System.out.println("the smalest number is :" + smallest);
        return largest;
    }
    public static void main(String[] args) {
        int number[] = {1,2,3,6,5,7,0};

        System.out.println("largest value is :" + getLargest(number)); 

    }
}
