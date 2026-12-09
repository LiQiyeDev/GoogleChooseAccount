package com.googlechooseaccount.params.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.bot.params.Param;
import com.botmaker.sdk.api.bot.BotSettings;
import com.botmaker.sdk.api.bot.SdkValue;

/**
 * Parameters of com.github.BotMakerDev:botmaker-sdk for this bot, each one method, whole: its name, its type and,
 * as what it returns, the value it starts at. A user's own values are kept outside the bot.
 */
@Param
public class Settings {
    @SdkValue(SdkValue.Id.GAME_RUNS_IN)
    @Param.Shown(description = "Where the game runs: a private display, a game VM, or your desktop")
    public BotSettings.Where gameRunsIn() {
        return BotSettings.Where.PRIVATE_DISPLAY;
    }

    @SdkValue(SdkValue.Id.TAKE_OVER)
    @Param.Shown(description = "On your desktop, drive the real mouse and keyboard: for a game that ignores sent clicks")
    public boolean takeOver() {
        return false;
    }

    @SdkValue(SdkValue.Id.DISPLAY_BACKEND)
    @Param.Shown(description = "Which private display hosts the game")
    public BotSettings.DisplayBackend displayBackend() {
        return BotSettings.DisplayBackend.AUTO;
    }

    @SdkValue(SdkValue.Id.INPUT_BACKEND)
    @Param.Shown(description = "Which Linux backend drives the real mouse and keyboard")
    public BotSettings.InputBackend inputBackend() {
        return BotSettings.InputBackend.AUTO;
    }
}
