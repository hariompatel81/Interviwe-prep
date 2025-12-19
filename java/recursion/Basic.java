public class Basic {

    public int sum(int count){
        if(count == 5)
            return 5;
        System.out.println(count);
        count ++;
        sum(count);
        return count;
    }

    public static void main(String args[]) {
        int count = 0;
        new Basic().sum(count);
    }
}