package com.xiaomi.joyose.enhance.novatek;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import c0.b0;
import com.xiaomi.joyose.enhance.IFrameMasterCallback;
import com.xiaomi.joyose.enhance.e;
import com.xiaomi.joyose.utils.j;
import com.xiaomi.joyose.utils.q;
import com.xiaomi.joyose.utils.t;
import com.xiaomi.joyose.utils.x;
import com.xiaomi.joyose.utils.z;
import j0.h;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import q.i;
import s.f;
import s.k;
import v.d;
import y0.g;

/* JADX INFO: loaded from: classes.dex */
public class NovaTekEnhanceContext extends IFrameMasterCallback.Stub implements e, u0.a, j0.a {
    public static final int FRAME_INSERT_STRATEGY = 1;
    public static final int FRAME_INSERT_WITH_SUPER_RESOLUTION_STRATEGY = 4;
    private static final int MSG_CONFIRM_GOTO_BYPASS = 1005;
    private static final int MSG_UPDATE_NT_THERMAL = 1003;
    private static final int MSG_UPDATE_POWER_SAVE = 1001;
    private static final int MSG_UPDATE_SCENE_ID = 1006;
    private static final int MSG_UPDATE_TARGET_FPS_CHANGE = 1002;
    private static final int MSG_UPDATE_TEMP = 1000;
    private static final int MSG_UPDATE_TEMP_PLUS = 1004;
    private static final String NT_THERMAL_LIMIT_SWITCH = "x7_thermal_limit_switch";
    private static final String POWER_SAVE_MODE_OPEN = "POWER_SAVE_MODE_OPEN";
    public static final String PREF_KEY_ENHANCE_STATUS = "novatek_enhance_status_";
    private static final String PREF_KEY_SWITCH_PREFIX = "novatek_switch_";
    private static final int REASON_ENHANCE_ON = 512;
    private static final int REASON_ENHANCE_STATUS = 1024;
    private static final int REASON_FOREGROUND_CHANGED = 1;
    private static final int REASON_HIGH_TEMP = 32;
    private static final int REASON_NT_SENSOR = 128;
    private static final int REASON_POLICY = 2;
    private static final int REASON_POWER_SAVE = 64;
    private static final int REASON_RETRY_STOP = 16;
    private static final int REASON_SCENARIO_CHANGED = 8;
    private static final int REASON_STRATEGY_CHANGED = 4;
    private static final int REASON_TARGET_FPS = 256;
    public static final int SELF_PROCESS_STRATEGY = 3;
    public static final int SUPER_RESOLUTION_STRATEGY = 2;
    private static final String TAG = "SmartPhoneTag_" + NovaTekEnhanceContext.class.getSimpleName();
    private static NovaTekEnhanceContext sInstance;
    private boolean isNovaTekThermalLimit;
    private boolean isPowerSaveMode;
    private final Context mContext;
    private q.b mCurrentBean;
    private final Handler mHandler;
    private float mLastThresholdTemp;
    private final b0 mModule;
    private a mNovaTekThermalObserver;
    private b mPowerSaveObserver;
    private ConcurrentLinkedDeque<Message> mReTryList;
    private String mRealEnhancePackageName;
    private r.b sActuator;
    private boolean isHighTemp = false;
    private int mFailTryCount = 0;
    private int mPolicy = 0;
    private boolean mIsPolicyRunning = false;
    private boolean mGameTurboUIV2 = false;
    private String mForegroundPackageName = "";

    class a extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1099a;

