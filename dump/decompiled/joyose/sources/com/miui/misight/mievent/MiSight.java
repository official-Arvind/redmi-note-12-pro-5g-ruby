package com.miui.misight.mievent;

import android.util.Log;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public class MiSight {
    static {
        System.loadLibrary("mievent");
    }

    public static MiEvent constructEvent(int i2, Object... objArr) {
        Log.d("MiSightSdkMiSight:", " constructEvent id=" + i2);
        MiEvent miEvent = new MiEvent(i2);
        for (int i3 = 0; i3 < objArr.length; i3 += 2) {
            constructEventParam(miEvent, (String) objArr[i3], objArr[i3 + 1]);
        }
        return miEvent;
    }

    private static void constructEventParam(MiEvent miEvent, String str, Object obj) {
        if (obj instanceof Short) {
            miEvent.addShort(str, ((Short) obj).shortValue());
            return;
        }
        if (obj instanceof Integer) {
            miEvent.addInt(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            miEvent.addLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Float) {
            miEvent.addFloat(str, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Boolean) {
            miEvent.addBool(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof String) {
            miEvent.addStr(str, (String) obj);
            return;
        }
        if (obj instanceof String[]) {
            miEvent.addStrArray(str, (String[]) obj);
            return;
        }
        if (obj instanceof int[]) {
            miEvent.addIntArray(str, (int[]) obj);
            return;
        }
        if (obj instanceof short[]) {
            miEvent.addShortArray(str, (short[]) obj);
            return;
        }
        if (obj instanceof long[]) {
            miEvent.addLongArray(str, (long[]) obj);
            return;
        }
        if (obj instanceof float[]) {
            miEvent.addFloatArray(str, (float[]) obj);
            return;
        }
        if (obj instanceof boolean[]) {
            miEvent.addBoolArray(str, (boolean[]) obj);
        } else if (obj instanceof MiEvent) {
            miEvent.addMiEvent(str, (MiEvent) obj);
        } else if (obj instanceof MiEvent[]) {
            miEvent.addMiEventArray(str, (MiEvent[]) obj);
        }
    }

    private static native int nativeSendEvent(byte[] bArr);

    public static void sendEvent(MiEvent miEvent) {
        Log.d("MiSightSdkMiSight:", " sendEvent id=" + miEvent.getEventId());
        nativeSendEvent(("EventId " + miEvent.getEventId() + " -t " + (System.currentTimeMillis() / 1000) + " -paraList " + miEvent.getMiEventStr()).getBytes(StandardCharsets.UTF_8));
    }
}
