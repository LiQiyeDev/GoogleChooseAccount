package com.googlechooseaccount.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.screens.Screen;
import com.botmaker.sdk.api.screens.Setup;
import com.botmaker.sdk.api.screens.Button;
import com.botmaker.sdk.api.screens.Mark;
import com.botmaker.sdk.api.screens.Caption;
import com.botmaker.sdk.api.screens.Area;
import com.googlechooseaccount.params.bot.Google;

/**
 * Values com.github.BotMakerDev:botmaker-sdk keeps in step with its own windows.
 * <p>Written by BotMaker because this project had none, and <b>yours from that moment</b>:
 * it is never rewritten. BotMaker changes the expression a {@code @SdkValue} method returns and nothing else.
 */
@SdkValue(SdkValue.Id.SCREEN_MAP)
public final class Screens {
    public static final class ChooseAnAccount extends Screen {
        public final Button addAnotherAccount = Button.of(Pictures.ADD_ANOTHER_ACCOUNT).never("adds a Google account to the device");
        public final Mark chooseAnAccount = Mark.of(Caption.of(Texts.CHOOSE_AN_ACCOUNT,
                Area.of(Pictures.ADD_ANOTHER_ACCOUNT, 2.306, -9.062, 6.944, 1.094)));
        public final Button pickAccount = Button.of(Caption.saying(Google::account, Area.of(Pictures.ADD_ANOTHER_ACCOUNT, -0.333, -5.625, 12.222, 5.156)))
                .leaving();

        @Override
        public Setup setup() {
            return Setup.named("Choose an account").start();
        }
    }

    public static final ChooseAnAccount CHOOSE_AN_ACCOUNT = new ChooseAnAccount();

    private Screens() {
    }
}
