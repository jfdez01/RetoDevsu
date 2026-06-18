package com.automation.e2e.interactions;

public class Helpers {


    public static void sleepSeconds(int seconds) {

        try {
            Thread.sleep(seconds*1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}
