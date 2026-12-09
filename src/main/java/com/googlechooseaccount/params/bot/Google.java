package com.googlechooseaccount.params.bot;

import com.botmaker.bot.params.Param;

/**
 * Parameters of this bot. Each method is one, whole: its name, its type and, as what it returns, its
 * starting value. A user's own values are kept outside the bot.
 */
@Param
public class Google {

    @GoogleChooseAccountParam(GoogleChooseAccountParam.Id.ACCOUNT)
    public String account() {
        return "";
    }
}
