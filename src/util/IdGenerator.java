package util;


public class IdGenerator {

    private static int user = 1;
    private static int course = 1;
    private static int lesson = 1;
    private static int resource = 1;
    private static int assignment = 1;

    public static String generateUserID(){
        return "USR-"+user++;
    }

    public static String generateCourseID(){
        return "CRS-" + course++;
    }

    public static String generateLessonID(){
        return "LSN-" + lesson++ ;
    }

    public static String generateResourceID(){
        return "RES-" + resource++;
    }

    public static String generateAssignmentID(){
        return "ASS-"+ assignment++;
    }
}
