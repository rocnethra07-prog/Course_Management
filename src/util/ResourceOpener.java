package util;

import java.awt.*;
import java.net.URI;

public class ResourceOpener {
    public static void open(String url){
        try{
            Desktop.getDesktop().browse(new URI(url));
        }
        catch (Exception e){
            System.out.println("Failed to open resource.");
        }
    }
}
