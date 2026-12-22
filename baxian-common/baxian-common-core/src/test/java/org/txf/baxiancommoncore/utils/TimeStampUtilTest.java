package org.txf.baxiancommoncore.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class TimeStampUtilTest {

    @Test
    void getCurrentSeconds() {
        System.out.println(TimeStampUtil.getCurrentSeconds());
    }

    @Test
    void getCurrentMillis() {
        System.out.println(TimeStampUtil.getCurrentMillis());
    }

    @Test
    void getSecondsLaterSeconds() {
        System.out.println(TimeStampUtil.getCurrentSeconds());
        System.out.println(TimeStampUtil.getSecondsLaterSeconds(70));
    }

    @Test
    void getSecondsLaterMillis() {
        System.out.println(TimeStampUtil.getCurrentMillis());
        System.out.println(TimeStampUtil.getSecondsLaterMillis(10000));
    }

    @Test
    void getDaysLaterSeconds() {
        System.out.println(TimeStampUtil.getCurrentSeconds());
        System.out.println(TimeStampUtil.getDaysLaterSeconds(1));
    }

    @Test
    void getDaysLaterMillis() {
        System.out.println(TimeStampUtil.getCurrentMillis());
        System.out.println(TimeStampUtil.getDaysLaterMillis(1));
    }

    @Test
    void getMonthsLaterSeconds() {
        System.out.println(TimeStampUtil.getCurrentSeconds());
        System.out.println(TimeStampUtil.getMonthsLaterSeconds(1));
    }

    @Test
    void getMonthsLaterMillis() {
        System.out.println(TimeStampUtil.getCurrentMillis());
        System.out.println(TimeStampUtil.getMonthsLaterMillis(1));
    }

    @Test
    void getYearLaterSeconds() {
        System.out.println(TimeStampUtil.getCurrentSeconds());
        System.out.println(TimeStampUtil.getYearLaterSeconds(1));
    }

    @Test
    void getYearLaterMillis() {
        System.out.println(TimeStampUtil.getCurrentMillis());
        System.out.println(TimeStampUtil.getYearLaterMillis(1));
    }

    @Test
    void calculateDifferenceMillis() {
        long currentMillis = TimeStampUtil.getCurrentMillis();
        long secondsLaterMillis = TimeStampUtil.getSecondsLaterMillis(1);
        System.out.println(TimeStampUtil.calculateDifferenceMillis(currentMillis, secondsLaterMillis));
    }

    @Test
    void calculateDifferenceSeconds() {
        long currentSeconds = TimeStampUtil.getCurrentSeconds();
        System.out.println(currentSeconds);
        long secondsLaterSeconds = TimeStampUtil.getSecondsLaterSeconds(60);
        System.out.println(secondsLaterSeconds);
        System.out.println(TimeStampUtil.calculateDifferenceSeconds(currentSeconds, secondsLaterSeconds));
    }
}