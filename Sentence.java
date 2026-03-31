public class Sentence {
    private String text;

    public Sentence(String aText){
        text = aText;
        System.out.println("Result: " + isPalindrome(0, text.length() - 1));
    }
    public boolean isPalindrome(int start, int end){
        //base sitiaution
        if(start >= end){
            return true;
        }

        char first = Character.toLowerCase(text.charAt(start));
        char last = Character.toLowerCase(text.charAt(end));
        
        //recursion
        if(Character.isLetter(first) && Character.isLetter(last))
        {
            if(first == last){
                return isPalindrome(start + 1, end - 1);
            }

            else
            {
                return false;
            }
        }

        else if(!Character.isLetter(last)){
            //recursion
            return isPalindrome(start, end - 1);
        }

        else {
            return isPalindrome(start +1, end);
        }
    }
}
