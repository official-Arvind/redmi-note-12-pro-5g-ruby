package com.ot.pubsub.util;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f900a = 604800000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f901b = 86400000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f902c = 43200000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f903d = 3600000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f904e = 60000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f905f = 1000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f906g = "yyyyMMdd";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f907h = "TimeUtil";

    public static boolean a(long j2) {
        long jF = f();
        return jF <= j2 && j2 < f901b + jF;
    }

    public static boolean b(long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        return timeInMillis <= j2 && j2 < f901b + timeInMillis;
    }

    public static long c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = (jCurrentTimeMillis - (jCurrentTimeMillis % f901b)) - f901b;
        if (j2 < 0) {
            return 0L;
        }
        return j2;
    }

    public static long d() {
        return (c() + f901b) - 1;
    }

    public static String e() {
        return TimeZone.getDefault().getDisplayName(false, 0);
    }

    public static long f() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+0"));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static long g() {
        return (f() + f901b) - 1;
    }

    public static long h() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static long i() {
        return (f() + f901b) - 1;
    }

    public static boolean j() {
        long jF = f() + f901b;
        long j2 = jF - 900000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        return j2 < jCurrentTimeMillis && jCurrentTimeMillis < jF;
    }

    public static long a() {
        return System.currentTimeMillis();
    }

    public static boolean d(long j2) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
        calendar2.setTimeInMillis(j2);
        return calendar2.get(1) == calendar.get(1) && calendar2.get(2) == calendar.get(2) && calendar2.get(5) == calendar.get(5);
    }

    public static String a(Date date) {
        return new SimpleDateFormat(f906g).format(date);
    }

    public static int c(long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j2);
        return calendar.get(11);
    }

    public static Date a(String str) {
        Date date = new Date();
        try {
            return new SimpleDateFormat(f906g).parse(str);
        } catch (Exception e2) {
            j.b(f907h, "integerStringToDate exception:", e2);
            return date;
        }
    }

    public static long b() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        j.a(f907h, "getTodayLocalBeginTime " + timeInMillis);
        return timeInMillis;
    }

    public static boolean a(long j2, long j3) {
        return Math.abs(System.currentTimeMillis() - j2) >= j3;
    }
}
