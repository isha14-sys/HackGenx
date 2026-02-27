package com.mountreach.civicsan;

import android.content.Context;
import android.content.SharedPreferences;

public class CoinManager {

    private static final String PREF_NAME = "MyAppPrefs";
    private static final String KEY_COINS = "userCoins";

    public static int getCoins(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getInt(KEY_COINS, 0);
    }

    public static void setCoins(Context context, int coins) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putInt(KEY_COINS, coins).apply();
    }

    public static void addCoins(Context context, int coinsToAdd) {
        int currentCoins = getCoins(context);
        setCoins(context, currentCoins + coinsToAdd);
    }
}