public class StackOverflowError {

    public static void main(String[] args){
        recurse();
    }
    public static void recurse(){
        recurse();
    }
}
