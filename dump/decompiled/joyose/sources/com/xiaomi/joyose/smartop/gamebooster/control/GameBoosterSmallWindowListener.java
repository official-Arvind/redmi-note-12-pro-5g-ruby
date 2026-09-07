package com.xiaomi.joyose.smartop.gamebooster.control;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import com.xiaomi.joyose.smartop.smartp.SmartPPkgStatusManager;
import miui.app.IFreeformCallback;
import miui.app.MiuiFreeFormManager;

/* JADX INFO: loaded from: classes.dex */
public class GameBoosterSmallWindowListener extends ContentObserver {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f1203m = GameBoosterSmallWindowListener.class.getSimpleName();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static GameBoosterSmallWindowListener f1204n = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SmartPPkgStatusManager f1209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f1210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Uri f1211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public IFreeformCallback f1213i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private z.j f1214j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String[] f1215k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    String[] f1216l;

    private GameBoosterSmallWindowListener(Context context, Handler handler) {
        super(handler);
        this.f1206b = 0;
        this.f1207c = null;
        this.f1208d = null;
        this.f1210f = Settings.Secure.getUriFor("freeform_package_name");
        this.f1211g = Settings.Secure.getUriFor("freeform_window_state");
        this.f1205a = context;
        this.f1215k = new String[1];
        this.f1216l = new String[1];
        this.f1212h = MiuiFreeFormManager.getMiuiFreeformVersion();
        this.f1214j = z.j.h(context);
        this.f1209e = SmartPPkgStatusManager.c(this.f1205a);
        this.f1213i = new IFreeformCallback.Stub() { // from class: com.xiaomi.joyose.smartop.gamebooster.control.GameBoosterSmallWindowListener.1
            @Override // miui.app.IFreeformCallback
            public void dispatchFreeFormStackModeChanged(int i2, MiuiFreeFormManager.MiuiFreeFormStackInfo miuiFreeFormStackInfo) {
                if (i2 == 0 || i2 == 1) {
                    String str = miuiFreeFormStackInfo.packageName;
                    v0.b.a(GameBoosterSmallWindowListener.f1203m, "GET SMALL SCREEN CHANGED: " + str);
                    if (str != null && !str.equals(GameBoosterSmallWindowListener.this.f1207c)) {
                        GameBoosterSmallWindowListener gameBoosterSmallWindowListener = GameBoosterSmallWindowListener.this;
                        gameBoosterSmallWindowListener.f1208d = gameBoosterSmallWindowListener.f1207c;
                        GameBoosterSmallWindowListener.this.f1207c = str;
                        u.a.k(GameBoosterSmallWindowListener.this.f1205a).n(str);
                        try {
                            Thread.sleep(1000L);
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        g.J(GameBoosterSmallWindowListener.this.f1205a).y(10003, GameBoosterSmallWindowListener.this.f1208d);
                        g.J(GameBoosterSmallWindowListener.this.f1205a).y(10002, GameBoosterSmallWindowListener.this.f1207c);
                    }
                    int i3 = miuiFreeFormStackInfo.windowState;
                    if (GameBoosterSmallWindowListener.this.f1207c != null && i3 == 1 && GameBoosterSmallWindowListener.this.f1207c.equals("com.tencent.tmgp.sgame")) {
                        com.xiaomi.joyose.ui.a.l(GameBoosterSmallWindowListener.this.f1205a).n();
                    }
                } else if (i2 == 3 || i2 == 5) {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e3) {
                        v0.b.c(GameBoosterSmallWindowListener.f1203m, "Error when swe: " + e3);
                    }
                    GameBoosterSmallWindowListener gameBoosterSmallWindowListener2 = GameBoosterSmallWindowListener.this;
                    gameBoosterSmallWindowListener2.f1208d = gameBoosterSmallWindowListener2.f1207c;
                    GameBoosterSmallWindowListener.this.f1207c = null;
                }
                v0.b.a(GameBoosterSmallWindowListener.f1203m, "ACTION:" + i2 + " PRE: " + GameBoosterSmallWindowListener.this.f1208d + " CUR: " + GameBoosterSmallWindowListener.this.f1207c);
            }
        };
    }

    public static GameBoosterSmallWindowListener g(Context context) {
        if (f1204n == null) {
            f1204n = new GameBoosterSmallWindowListener(context, new Handler());
        }
        return f1204n;
    }

    public void h() {
        int i2 = this.f1212h;
        if (i2 == 2) {
            this.f1205a.getContentResolver().registerContentObserver(this.f1210f, true, this);
            this.f1205a.getContentResolver().registerContentObserver(this.f1211g, false, this);
        } else if (i2 == 3) {
            MiuiFreeFormManager.registerFreeformCallback(this.f1213i);
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z2) {
        onChange(z2, null);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z2, Uri uri) {
        Uri uri2 = this.f1210f;
        if (uri2 == null || !uri2.equals(uri)) {
            Uri uri3 = this.f1211g;
            if (uri3 == null || !uri3.equals(uri)) {
                return;
            }
            int i2 = -1;
            try {
                i2 = Settings.Secure.getInt(this.f1205a.getContentResolver(), "freeform_window_state");
            } catch (Settings.SettingNotFoundException e2) {
                e2.printStackTrace();
            }
            String str = this.f1207c;
            if (str != null && i2 == 1 && str.equals("com.tencent.tmgp.sgame")) {
                com.xiaomi.joyose.ui.a.l(this.f1205a).n();
                return;
            }
            return;
        }
        String string = Settings.Secure.getString(this.f1205a.getContentResolver(), "freeform_package_name");
        v0.b.a(f1203m, "GET SMALL SCREEN CHANGED: " + string);
        if (string == null) {
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e3) {
                v0.b.c(f1203m, "Error when swe: " + e3);
            }
            this.f1208d = this.f1207c;
            this.f1207c = null;
            g.J(this.f1205a).y(10003, this.f1208d);
        } else if (!string.equals(this.f1207c)) {
            this.f1208d = this.f1207c;
            this.f1207c = string;
            try {
                Thread.sleep(1000L);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            g.J(this.f1205a).y(10003, this.f1208d);
            g.J(this.f1205a).y(10002, this.f1207c);
        }
        v0.b.a(f1203m, "PRE: " + this.f1208d + " CUR: " + this.f1207c);
    }
}
