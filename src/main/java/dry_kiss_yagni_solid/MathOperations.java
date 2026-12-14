package dry_kiss_yagni_solid;

public class MathOperations {
        public int add(int[] m) {
            int sum = 0;
            for (int i = 0; i < m.length; i++){
                sum+= m[i];
            }
            return sum;
        }

    public static void main(String[] args) {
        int[] m = {1,2,3,4};
        MathOperations mathOperations = new MathOperations();
        System.out.println(mathOperations.add(m));
    }
}
