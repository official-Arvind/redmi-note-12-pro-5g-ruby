package com.miui.misight.mievent;

import android.util.Log;
import java.io.PrintWriter;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MiEvent {
    private int mEventId;
    private JSONObject mMiEvent = new JSONObject();
    private long mTimestamp = System.currentTimeMillis();
    private long mTraceId;

    public MiEvent(int i2) {
        this.mEventId = i2;
    }

    private void printStackTrace(Exception exc) {
        Log.e("MiSightSdkMiSight:", exc.getStackTrace()[1].getMethodName() + " add param Error.");
        exc.printStackTrace();
    }

    public MiEvent addBool(String str, boolean z2) {
        try {
            this.mMiEvent.put(str, z2);
        } catch (JSONException e2) {
            printStackTrace(e2);
        }
        return this;
    }

    public MiEvent addBoolArray(String str, boolean[] zArr) {
        try {
            JSONArray jSONArray = new JSONArray();
            for (boolean z2 : zArr) {
                jSONArray.put(z2);
            }
            this.mMiEvent.put(str, jSONArray);
        } catch (JSONException e2) {
            printStackTrace(e2);
        }
        return this;
    }

    public MiEvent addFloat(String str, float f2) {
        try {
            this.mMiEvent.put(str, f2);
        } catch (JSONException e2) {
            printStackTrace(e2);
        }
        return this;
    }

    public MiEvent addFloatArray(String str, float[] fArr) {
        try {
            JSONArray jSONArray = new JSONArray();
            for (float f2 : fArr) {
                jSONArray.put(f2);
            }
            this.mMiEvent.put(str, jSONArray);
        } catch (JSONException e2) {
            printStackTrace(e2);
        }
        return this;
    }

    public MiEvent addInt(String str, int i2) {
        try {
            this.mMiEvent.put(str, i2);
        } catch (JSONException e2) {
            printStackTrace(e2);
        }
        return this;
    }

    public MiEvent addIntArray(String str, int[] iArr) {
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i2 : iArr) {
                jSONArray.put(i2);
            }
            this.mMiEvent.put(str, jSONArray);
        } catch (JSONException e2) {
            printStackTrace(e2);
        }
        return this;
    }

    public MiEvent addLong(String str, long j2) {
        try {
            this.mMiEvent.put(str, j2);
        } catch (JSONException e2) {
            printStackTrace(e2);
        }
        return this;
    }

    public MiEvent addLongArray(String str, long[] jArr) {
        try {
            JSONArray jSONArray = new JSONArray();
            for (long j2 : jArr) {
                jSONArray.put(j2);
            }
            this.mMiEvent.put(str, jSONArray);
        } catch (JSONException e2) {
            printStackTrace(e2);
        }
        return this;
    }

    public MiEvent addMiEvent(String str, MiEvent miEvent) {
        try {
            this.mMiEvent.put(str, miEvent.mMiEvent);
        } catch (JSONException e2) {
            printStackTrace(e2);
        }
        return this;
    }

    public MiEvent addMiEventArray(String str, MiEvent[] miEventArr) {
        try {
            JSONArray jSONArray = new JSONArray();
            for (MiEvent miEvent : miEventArr) {
                jSONArray.put(miEvent.mMiEvent);
            }
            this.mMiEvent.put(str, jSONArray);
        } catch (JSONException e2) {
            printStackTrace(e2);
        }
        return this;
    }

    public MiEvent addShort(String str, short s2) {
        try {
            this.mMiEvent.put(str, (int) s2);
        } catch (JSONException e2) {
            printStackTrace(e2);
        }
        return this;
    }

    public MiEvent addShortArray(String str, short[] sArr) {
        try {
            JSONArray jSONArray = new JSONArray();
            for (short s2 : sArr) {
                jSONArray.put((int) s2);
            }
            this.mMiEvent.put(str, jSONArray);
        } catch (JSONException e2) {
            printStackTrace(e2);
        }
        return this;
    }

    public MiEvent addStr(String str, String str2) {
        try {
            this.mMiEvent.put(str, str2);
        } catch (JSONException e2) {
            printStackTrace(e2);
        }
        return this;
    }

    public MiEvent addStrArray(String str, String[] strArr) {
        try {
            JSONArray jSONArray = new JSONArray();
            for (String str2 : strArr) {
                jSONArray.put(str2);
            }
            this.mMiEvent.put(str, jSONArray);
        } catch (JSONException e2) {
            printStackTrace(e2);
        }
        return this;
    }

    public void dump(PrintWriter printWriter) {
        printWriter.println("EventID: " + this.mEventId);
        printWriter.println("paras: ");
        printWriter.println(getMiEventStr());
    }

    public int getEventId() {
        return this.mEventId;
    }

    public String getMiEventStr() {
        JSONObject jSONObject = this.mMiEvent;
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.toString();
    }
}
