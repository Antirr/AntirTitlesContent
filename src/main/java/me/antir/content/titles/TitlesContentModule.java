package me.antir.content.titles;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;

public class TitlesContentModule extends JavaPlugin
{
    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

    public TitlesContentModule(JavaPluginInit init)
    {
        super(init);
    }

    @Override
    protected void setup()
    {
        LOGGER.atInfo().log("Antir's Titles Content loaded");
    }
}
