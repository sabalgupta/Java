import Finance.FeeStructure;
import Login.LoginCredentials;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        FeeStructure feeStructure = new FeeStructure();
        System.out.println("Fee for third sem "+feeStructure.thirdSem);
    
        LoginCredentials loginCredentials = new LoginCredentials();
        System.out.println("Lab Username "+loginCredentials.labUserName);
        System.out.println("Lab Username "+loginCredentials.labPassword);

    }

}