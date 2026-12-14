package mock_live_coding;

public class Task5 {
    //Проверка строки на палиндром
    public static boolean isPalindrome(String string){
        if(string == null){
            throw new NullPointerException("Нельзя использовать null");
        }
        if (string.isEmpty()){
            throw new IllegalArgumentException("Нельзя использовать пустую строку");
        }
        String reverse = new StringBuilder(string).reverse().toString().trim().replace(",","").replace(" ","");
        String old = string.trim().replace(",","").replace(" ","");
        return old.equalsIgnoreCase(reverse);
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome(" AbBa "));
        System.out.println(isPalindrome("DANILA"));
        System.out.println(isPalindrome(""));
    }
}
