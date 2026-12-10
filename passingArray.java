public class passingArray {
    public static void update(int mark[]) {
        for(int i = 0; i<mark.length; i++){
            mark[i] = mark[i];
        }
        
    }
    public static void main(String[] args) {
        int mark [] = {99,33,90};
        update(mark);
        for(int i = 0; i <mark.length; i++){
            System.out.println(mark[i] + "");
        }
        System.out.println();
    }


    
}
