package pl.huczeq.rtspplayer;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import org.tinylog.Logger;
import org.tinylog.configuration.Configuration;

import java.io.File;

import javax.inject.Inject;

import dagger.hilt.android.HiltAndroidApp;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.plugins.RxJavaPlugins;
import pl.huczeq.rtspplayer.data.sources.cache.ThumbnailCache;
import pl.huczeq.rtspplayer.domain.CameraThumbnailsIntegrityHelper;
import pl.huczeq.rtspplayer.domain.StartingCameraIntegrityHelper;
import pl.huczeq.rtspplayer.ui.start.DataMigrationViewModel;
import pl.huczeq.rtspplayer.util.AppForegroundDetector;
import pl.huczeq.rtspplayer.util.AppLogger;

@HiltAndroidApp
public class RtspPlayerApp extends Application {

    public static RtspPlayerApp get(Context context) {
        return (RtspPlayerApp) context.getApplicationContext();
    }

    @Inject
    public Settings settings;
    @Inject
    public ThumbnailCache thumbnailCache;
    @Inject
    public DataMigrationViewModel dataMigrationManager;
    @Inject
    public AppThemeHelper appThemeHelper;
    @Inject
    public CameraThumbnailsIntegrityHelper cameraThumbnailsIntegrityHelper;
    @Inject
    public StartingCameraIntegrityHelper startingCameraIntegrityHelper;
    @Inject
    public AppForegroundDetector appForegroundDetector;

    @Override
    public void onCreate() {
        super.onCreate();
        AppLogger.configure(this);
        Thread.setDefaultUncaughtExceptionHandler((thread, throwable) -> Logger.error(throwable));
        RxJavaPlugins.setErrorHandler(Logger::error);
        this.appThemeHelper.applyDarkLightTheme();
        this.dataMigrationManager.startProcessing();
        registerActivityLifecycleCallbacks(appForegroundDetector);
    }

    @Override
    public void onTerminate() {
        super.onTerminate();
    }

    @Override
    public void onLowMemory() {
        super.onLowMemory();
        cleanMemory();
    }

    @Override
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        cleanMemory();
    }

    public void cleanMemory() {
        this.thumbnailCache.cleanUp();
    }
}
