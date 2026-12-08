package Utils;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TimeUtils {
    public static String getFullTimeStamp() {
        return new SimpleDateFormat("yyyy-MM-dd_hh-mm-ss").format(new Date());
    }
    public static String getTimeStamp() {
        return new SimpleDateFormat("hh-mm-ss").format(new Date());
    }

}
