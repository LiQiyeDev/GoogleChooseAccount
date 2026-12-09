package com.googlechooseaccount.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.GameUpdates;
import com.botmaker.sdk.api.bot.GameVersion;
import com.botmaker.sdk.api.bot.GameVm;
import com.botmaker.sdk.api.bot.Launcher;
import com.botmaker.sdk.api.bot.ReferenceVersion;
import com.botmaker.sdk.api.bot.Renderer;
import com.botmaker.sdk.api.bot.Run;
import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.geometry.Size;
import com.botmaker.sdk.api.plan.Plan;
import com.botmaker.sdk.api.screens.Shades;
import java.time.Duration;
import java.util.List;

/**
 * Values com.github.BotMakerDev:botmaker-sdk keeps in step with its own windows.
 * <p>Written by BotMaker because this project had none, and <b>yours from that moment</b>:
 * it is never rewritten. BotMaker changes the expression a {@code @SdkValue} method returns and nothing else.
 */
public final class Sdk {
    @SdkValue(SdkValue.Id.RUN)
    public static Run run() {
        return Run.NONE;
    }

    @SdkValue(SdkValue.Id.SCREEN)
    public static Size screen() {
        return new Size(1080, 1920);
    }

    @SdkValue(SdkValue.Id.REFERENCE_DEVICE)
    public static ReferenceVersion referenceDevice() {
        return ReferenceVersion.NONE;
    }

    @SdkValue(SdkValue.Id.RENDERER)
    public static Renderer renderer() {
        return Renderer.FAST;
    }

    @SdkValue(SdkValue.Id.KEEPS_STATE)
    public static Boolean keepsState() {
        return false;
    }

    @SdkValue(SdkValue.Id.MAPPED_ON)
    public static List<GameVersion> mappedOn() {
        return List.of();
    }

    @SdkValue(SdkValue.Id.GAME_UPDATES)
    public static GameUpdates gameUpdates() {
        return GameUpdates.FOLLOWS_LATEST;
    }

    @SdkValue(SdkValue.Id.SHADES)
    public static Shades shades() {
        return Shades.of();
    }

    @SdkValue(SdkValue.Id.SETUP_PLAN)
    public static Plan setupPlan() {
        return Plan.NONE;
    }

    @SdkValue(SdkValue.Id.LAUNCH_TARGETS)
    public static List<Launcher> launchTargets() {
        return List.of();
    }

    @SdkValue(SdkValue.Id.VM)
    public static GameVm vm() {
        return GameVm.of("");
    }

    @SdkValue(SdkValue.Id.GUARD_WORDS)
    public static List<String> guardWords() {
        return List.of();
    }

    @SdkValue(SdkValue.Id.FOUND_DELAY)
    public static Integer foundDelay() {
        return 500;
    }

    @SdkValue(SdkValue.Id.NOT_FOUND_DELAY)
    public static Integer notFoundDelay() {
        return 200;
    }

    @SdkValue(SdkValue.Id.RANDOM_CLICKS)
    public static Boolean randomClicks() {
        return true;
    }

    @SdkValue(SdkValue.Id.CONFIDENCE)
    public static Double confidence() {
        return 0.8;
    }

    @SdkValue(SdkValue.Id.COMPARE_MARGIN)
    public static Double compareMargin() {
        return 0.05;
    }

    @SdkValue(SdkValue.Id.MAX_ROUNDS)
    public static Integer maxRounds() {
        return 50;
    }

    @SdkValue(SdkValue.Id.PATIENCE)
    public static Integer patience() {
        return 3000;
    }

    @SdkValue(SdkValue.Id.FROZEN_AFTER)
    public static Integer frozenAfter() {
        return 60000;
    }

    @SdkValue(SdkValue.Id.STUCK_AFTER)
    public static Duration stuckAfter() {
        return Duration.ofMillis(600000L);
    }

    @SdkValue(SdkValue.Id.RESTART_CAP)
    public static Integer restartCap() {
        return 5;
    }

    @SdkValue(SdkValue.Id.RESTARTS_WITHIN)
    public static Duration restartsWithin() {
        return Duration.ofMillis(1800000L);
    }

    private Sdk() {
    }
}
