import java.io.IOException;

/** Notifier help us work with native notifications */
abstract class Notifier{
    //OS name
    protected static final String OS_NAME = System.getProperty("os.name","").toLowerCase();

    private static final boolean validOS = OS_NAME.contains("linux"); //linux default

    //use notify-send to send notification on linux
    private static final String COMMAND = "notify-send";

    //send notifications with message
    public void send(String title, String message){
        if(!validOS){ return; }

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
