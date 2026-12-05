import java.io.IOException;
import java.util.Scanner;

/** Implements notifications using the notifier abs class */
public class LinuxNotifier extends Notifier{
    private static final boolean validOS = OS_NAME.contains("linux");
    //use notify-send to send notification on linux
    private static final String COMMAND = "notify-send";

    //send notifications without message
    public void sendWithoutMessage(String title){
        if(!validOS){ return; }
        try{
            new ProcessBuilder(COMMAND, title)
                .redirectErrorStream(true)
                .start();
        }catch(IOException e){
                //the only possible error is that notify-send is not installed in this distro
                //so we need to notify the user
                System.out.println("Warning: notify-send is not found in this system. Please install it with sudo apt install libnotify-bin and run this program again");
        }
    }
}
