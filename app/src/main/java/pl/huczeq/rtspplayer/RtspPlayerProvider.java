package pl.huczeq.rtspplayer;

import org.tinylog.Logger;

import javax.inject.Inject;

import pl.huczeq.rtspplayer.Settings;
import pl.huczeq.rtspplayer.player.RtspPlayer;
import pl.huczeq.rtspplayer.player.exo.ExoPlayerImpl;
import pl.huczeq.rtspplayer.player.vlc.VlcPlayerImpl;

public class RtspPlayerProvider {

    @Inject
    public VlcPlayerImpl.Factory vlcFactory;
    @Inject
    public ExoPlayerImpl.Factory exoFactory;
    @Inject
    public Settings settings;

    @Inject
    public RtspPlayerProvider() {}

    public RtspPlayer build(String... args) {
        Logger.debug("Library " + (settings.useExoPlayer()? "ExoPlayer" : "VLC"));
        if(settings.useExoPlayer())
            return exoFactory.build(args);
        return vlcFactory.build(args);
    }
}
