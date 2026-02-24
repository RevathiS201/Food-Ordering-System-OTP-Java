package orders;
import java.util.Random;
public class OTPGenerator {
	  public static int generateOTP() {
	        Random random = new Random();
	        return 1000 + random.nextInt(9000); // 4 digit OTP
	    }
}
