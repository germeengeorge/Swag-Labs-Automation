package Utils.logs;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LogsUtils {
    private static Logger logger(){
        return LogManager.getLogger(Thread.currentThread().getStackTrace()[3].getClassName());
    }
    //String...message to facilitate something like info(message,e.getmessage)
    public static void info(String... message){
        logger().info(String.join(" ", message));
    }
    public static void debug(String... message){
        logger().debug(String.join(" ", message));
    }
    public static void error(String... message){
        logger().error(String.join(" ", message));
    }
    public static void warn(String... message){
        logger().warn(String.join(" ", message));
    }
    public static void fatal(String... message){
        logger().fatal(String.join(" ", message));
    }


}
