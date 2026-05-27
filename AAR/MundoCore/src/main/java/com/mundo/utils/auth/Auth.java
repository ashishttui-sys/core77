package com.mundo.utils.auth;

import java.util.HashSet;
import android.content.Context;
import android.content.pm.PackageManager;
import org.lsposed.lsparanoid.Obfuscate;

@Obfuscate
public final class Auth {

    public static final HashSet<String> AUTH_PKG_SET = new HashSet<String>();

    static {
        // Twitter / X
        AUTH_PKG_SET.add("com.twitter.android");
        AUTH_PKG_SET.add("com.x.android");
        AUTH_PKG_SET.add("com.twitter.android.lite");
        
        // Facebook
        AUTH_PKG_SET.add("com.facebook.katana");
        AUTH_PKG_SET.add("com.facebook.orca");
        AUTH_PKG_SET.add("com.facebook.lite");
        AUTH_PKG_SET.add("com.facebook.mlite");
        AUTH_PKG_SET.add("com.facebook.services");
        AUTH_PKG_SET.add("com.facebook.system");
        AUTH_PKG_SET.add("com.facebook.appmanager");
        AUTH_PKG_SET.add("com.facebook.pages.app");
        AUTH_PKG_SET.add("com.facebook.work");
    }

    /**
     * Yeh method check karta hai ki kya device mein koi FB/Twitter app real mein hai.
     * Lekin browser login force karne ke liye hum iska use doosri file mein block karne ke liye karenge.
     */
    public static boolean isAuthAppInstalled(Context context) {
        PackageManager pm = context.getPackageManager();
        for (String pkg : AUTH_PKG_SET) {
            try {
                pm.getPackageInfo(pkg, PackageManager.GET_ACTIVITIES);
                return true; 
            } catch (PackageManager.NameNotFoundException e) {
                // Agla package check karein
            }
        }
        return false;
    }
}