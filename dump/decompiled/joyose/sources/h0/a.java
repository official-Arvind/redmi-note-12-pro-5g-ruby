package h0;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import miui.lights.ILightsManager;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static void a(Context context, int i2) {
        ILightsManager iLightsManagerAsInterface = null;
        try {
            Object objInvoke = Class.forName("android.app.INotificationManager$Stub").getMethod("asInterface", IBinder.class).invoke(null, Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "notification"));
            iLightsManagerAsInterface = ILightsManager.Stub.asInterface((IBinder) objInvoke.getClass().getMethod("getColorLightManager", new Class[0]).invoke(objInvoke, new Object[0]));
        } catch (Exception e2) {
            Log.e("ColorLightManager", e2.toString());
        }
        if (iLightsManagerAsInterface != null) {
            try {
                iLightsManagerAsInterface.setColorfulLight(context.getPackageName(), i2, 0);
                v0.b.a("ColorLightManager", "mode " + i2 + " setColorfulLight");
            } catch (RemoteException e3) {
                v0.b.c("ColorLightManager", e3.toString());
            }
        }
    }
}
