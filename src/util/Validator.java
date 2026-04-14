package util;

public class Validator {

    public static boolean isValidName(String name){
        return name != null && !name.trim().isEmpty() && name.length() >= 3;
    }

    public static boolean isValidEmail(String email){
        return email != null && email.contains("@") && email.contains(".");
    }

    public static boolean isValidPassword(String password){
        return password != null && password.length() >= 6;
    }

    public static boolean isValidTitle(String title){
        return title != null && !title.trim().isEmpty() && title.length() >= 3;
    }

    public static boolean isValidPrice(String price){
        try {
            double val = Double.parseDouble(price);
            return val >= 0;
        }
        catch (NumberFormatException e) {
            return false;
        }
    }

}