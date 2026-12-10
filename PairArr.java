public class PairArr {
    public static void pairArr(int number[]){
        int tp = 0;
        for(int i = 0; i < number.length; i++){
            int curr = number[i];
            for( int j=i+1; j<number.length; j++){
                tp++;
                System.out.print("(" + curr + " "+ number[j]+")");

            }
            System.out.println();

        }
        System.out.println("tp" + tp);

    }
    public static void main(String []args){
        int number [] = {2,4,6,10};
        pairArr(number);

    }
    
}
