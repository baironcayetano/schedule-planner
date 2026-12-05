public class Main {

    public static void main(String[] args) {
        TaskManager manager = getTaskManager();
        Menu menu = new Menu();
        menu.run(manager);
    }

    /** Choose the correct task manager depending on the OS and selects the correct notification system */
    private static TaskManager getTaskManager(){
        String osName = System.getProperty("os.name","").toLowerCase();

        //display warning that notifications are only supported on linux
        if(!osName.contains("linux")){
            System.out.println("WARNING: This OS does not support notifications");
        }

        //Right now, it only supports notifications on linux.
        //In the future, if it supports more notifications
        //it will be added here

        //default - linux
        return new TaskManager(new TaskRepository(), new LinuxNotifier());
    }
}
