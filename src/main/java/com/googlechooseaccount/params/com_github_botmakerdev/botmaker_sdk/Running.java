package com.googlechooseaccount.params.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.bot.params.Param;
import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.plan.Plan;

/**
 * Parameters of com.github.BotMakerDev:botmaker-sdk for this bot, each one method, whole: its name, its type and,
 * as what it returns, the value it starts at. A user's own values are kept outside the bot.
 */
@Param
public class Running {
    @SdkValue(SdkValue.Id.PLAN)
    @Param.Shown(description = "What the bot runs: one of its plans")
    public Plan plan() {
        return Plan.NONE;
    }
}
