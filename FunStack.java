public class FunStack {
    public static void main(String[] args){
        funA();
    }

    public static void funA(){
        int i = 10;
        funB();
        return;
    }

    public static void funB(){
        int i = 20;
        funC();
        return;
    }

    public static void funC(){
        int i = 30;
        return;
    }
}
