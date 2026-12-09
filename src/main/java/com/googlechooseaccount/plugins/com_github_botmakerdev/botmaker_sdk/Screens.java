package com.googlechooseaccount.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.screens.Screen;
import com.botmaker.sdk.api.screens.Setup;
import com.botmaker.sdk.api.screens.Button;

/**
 * Values com.github.BotMakerDev:botmaker-sdk keeps in step with its own windows.
 * <p>Written by BotMaker because this project had none, and <b>yours from that moment</b>:
 * it is never rewritten. BotMaker changes the expression a {@code @SdkValue} method returns and nothing else.
 */
@SdkValue(SdkValue.Id.SCREEN_MAP)
public final class Screens {
    public static final class ChooseAnAccount extends Screen {
        public final Button addAnotherAccount = Button.of(Pictures.ADD_ANOTHER_ACCOUNT).never("adds a Google account to the device");

        @Override
        public Setup setup() {
            return Setup.named("Choose an account").start();
        }
    }

    public static final ChooseAnAccount CHOOSE_AN_ACCOUNT = new ChooseAnAccount();

    private Screens() {
    }
}
