import java.io.IOException;

public class Notifier{
    //use notify-send to send notifications on linux
    private static final String COMMAND = "notify-send";
    //true when its linux
    private final boolean isLinux = System.getProperty("os.name","").toLowerCase().contains("linux");
    public void send(String title, String message){
        if(!isLinux){
            return;
        }

        try{
            new ProcessBuilder(COMMAND, title, message)
                .redirectErrorStream(true)
                .start();
        }catch(IOException e){
                //the only possible error is that notify-send is not installed in this distro
                //so we need to notify the user
                System.out.println("Warning: notify-send is not found in this system. Please install it with sudo apt install libnotify-bin and run this program again");
        }
    }
}
