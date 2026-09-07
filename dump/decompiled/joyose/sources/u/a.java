package u;

import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.xiaomi.joyose.R;
import com.xiaomi.joyose.utils.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import p0.s;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f4161h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f4166b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f4168d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Uri f4160g = Uri.parse("content://com.xiaomi.Joyose.provider/game_supported_effects");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f4162i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static ArrayList<String> f4163j = new ArrayList<>(Arrays.asList("Origin;0;0", "NightGreen;1;0", "OldBrown;2;0", "KleinBlue;3;1", "BlackGold;4;1", "GoldAutumn;5;1", "WarmOrange;6;1", "CyberPunk;7;1", "WilderNess;8;1"));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static ArrayList<String> f4164k = new ArrayList<>(Arrays.asList("com.tencent.tmgp.pubgmhd", "com.tencent.tmgp.projectg", "com.tencent.tmgp.sgame", "com.tencent.tmgp.sgamece"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BroadcastReceiver f4165a = new C0045a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4169e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, d> f4170f = new HashMap(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f4167c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: u.a$a, reason: collision with other inner class name */
    class C0045a extends BroadcastReceiver {
        C0045a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !intent.getAction().equals("android.intent.action.LOCALE_CHANGED")) {
                return;
            }
            String language = Locale.getDefault().getLanguage();
            v0.b.a("GameVisualEffectController", "system language changed: " + Locale.getDefault().getCountry() + "-" + language);
            a.this.r();
        }
    }

    class b extends ContentObserver {
        b(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2, Uri uri) {
            super.onChange(z2, uri);
            if (uri == null || !a.f4160g.equals(uri) || z2) {
                return;
            }
            Cursor cursorQuery = a.this.f4166b.getContentResolver().query(a.f4160g, null, null, null, null);
            if (cursorQuery == null) {
                v0.b.a("GameVisualEffectController", "get cursor is null");
                return;
            }
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("package_name"));
                int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("current_id"));
                int i3 = cursorQuery.getInt(cursorQuery.getColumnIndex("current_strength"));
                int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex("vignetting_switch"));
                v0.b.a("GameVisualEffectController", string + " get curId: " + i2 + " curStrength: " + i3 + " curVignettingSwitch: " + i4);
                a.this.s(string, i2, i3, i4);
            }
            cursorQuery.close();
        }
    }

    class c extends ContentObserver {
        c(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2, Uri uri) {
            super.onChange(z2, uri);
            if (uri == null || !Settings.Secure.getUriFor("gb_boosting").equals(uri)) {
                return;
            }
            a aVar = a.this;
            aVar.f4169e = aVar.j();
            v0.b.a("GameVisualEffectController", "gameboosting changed: " + a.this.f4169e);
        }
    }

    class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f4174a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f4175b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f4176c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f4177d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f4178e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f4179f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f4180g = false;

        public d() {
        }
    }

    private a(Context context) {
        this.f4166b = context;
        o();
        p();
        r();
        f.a(this.f4166b, this.f4165a, new IntentFilter("android.intent.action.LOCALE_CHANGED"));
    }

    private String h(int i2) {
        switch (i2) {
            case 0:
                return this.f4166b.getString(R.string.gamebox_filter_name_original);
            case 1:
                return this.f4166b.getString(R.string.gamebox_filter_name_midnight_green);
            case 2:
                return this.f4166b.getString(R.string.gamebox_filter_name_vintage_brown);
            case 3:
                return this.f4166b.getString(R.string.gamebox_filter_name_klein_blue);
            case 4:
                return this.f4166b.getString(R.string.gamebox_filter_name_black_gold);
            case 5:
                return this.f4166b.getString(R.string.gamebox_filter_name_golden_autumn);
            case 6:
                return this.f4166b.getString(R.string.gamebox_filter_name_warn_orange);
            case 7:
                return this.f4166b.getString(R.string.gamebox_filter_name_cyberpunk);
            case 8:
                return this.f4166b.getString(R.string.gamebox_filter_name_wild_wind);
            default:
                return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int j() {
        return Settings.Secure.getInt(this.f4166b.getContentResolver(), "gb_boosting", 0);
    }

    public static a k(Context context) {
        if (f4161h == null) {
            synchronized (f4162i) {
                if (f4161h == null) {
                    f4161h = new a(context);
                }
            }
        }
        return f4161h;
    }

    private String l(int i2) {
        return "/vendor/odm/etc/game/effect/yulan" + i2 + ".png";
    }

    private void o() {
        this.f4166b.getContentResolver().registerContentObserver(f4160g, false, new b(this.f4167c));
    }

    private void p() {
        this.f4166b.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("gb_boosting"), false, new c(this.f4167c));
        this.f4169e = j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        for (int i2 = 0; i2 < f4163j.size(); i2++) {
            String[] strArrSplit = f4163j.get(i2).split(";");
            if (strArrSplit.length == 3) {
                int iIntValue = Integer.valueOf(strArrSplit[1].trim()).intValue();
                t(h(iIntValue), iIntValue, Integer.valueOf(strArrSplit[2].trim()).intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(String str, int i2, int i3, int i4) {
        d dVar = this.f4170f.get(str);
        if (dVar == null) {
            return;
        }
        if (dVar.f4175b != i2) {
            dVar.f4175b = i2;
            dVar.f4178e = true;
        }
        if (dVar.f4176c != i3) {
            dVar.f4176c = i3;
            dVar.f4178e = true;
        }
        if (dVar.f4177d != i4) {
            dVar.f4177d = i4;
            dVar.f4178e = true;
        }
        if (dVar.f4178e) {
            if (this.f4169e == 1) {
                s.w(this.f4166b).Y(str, dVar.f4175b, dVar.f4176c, dVar.f4177d, 0);
            }
            dVar.f4178e = false;
        }
    }

    private void t(String str, int i2, int i3) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("filter_name", str);
        contentValues.put("filter_id", Integer.valueOf(i2));
        contentValues.put("dynamic_strength", Integer.valueOf(i3));
        contentValues.put("preview_path", l(i2));
        Cursor cursorD = w0.a.d(this.f4166b, 1, i2);
        if (cursorD != null) {
            if (cursorD.moveToNext()) {
                w0.a.f(this.f4166b, 1, contentValues);
            } else {
                w0.a.c(this.f4166b, 1, contentValues);
            }
            cursorD.close();
        }
    }

    public int i(String str) {
        d dVar = this.f4170f.get(str);
        if (dVar != null) {
            return dVar.f4175b;
        }
        return 0;
    }

    public void m(String str) {
        d dVar;
        this.f4168d = str;
        this.f4169e = j();
        if (f4164k.contains(str) && (dVar = this.f4170f.get(this.f4168d)) != null && dVar.f4175b > 0) {
            if (this.f4169e != 1) {
                s.w(this.f4166b).Y(this.f4168d, 0, 0, 0, 0);
            } else if (!dVar.f4180g) {
                s.w(this.f4166b).Y(this.f4168d, dVar.f4175b, dVar.f4176c, dVar.f4177d, 3000);
            } else {
                dVar.f4180g = false;
                s.w(this.f4166b).Y(this.f4168d, dVar.f4175b, dVar.f4176c, dVar.f4177d, 10);
            }
        }
    }

    public void n(String str) {
        d dVar;
        if (f4164k.contains(str) && (dVar = this.f4170f.get(str)) != null) {
            dVar.f4180g = true;
            if (dVar.f4175b > 0) {
                s.w(this.f4166b).Y(str, 0, 0, 0, 0);
            }
        }
    }

    public void q(ArrayList<String> arrayList, JSONObject jSONObject) {
        if (f4164k.size() != 0) {
            for (String str : f4164k) {
                Iterator<String> it = arrayList.iterator();
                while (it.hasNext()) {
                    if (str.contains(it.next())) {
                        d dVar = this.f4170f.get(str);
                        if (dVar == null) {
                            dVar = new d();
                        }
                        String string = "";
                        try {
                            if (jSONObject.has("types")) {
                                string = jSONObject.getString("types");
                            }
                        } catch (Exception e2) {
                            v0.b.c("GameVisualEffectController", "setGameFilterConfig err: " + e2.getMessage());
                            e2.printStackTrace();
                        }
                        if (string.isEmpty()) {
                            dVar.f4179f = false;
                        } else {
                            dVar.f4179f = true;
                        }
                        dVar.f4174a = string;
                        this.f4170f.put(str, dVar);
                        if (dVar.f4179f) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("package_name", str);
                            contentValues.put("support_ids", dVar.f4174a);
                            Cursor cursorE = w0.a.e(this.f4166b, 2, str);
                            if (cursorE != null) {
                                if (cursorE.moveToNext()) {
                                    w0.a.f(this.f4166b, 2, contentValues);
                                } else {
                                    w0.a.c(this.f4166b, 2, contentValues);
                                }
                                cursorE.close();
                            }
                        } else {
                            w0.a.a(this.f4166b, 2, str);
                        }
                    }
                }
            }
        }
    }
}
