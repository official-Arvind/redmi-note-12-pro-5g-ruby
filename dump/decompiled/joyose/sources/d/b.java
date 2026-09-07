package d;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static void a(AssetManager assetManager, String str, String str2) throws Throwable {
        if (assetManager != null) {
            InputStream inputStreamOpen = assetManager.open(str);
            String str3 = str2 + File.separator + str.substring(str.lastIndexOf(47) + 1);
            Log.d("X3", "Copying Asset [" + str + "] ==> [" + str3 + "]");
            c.d(str3, inputStreamOpen);
        }
    }

    public static boolean b(Context context, String str, String str2, FilenameFilter filenameFilter) throws Throwable {
        boolean z2 = true;
        if (context != null) {
            AssetManager assets = context.getAssets();
            Log.d("X3", "Copying assets from " + str + " to " + str2);
            String[] list = assets.list(str);
            int length = list.length;
            for (int i2 = 0; i2 < length; i2++) {
                String str3 = list[i2];
                if (filenameFilter.accept(null, str3)) {
                    Log.d("X3", "Asset Found [" + str3 + "]");
                    try {
                        a(assets, str + File.separator + str3, str2);
                    } catch (Exception unused) {
                        z2 = false;
                    }
                }
            }
        }
        return z2;
    }

    public static InputStream c(Context context, String str) {
        return context.getAssets().open(str);
    }

    public static List<String> d(Context context, String str, FilenameFilter filenameFilter) {
        AssetManager assets = context.getAssets();
        ArrayList arrayList = new ArrayList();
        try {
            for (String str2 : assets.list(str)) {
                if (filenameFilter.accept(null, str2)) {
                    arrayList.add(str2);
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }
}
