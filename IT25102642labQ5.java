public class IT25102642labQ5 {
    public static void main(String[] args) {
        calculator cal = new calculator();
        int q1 = cal.square(cal.add(cal.multiply(3,4), cal.multiply(5,7) ));
        System.out.println("answer for q1: " + q1);
        int p1= cal.square(cal.add(4,7));
        int p2 = cal.square(cal.add(8,3));
        int q2 = cal.add(p1 , p2);
        System.out.println("answer for q2: " + q2);
    }
    public static class calculator{
        public int add(int a, int b){
            return a+b;
        }
        public int multiply(int a, int b){
            return a*b;
    }
        public int square(int a){
            return a*a;
}}}
