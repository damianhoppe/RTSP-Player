package pl.huczeq.rtspplayer.util;

import android.app.Application;
import android.content.Context;

import org.tinylog.configuration.Configuration;

import java.io.File;

public class AppLogger {

    public static void configure(Application application) {
        File logDir = getLogsDir(application);
        Configuration.set("writer1", "logcat");
        Configuration.set("writer2", "rolling file");
        Configuration.set("writer2.file", new File(logDir, "{date}.log").getAbsolutePath());
        Configuration.set("writer2.charset", "UTF-8");
//        Configuration.set("writer2.policies", "size:5mb");
        Configuration.set("writer2.backups", "10");
    }

    public static File getLogsDir(Context context) {
        return new File(context.getNoBackupFilesDir(), "logs");
    }
}