        public a(Context context) {
            super(new Handler(Looper.getMainLooper()));
            this.f1099a = context;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2) {
            super.onChange(z2);
            NovaTekEnhanceContext.this.isNovaTekThermalLimit = Settings.Global.getInt(this.f1099a.getContentResolver(), NovaTekEnhanceContext.NT_THERMAL_LIMIT_SWITCH, 0) != 0;
            v0.b.a(NovaTekEnhanceContext.TAG, "isNovaTekThermalLimit: " + NovaTekEnhanceContext.this.isNovaTekThermalLimit);
            if (NovaTekEnhanceContext.this.mHandler != null) {
                NovaTekEnhanceContext.this.mHandler.obtainMessage(NovaTekEnhanceContext.MSG_UPDATE_NT_THERMAL, NovaTekEnhanceContext.this.mForegroundPackageName).sendToTarget();
            }
        }
    }

    class b extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1101a;

        public b(Context context) {
            super(new Handler(Looper.getMainLooper()));
            this.f1101a = context;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2) {
            super.onChange(z2);
            NovaTekEnhanceContext.this.isPowerSaveMode = Settings.System.getInt(this.f1101a.getContentResolver(), NovaTekEnhanceContext.POWER_SAVE_MODE_OPEN, 0) != 0;
            v0.b.a(NovaTekEnhanceContext.TAG, "PowerSaveMode: " + NovaTekEnhanceContext.this.isPowerSaveMode);
            if (NovaTekEnhanceContext.this.mHandler != null) {
                NovaTekEnhanceContext.this.mHandler.sendMessageDelayed(NovaTekEnhanceContext.this.mHandler.obtainMessage(NovaTekEnhanceContext.MSG_UPDATE_POWER_SAVE, NovaTekEnhanceContext.this.mForegroundPackageName), 200L);
            }
        }
    }

    class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int iJ;
            float[] fArrH;
            float[] fArrG;
            if (message.what == NovaTekEnhanceContext.MSG_CONFIRM_GOTO_BYPASS) {
                v0.b.a(NovaTekEnhanceContext.TAG, "double check goto bypass");
                i.l(NovaTekEnhanceContext.this.mContext);
                return;
            }
            String str = (String) message.obj;
            if (NovaTekEnhanceContext.this.mCurrentBean == null || !NovaTekEnhanceContext.this.mForegroundPackageName.equals(str)) {
                return;
            }
            int iD = 0;
            switch (message.what) {
                case NovaTekEnhanceContext.MSG_UPDATE_POWER_SAVE /* 1001 */:
                    if (NovaTekEnhanceContext.this.isPowerSaveMode) {
                        v0.b.a(NovaTekEnhanceContext.TAG, str + "power save mode is enable");
                        v0.b.f(NovaTekEnhanceContext.TAG, str + "power save mode is enable");
                        NovaTekEnhanceContext novaTekEnhanceContext = NovaTekEnhanceContext.this;
                        novaTekEnhanceContext.stopEnhance(novaTekEnhanceContext.mCurrentBean, str, true, NovaTekEnhanceContext.REASON_POWER_SAVE);
                        return;
                    }
                    v0.b.a(NovaTekEnhanceContext.TAG, str + " power save mode is disable");
                    v0.b.f(NovaTekEnhanceContext.TAG, str + " power save mode is disable");
                    NovaTekEnhanceContext novaTekEnhanceContext2 = NovaTekEnhanceContext.this;
                    novaTekEnhanceContext2.doEnhance(novaTekEnhanceContext2.mCurrentBean, str, NovaTekEnhanceContext.REASON_POWER_SAVE);
                    return;
                case NovaTekEnhanceContext.MSG_UPDATE_TARGET_FPS_CHANGE /* 1002 */:
                    if (!NovaTekEnhanceContext.this.isEnhanceOn(str) && NovaTekEnhanceContext.this.mPolicy == 0) {
                        return;
                    }
                    int i2 = message.arg1;
                    q.b bVarG = i.g(NovaTekEnhanceContext.this.mContext, str, NovaTekEnhanceContext.this.mCurrentBean);
                    if (NovaTekEnhanceContext.this.mCurrentBean.f() instanceof f) {
                        iD = bVarG.c();
                    } else if (NovaTekEnhanceContext.this.mCurrentBean.f() instanceof s.c) {
                        iD = bVarG.d();
                    }
                    if (iD <= i2) {
                        v0.b.a(NovaTekEnhanceContext.TAG, str + "fps meets the requirements");
                        v0.b.f(NovaTekEnhanceContext.TAG, str + "fps meets the requirements");
                        NovaTekEnhanceContext novaTekEnhanceContext3 = NovaTekEnhanceContext.this;
                        novaTekEnhanceContext3.doEnhance(novaTekEnhanceContext3.mCurrentBean, str, NovaTekEnhanceContext.REASON_TARGET_FPS);
                    } else {
                        v0.b.a(NovaTekEnhanceContext.TAG, str + "fps does not meet the requirements");
                        v0.b.f(NovaTekEnhanceContext.TAG, str + "fps does not meet the requirements");
                        NovaTekEnhanceContext novaTekEnhanceContext4 = NovaTekEnhanceContext.this;
                        novaTekEnhanceContext4.stopEnhance(novaTekEnhanceContext4.mCurrentBean, str, true, NovaTekEnhanceContext.REASON_TARGET_FPS);
                    }
                    break;
                case NovaTekEnhanceContext.MSG_UPDATE_NT_THERMAL /* 1003 */:
                    if (NovaTekEnhanceContext.this.isNovaTekThermalLimit) {
                        v0.b.a(NovaTekEnhanceContext.TAG, str + " nt thermal is too high");
                        v0.b.f(NovaTekEnhanceContext.TAG, str + " nt thermal is too high");
                        NovaTekEnhanceContext novaTekEnhanceContext5 = NovaTekEnhanceContext.this;
                        novaTekEnhanceContext5.stopEnhance(novaTekEnhanceContext5.mCurrentBean, str, true, NovaTekEnhanceContext.REASON_NT_SENSOR);
                        return;
                    }
                    v0.b.a(NovaTekEnhanceContext.TAG, str + " nt thermal is normal");
                    v0.b.f(NovaTekEnhanceContext.TAG, str + " nt thermal is normal");
                    NovaTekEnhanceContext novaTekEnhanceContext6 = NovaTekEnhanceContext.this;
                    novaTekEnhanceContext6.doEnhance(novaTekEnhanceContext6.mCurrentBean, str, NovaTekEnhanceContext.REASON_NT_SENSOR);
                    return;
                case NovaTekEnhanceContext.MSG_UPDATE_TEMP_PLUS /* 1004 */:
                    String strQ = z.p(NovaTekEnhanceContext.this.mContext).q();
                    q.a aVarA = NovaTekEnhanceContext.this.mCurrentBean.a(NovaTekEnhanceContext.this.getEnhanceStatusWithPolicy(str));
                    if ("TGAME".equals(strQ)) {
                        fArrH = aVarA.n();
                        fArrG = aVarA.m();
                    } else if (!"MGAME".equals(strQ)) {
                        v0.b.c(NovaTekEnhanceContext.TAG, "unknown mode! enhance return!");
                        return;
                    } else {
                        fArrH = aVarA.h();
                        fArrG = aVarA.g();
                    }
                    boolean[] zArrF = aVarA.f();
                    if (zArrF == null) {
                        v0.b.c(NovaTekEnhanceContext.TAG, "highTempStatus is null");
                        NovaTekEnhanceContext.this.mHandler.sendMessageDelayed(NovaTekEnhanceContext.this.mHandler.obtainMessage(NovaTekEnhanceContext.MSG_UPDATE_TEMP_PLUS, str), 10000L);
                        return;
                    }
                    float fC = q.c(NovaTekEnhanceContext.this.mContext);
                    if (i.f3895e == 1 && !NovaTekEnhanceContext.this.mGameTurboUIV2 && "MGAME".equals(strQ)) {
                        fC = Float.MAX_VALUE;
                    }
                    int iK = aVarA.k();
                    for (int i3 = iK - 1; i3 >= 0; i3--) {
                        if (fC >= fArrH[i3]) {
                            if (!zArrF[i3] || !NovaTekEnhanceContext.this.isHighTemp) {
                                zArrF[i3] = true;
                                int iD2 = aVarA.d();
                                int i4 = i3 + 1;
                                aVarA.o(i4);
                                NovaTekEnhanceContext.this.mLastThresholdTemp = fArrH[i3];
                                if (i4 >= iK) {
                                    NovaTekEnhanceContext.this.isHighTemp = true;
                                    Arrays.fill(zArrF, true);
                                    v0.b.a(NovaTekEnhanceContext.TAG, str + " temperature is too high, stop enhance way");
                                    v0.b.f(NovaTekEnhanceContext.TAG, str + " temperature is too high, stop enhance way");
                                    NovaTekEnhanceContext novaTekEnhanceContext7 = NovaTekEnhanceContext.this;
                                    novaTekEnhanceContext7.stopEnhance(novaTekEnhanceContext7.mCurrentBean, str, true, NovaTekEnhanceContext.REASON_HIGH_TEMP);
                                } else if (iD2 != i4 || NovaTekEnhanceContext.this.mCurrentBean.e() == 0) {
                                    NovaTekEnhanceContext.this.isHighTemp = false;
                                    v0.b.a(NovaTekEnhanceContext.TAG, str + " temperature is high, tranform from " + iD2 + " to " + i4);
                                    v0.b.f(NovaTekEnhanceContext.TAG, str + " temperature is high, tranform from " + iD2 + " to " + i4);
                                    NovaTekEnhanceContext novaTekEnhanceContext8 = NovaTekEnhanceContext.this;
                                    novaTekEnhanceContext8.doEnhance(novaTekEnhanceContext8.mCurrentBean, str, NovaTekEnhanceContext.REASON_HIGH_TEMP);
                                }
                                v0.b.a(NovaTekEnhanceContext.TAG, "MSG_UPDATE_TEMP_PLUS " + fC + " " + strQ + " " + NovaTekEnhanceContext.this.mLastThresholdTemp + " " + Arrays.toString(aVarA.f()));
                                NovaTekEnhanceContext.this.mHandler.sendMessageDelayed(NovaTekEnhanceContext.this.mHandler.obtainMessage(NovaTekEnhanceContext.MSG_UPDATE_TEMP_PLUS, str), 10000L);
                                return;
                            }
                        } else {
                            if ((fC <= fArrG[i3] || NovaTekEnhanceContext.this.mLastThresholdTemp < fArrH[i3]) && (zArrF[i3] || NovaTekEnhanceContext.this.isHighTemp)) {
                                zArrF[i3] = false;
                                NovaTekEnhanceContext.this.isHighTemp = false;
                                int iD3 = aVarA.d();
                                if (iD3 <= i3) {
                                    v0.b.a(NovaTekEnhanceContext.TAG, str + " abnormal transform from " + iD3 + " to " + i3 + ", not to reset");
                                    v0.b.f(NovaTekEnhanceContext.TAG, str + " abnormal transform from " + iD3 + " to " + i3 + ", not to reset");
                                    NovaTekEnhanceContext novaTekEnhanceContext9 = NovaTekEnhanceContext.this;
                                    novaTekEnhanceContext9.doEnhance(novaTekEnhanceContext9.mCurrentBean, str, NovaTekEnhanceContext.REASON_HIGH_TEMP);
                                } else {
                                    aVarA.o(i3);
                                    v0.b.a(NovaTekEnhanceContext.TAG, str + " temperature is normal, tranform from " + iD3 + " to " + i3);
                                    v0.b.f(NovaTekEnhanceContext.TAG, str + " temperature is normal, tranform from " + iD3 + " to " + i3);
                                    NovaTekEnhanceContext novaTekEnhanceContext10 = NovaTekEnhanceContext.this;
                                    novaTekEnhanceContext10.doEnhance(novaTekEnhanceContext10.mCurrentBean, str, NovaTekEnhanceContext.REASON_HIGH_TEMP);
                                }
                                v0.b.a(NovaTekEnhanceContext.TAG, "MSG_UPDATE_TEMP_PLUS " + fC + " " + strQ + " " + NovaTekEnhanceContext.this.mLastThresholdTemp + " " + Arrays.toString(aVarA.f()));
                                NovaTekEnhanceContext.this.mHandler.sendMessageDelayed(NovaTekEnhanceContext.this.mHandler.obtainMessage(NovaTekEnhanceContext.MSG_UPDATE_TEMP_PLUS, str), 10000L);
                                return;
                            }
                        }
                    }
                    v0.b.a(NovaTekEnhanceContext.TAG, "MSG_UPDATE_TEMP_PLUS " + fC + " " + strQ + " " + NovaTekEnhanceContext.this.mLastThresholdTemp + " " + Arrays.toString(aVarA.f()));
                    NovaTekEnhanceContext.this.mHandler.sendMessageDelayed(NovaTekEnhanceContext.this.mHandler.obtainMessage(NovaTekEnhanceContext.MSG_UPDATE_TEMP_PLUS, str), 10000L);
                    return;
                case NovaTekEnhanceContext.MSG_CONFIRM_GOTO_BYPASS /* 1005 */:
                default:
                    v0.b.d(NovaTekEnhanceContext.TAG, "unknown what");
                    return;
                case NovaTekEnhanceContext.MSG_UPDATE_SCENE_ID /* 1006 */:
                    break;
            }
            if (!(NovaTekEnhanceContext.this.mCurrentBean.f() instanceof k) || NovaTekEnhanceContext.this.isHighTemp || NovaTekEnhanceContext.this.isPowerSaveMode || NovaTekEnhanceContext.this.isNovaTekThermalLimit || com.xiaomi.joyose.utils.i.d(NovaTekEnhanceContext.this.mContext) == (iJ = i.j(NovaTekEnhanceContext.this.mContext, str))) {
                return;
            }
            v0.b.a(NovaTekEnhanceContext.TAG, str + " sr targetfps change, need to set refreshrate " + iJ);
            v0.b.f(NovaTekEnhanceContext.TAG, str + " sr targetfps change, need to set refreshrate " + iJ);
            i.r(NovaTekEnhanceContext.this.mContext, str, i.d(NovaTekEnhanceContext.this.mContext, str, NovaTekEnhanceContext.this.mCurrentBean.a(2).i(), iJ), iJ);
        }
    }

    private NovaTekEnhanceContext(Context context) {
        this.mContext = context;
        this.mModule = b0.r2(context);
        HandlerThread handlerThread = new HandlerThread(TAG);
        handlerThread.start();
        c cVar = new c(handlerThread.getLooper());
        this.mHandler = cVar;
        if (i.f3895e != 2) {
            this.sActuator = r.c.f(context);
            return;
        }
        this.sActuator = r.a.f(context);
        h.PLAYING.f(this);
        this.mReTryList = new ConcurrentLinkedDeque<>();
        cVar.post(new Runnable() { // from class: q.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f3881a.lambda$new$0();
            }
        });
        d.u(context);
        o.d.g(context).o();
    }

    private synchronized void changeEnhanceStrategy(q.b bVar, com.xiaomi.joyose.enhance.f fVar, String str, int i2) {
        if (bVar != null) {
            if (bVar.f() != fVar) {
                int i3 = i2 | 4;
                stopEnhance(bVar, str, fVar == null, i3);
                bVar.m(fVar);
                bVar.j(i.e(this.mContext, str));
                doEnhance(bVar, str, i3);
            }
        }
    }

    private int checkCmd(String str) throws Throwable {
        if (!isEnhanceOn(this.mRealEnhancePackageName) && this.mPolicy == 0) {
            v0.b.a(TAG, "enhance off, not to retry " + this.mRealEnhancePackageName);
            return -1;
        }
        q.b bVarE2 = this.mModule.E2(this.mRealEnhancePackageName);
        if (this.mRealEnhancePackageName == null || bVarE2 == null) {
            v0.b.a(TAG, "package abnormal " + this.mRealEnhancePackageName);
            return -1;
        }
        s.h hVar = (s.h) bVarE2.f();
        int iA = hVar == null ? 0 : hVar.a();
        q.a aVarI = i.i(this.mContext, this.mRealEnhancePackageName, bVarE2, iA);
        if (!TextUtils.isEmpty(str) && str.equals(aVarI.i())) {
            return aVarI.l();
        }
        v0.b.a(TAG, "params has been changed, dont to send cmd again, " + iA + " " + str + " " + aVarI.i() + " " + this.mRealEnhancePackageName);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void doEnhance(q.b bVar, String str, int i2) {
        v0.b.d(TAG, "doEnhance " + str + " " + i2);
        if (bVar != null && ((isEnhanceOn(str) || this.mPolicy != 0) && bVar.f() != null && !this.isHighTemp && !this.isPowerSaveMode && !this.isNovaTekThermalLimit)) {
            bVar.f().c(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getEnhanceStatusWithPolicy(String str) {
        if (this.mPolicy == 0) {
            return getEnhanceStatus(str);
        }
        s.h hVar = (s.h) this.mCurrentBean.f();
        if (hVar == null) {
            return 0;
        }
        return hVar.a();
    }

    public static NovaTekEnhanceContext getInstance(Context context) {
        if (sInstance == null) {
            synchronized (NovaTekEnhanceContext.class) {
                if (sInstance == null) {
                    sInstance = new NovaTekEnhanceContext(context);
                }
            }
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$frameMasterInfoChanged$1() {
        stopEnhance(this.mModule.E2(this.mRealEnhancePackageName), this.mRealEnhancePackageName, true, 16);
        i.l(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$frameMasterInfoChanged$2() {
        String str;
        int iCheckCmd;
        Message messagePollFirst = this.mReTryList.pollFirst();
        if (messagePollFirst != null && (iCheckCmd = checkCmd((str = (String) messagePollFirst.obj))) >= 0) {
            String str2 = TAG;
            v0.b.d(str2, "frameMaster redo cmd " + this.mRealEnhancePackageName);
            v0.b.f(str2, "frameMaster redo cmd " + this.mRealEnhancePackageName);
            i.r(this.mContext, this.mRealEnhancePackageName, str, iCheckCmd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        com.xiaomi.joyose.enhance.c.e().g(this);
    }

    private void registerObserverAndStart() {
        if (this.mPowerSaveObserver == null) {
            this.mPowerSaveObserver = new b(this.mContext);
        }
        if (this.mNovaTekThermalObserver == null) {
            this.mNovaTekThermalObserver = new a(this.mContext);
        }
        this.isPowerSaveMode = Settings.System.getInt(this.mContext.getContentResolver(), POWER_SAVE_MODE_OPEN, 0) != 0;
        this.mContext.getContentResolver().registerContentObserver(Settings.System.getUriFor(POWER_SAVE_MODE_OPEN), true, this.mPowerSaveObserver);
        this.isNovaTekThermalLimit = Settings.Global.getInt(this.mContext.getContentResolver(), NT_THERMAL_LIMIT_SWITCH, 0) != 0;
        this.mContext.getContentResolver().registerContentObserver(Settings.Global.getUriFor(NT_THERMAL_LIMIT_SWITCH), true, this.mNovaTekThermalObserver);
        if (this.mHandler.hasMessages(MSG_UPDATE_TEMP_PLUS)) {
            return;
        }
        Message messageObtainMessage = this.mHandler.obtainMessage(MSG_UPDATE_TEMP_PLUS, this.mForegroundPackageName);
        if (i.f3895e == 1) {
            this.mHandler.sendMessage(messageObtainMessage);
        } else {
            this.mHandler.sendMessageDelayed(messageObtainMessage, 200L);
        }
    }

    private void setObserverByPolicy(com.xiaomi.joyose.enhance.f fVar) {
        if (fVar == null) {
            unregisterObserverAndStop();
        } else if (this.mPowerSaveObserver == null) {
            registerObserverAndStart();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void stopEnhance(q.b bVar, String str, boolean z2, int i2) {
        v0.b.d(TAG, "stopEnhance " + str + " " + i2);
        if (bVar != null && bVar.f() != null) {
            bVar.k(z2);
            bVar.f().b(str);
        }
    }

    private void unregisterObserverAndStop() {
        if (i.f3895e > 1) {
            this.mFailTryCount = 0;
            this.mReTryList.clear();
        }
        if (this.mPowerSaveObserver != null) {
            this.mContext.getContentResolver().unregisterContentObserver(this.mPowerSaveObserver);
            this.mPowerSaveObserver = null;
        }
        if (this.mNovaTekThermalObserver != null) {
            this.mContext.getContentResolver().unregisterContentObserver(this.mNovaTekThermalObserver);
            this.mNovaTekThermalObserver = null;
        }
        if (this.mHandler.hasMessages(MSG_UPDATE_TEMP_PLUS)) {
            this.mHandler.removeMessages(MSG_UPDATE_TEMP_PLUS);
        }
        if (this.mHandler.hasMessages(MSG_UPDATE_POWER_SAVE)) {
            this.mHandler.removeMessages(MSG_UPDATE_POWER_SAVE);
        }
        if (this.mHandler.hasMessages(MSG_UPDATE_NT_THERMAL)) {
            this.mHandler.removeMessages(MSG_UPDATE_NT_THERMAL);
        }
        if (this.mHandler.hasMessages(MSG_UPDATE_TARGET_FPS_CHANGE)) {
            this.mHandler.removeMessages(MSG_UPDATE_TARGET_FPS_CHANGE);
        }
        if (this.mHandler.hasMessages(MSG_UPDATE_SCENE_ID)) {
            this.mHandler.removeMessages(MSG_UPDATE_SCENE_ID);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean checkIfSupportFrameInsert(String str) {
        return this.mModule.E2(str) != null;
    }

    @Override // android.os.Binder, com.xiaomi.joyose.enhance.e
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("===================dump EnhanceContext start======================");
        if (v0.b.e()) {
            for (Map.Entry<String, q.b> entry : this.mModule.F2().entrySet()) {
                printWriter.println(entry.getKey() + " " + entry.getValue().toString());
            }
        }
        printWriter.println(this.isHighTemp + " " + this.isPowerSaveMode + " " + this.isNovaTekThermalLimit + " " + this.mModule.F2().size() + " " + q.c(this.mContext) + " " + z.p(this.mContext).q());
        printWriter.println("===================dump EnhanceContext end======================");
    }

    @Override // com.xiaomi.joyose.enhance.IFrameMasterCallback
    public void frameMasterInfoChanged(int i2, int i3, int i4, String str) {
        String str2 = TAG;
        v0.b.a(str2, "frameMasterInfoChanged: " + i2 + " " + i3 + " " + i4 + " " + str);
        if (i2 == 6 || i2 == 7) {
            if (i4 != 3) {
                v0.b.a(str2, "current case is not game caused, not to do");
                return;
            }
            if (this.mFailTryCount < 1) {
                if (checkCmd(str) < 0) {
                    return;
                }
                this.mFailTryCount++;
                Message messageObtainMessage = this.mHandler.obtainMessage();
                messageObtainMessage.obj = str;
                this.mReTryList.addLast(messageObtainMessage);
                this.mHandler.postDelayed(new Runnable() { // from class: q.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f3883a.lambda$frameMasterInfoChanged$2();
                    }
                }, 1000L);
                return;
            }
            v0.b.c(str2, "error try too much, need to stop all directly " + this.mRealEnhancePackageName);
            v0.b.f(str2, "error try too much, need to stop all directly " + this.mRealEnhancePackageName);
            this.mHandler.postDelayed(new Runnable() { // from class: q.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3882a.lambda$frameMasterInfoChanged$1();
                }
            }, 1000L);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceActionKeyIndex(String str) {
        q.b bVarE2;
        if ((!isEnhanceOn(str) && this.mPolicy == 0) || this.isHighTemp || this.isPowerSaveMode || this.isNovaTekThermalLimit || (bVarE2 = this.mModule.E2(str)) == null || bVarE2.e() == 0) {
            return 0;
        }
        return bVarE2.e();
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceDynamicFps(String str) {
        q.b bVarE2;
        if ((!isEnhanceOn(str) && this.mPolicy == 0) || (bVarE2 = this.mModule.E2(str)) == null) {
            return -1;
        }
        q.b bVarG = i.g(this.mContext, str, bVarE2);
        int iE = bVarE2.e();
        if (iE == 1) {
            return bVarG.c();
        }
        if (iE != 4) {
            return 0;
        }
        return bVarG.d();
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceStatus(String str) {
        return this.sActuator.e(str);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int getEnhanceStatusByPolicy(String str) {
        if (this.mPolicy == 0) {
            return 0;
        }
        com.xiaomi.joyose.enhance.f fVarB = o.d.g(this.mContext).b(str, this.mPolicy);
        if (fVarB instanceof s.h) {
            return ((s.h) fVarB).a();
        }
        return 0;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int[] getPictureEnhanceSupportType(String str) {
        return this.mModule.E2(str) == null ? new int[2] : new int[]{1, 2};
    }

    public int getPolicy() {
        return this.mPolicy;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isContainsFrameInsert(String str) {
        return false;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isEnhanceOn(String str) {
        return x.b(this.mContext, PREF_KEY_SWITCH_PREFIX + str, false);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isFrameInsertWorking(String str) throws Throwable {
        q.b bVarE2 = this.mModule.E2(str);
        if (bVarE2 == null) {
            return false;
        }
        int iE = bVarE2.e();
        if (this.isHighTemp || this.isPowerSaveMode || this.isNovaTekThermalLimit) {
            return false;
        }
        if (isEnhanceOn(str) || this.mPolicy != 0) {
            return iE == 1 || iE == 4;
        }
        return false;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public int isSupportEnhance(String str) throws Throwable {
        if (t.a() != g.f4287b) {
            v0.b.d(TAG, "current user is not owner, return");
            return 0;
        }
        q.b bVarE2 = this.mModule.E2(str);
        if (bVarE2 == null) {
            return 0;
        }
        if (this.isPowerSaveMode || this.isHighTemp || this.isNovaTekThermalLimit) {
            return 1;
        }
        return bVarE2.g();
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isSupportPerformancePolicy(String str) {
        return i.f3895e > 1;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public boolean isSupportSuperResolutionWithFrameInsert(String str) {
        return i.f3895e > 1;
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void notifyCGame(boolean z2) {
        v0.b.a(TAG, "notifyCGame none");
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void notifyPackageChange(String str, String str2) throws Throwable {
        this.mForegroundPackageName = str;
        if (TextUtils.isEmpty(str) || !str.equals(str2)) {
            if (this.mModule.E2(str2) != null) {
                unregisterObserverAndStop();
                stopEnhance(this.mCurrentBean, str2, true, 1);
                com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.mContext).V(this);
                if (this.mModule.G2() >= 0) {
                    this.mHandler.sendEmptyMessageDelayed(MSG_CONFIRM_GOTO_BYPASS, this.mModule.G2());
                }
            }
            this.mModule.J4();
            if (this.mModule.E2(str) != null) {
                j.l("/data/system/mcd/fi", new String[]{str}, false);
                this.mCurrentBean = this.mModule.E2(str);
                com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.mContext).J(this);
                this.mHandler.removeMessages(MSG_CONFIRM_GOTO_BYPASS);
                if (this.mIsPolicyRunning) {
                    v0.b.d(TAG, "policy is running, redo");
                    setPerformancePolicy(str, this.mPolicy);
                } else if (isEnhanceOn(str)) {
                    v0.b.d(TAG, "enhance is on, redo");
                    com.xiaomi.joyose.enhance.f fVarB = this.sActuator.b(str);
                    if (fVarB != null) {
                        changeEnhanceStrategy(this.mCurrentBean, fVarB, str, 1);
                    }
                    registerObserverAndStart();
                    doEnhance(this.mCurrentBean, str, 1);
                }
            }
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onGameInSmallWindow(String str, int i2) {
    }

    @Override // j0.a
    public void onScenarioChanged(String str, boolean z2) {
        doEnhance(this.mModule.E2(this.mForegroundPackageName), this.mForegroundPackageName, 8);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void onTGPAParamsUpdate(String str, Object obj) {
        if ("sceneId".equals(str) && this.mModule.D3().contains(this.mForegroundPackageName)) {
            if (this.mHandler.hasMessages(MSG_UPDATE_SCENE_ID)) {
                this.mHandler.removeMessages(MSG_UPDATE_SCENE_ID);
            }
            this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(MSG_UPDATE_SCENE_ID, this.mForegroundPackageName), 500L);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void screenOff(String str) {
        v0.b.a(TAG, "screenOff none");
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void screenOn(String str) {
        v0.b.a(TAG, "screenOn none");
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setEnhanceOn(String str, boolean z2) throws Throwable {
        q.b bVarE2 = this.mModule.E2(str);
        if (bVarE2 == null) {
            return;
        }
        x.n(this.mContext, PREF_KEY_SWITCH_PREFIX + str, z2);
        synchronized (NovaTekEnhanceContext.class) {
            if (this.mPolicy != 0) {
                return;
            }
            if (z2) {
                registerObserverAndStart();
                setEnhanceStatus(str, getEnhanceStatus(str));
            } else {
                unregisterObserverAndStop();
                changeEnhanceStrategy(bVarE2, null, str, REASON_ENHANCE_ON);
            }
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setEnhanceStatus(String str, int i2) throws Throwable {
        com.xiaomi.joyose.enhance.f enhanceStatus;
        q.b bVarE2 = this.mModule.E2(str);
        if (bVarE2 == null || (enhanceStatus = this.sActuator.setEnhanceStatus(str, i2)) == null) {
            return;
        }
        changeEnhanceStrategy(bVarE2, enhanceStatus, str, REASON_ENHANCE_STATUS);
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void setPerformancePolicy(String str, int i2) throws Throwable {
        com.xiaomi.joyose.enhance.f fVarB;
        if (!this.mGameTurboUIV2) {
            this.mGameTurboUIV2 = true;
        }
        q.f.d().f(str, i2);
        synchronized (NovaTekEnhanceContext.class) {
            this.mIsPolicyRunning = i2 != -1;
            if (i2 != -1) {
                this.mPolicy = i2;
                this.mHandler.removeMessages(MSG_CONFIRM_GOTO_BYPASS);
            }
        }
        q.b bVarE2 = this.mModule.E2(str);
        if (bVarE2 == null) {
            v0.b.c(TAG, "fatal error, bean is null");
            return;
        }
        if (i2 == -1) {
            unregisterObserverAndStop();
            changeEnhanceStrategy(bVarE2, null, str, 3);
            return;
        }
        if (i2 == 0) {
            fVarB = isEnhanceOn(str) ? this.sActuator.b(str) : null;
        } else {
            if (i2 != 1 && i2 != 2) {
                v0.b.a(TAG, "unknown policy " + i2);
                return;
            }
            fVarB = o.d.g(this.mContext).b(str, i2);
        }
        setObserverByPolicy(fVarB);
        if (bVarE2.f() == fVarB) {
            v0.b.a(TAG, "enter policy " + i2 + ", strategy is the same, just redo then to switch diff policy");
            doEnhance(bVarE2, str, 2);
            return;
        }
        v0.b.a(TAG, "enter policy " + i2 + ", will stop first then do");
        changeEnhanceStrategy(bVarE2, fVarB, str, 2);
    }

    public void setPolicy(int i2) {
        this.mPolicy = i2;
    }

    public void setRealEnhancePackageName(String str) {
        this.mRealEnhancePackageName = str;
    }

    @Override // u0.a
    public void sharedPreferencesUpdate(SharedPreferences sharedPreferences, String str) {
        if (this.mForegroundPackageName == null) {
            return;
        }
        if (!str.equals("CALCULATE_TARGET_FPS_" + this.mForegroundPackageName)) {
            if (!str.equals("TARGET_FPS_" + this.mForegroundPackageName)) {
                return;
            }
        }
        if (this.mModule.E2(this.mForegroundPackageName) == null) {
            return;
        }
        int iB = q.b(this.mContext, this.mForegroundPackageName);
        if (this.mHandler != null) {
            Message message = new Message();
            message.what = MSG_UPDATE_TARGET_FPS_CHANGE;
            message.obj = this.mForegroundPackageName;
            message.arg1 = iB;
            this.mHandler.sendMessage(message);
        }
    }

    @Override // com.xiaomi.joyose.enhance.e
    public void updateThermalConfig(String str) {
    }
}
