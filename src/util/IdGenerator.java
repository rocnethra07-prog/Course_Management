package util;


public class IdGenerator {

    private static int user = 1;
    private static int course = 1;

    public static String generateUserID(){
        return "USR-"+user++;
    }

    public static String generateCourseID(){
        return "CRS-" + course++;
    }

}
