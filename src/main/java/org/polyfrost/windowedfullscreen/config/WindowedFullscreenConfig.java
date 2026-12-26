package org.polyfrost.windowedfullscreen.config;

import org.polyfrost.windowedfullscreen.WindowedFullscreen;
import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;

public class WindowedFullscreenConfig extends Config {
    public WindowedFullscreenConfig() {
        super(WindowedFullscreen.ID + ".json", WindowedFullscreen.NAME, Category.QOL);

        loadFrom("patcher.toml");
    }

    @Switch(
            title = "windowedfullscreen.config.windowed-fullscreen",
            description = "windowedfullscreen.config.windowed-fullscreen.description"
    )
    public boolean windowedFullscreen = false;
}
