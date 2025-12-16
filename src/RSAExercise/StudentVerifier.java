package RSAExercise;

public class StudentVerifier {

        private static final int N = 3233;
        private static final int E = 17;

        public static int modPow(int base, int exponent, int mod) {
            long result = 1;
            long b = base % mod;
            int e = exponent;

            while (e > 0) {
                if ((e & 1) == 1) {
                    result = (result * b) % mod;
                }
                b = (b * b) % mod;
                e = e >> 1;
            }

            return (int) result;
        }



        public static void main(String[] args) {
            String receivedMessage = "Exam will be on Friday at 10:00.";
            int receivedSignature = 330;

            System.out.println("=== STUDENT SIDE ===");
            System.out.println("Received message  : " + receivedMessage);
            System.out.println("Received signature: " + receivedSignature);

    }
}
