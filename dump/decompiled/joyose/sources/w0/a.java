package w0;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.File;
import v0.b;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static int a(Context context, int i2, String str) {
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriB = b(i2);
        int iDelete = contentResolver.delete(uriB, "package_name=?", new String[]{str});
        if (iDelete > 0) {
            contentResolver.notifyChange(uriB, null);
        }
        b.a("SmartPhoneTag_GameContentProviderHelper", "delete uri: " + uriB.toString() + " delete row: " + iDelete);
        return iDelete;
    }

    private static Uri b(int i2) {
        String str;
        if (i2 == 0) {
            str = "game_info";
        } else if (i2 != 1) {
            str = i2 != 2 ? "" : "game_supported_effects";
        } else {
            str = "game_filter_config";
        }
        return Uri.parse("content://com.xiaomi.Joyose.provider" + File.separator + str);
    }

    public static Uri c(Context context, int i2, ContentValues contentValues) {
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriB = b(i2);
        Uri uriInsert = contentResolver.insert(uriB, contentValues);
        if (uriInsert != null) {
            contentResolver.notifyChange(uriB, null);
            b.a("SmartPhoneTag_GameContentProviderHelper", "insert uriResult: " + uriInsert.toString());
        }
        return uriInsert;
    }

    public static Cursor d(Context context, int i2, int i3) {
        b.a("SmartPhoneTag_GameContentProviderHelper", "queryByFilterId: " + i3);
        return context.getContentResolver().query(b(i2), null, "filter_id=?", new String[]{String.valueOf(i3)}, null);
    }

    public static Cursor e(Context context, int i2, String str) {
        b.a("SmartPhoneTag_GameContentProviderHelper", "queryByPackageName");
        return context.getContentResolver().query(b(i2), null, "package_name=?", new String[]{str}, null);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    public static int f(Context context, int i2, ContentValues contentValues) {
        int iUpdate;
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriB = b(i2);
        if (i2 == 0) {
            iUpdate = contentResolver.update(uriB, contentValues, "package_name=?", new String[]{contentValues.getAsString("package_name")});
        } else if (i2 == 1) {
            iUpdate = contentResolver.update(uriB, contentValues, "filter_id=?", new String[]{contentValues.getAsString("filter_id")});
        } else if (i2 != 2) {
            iUpdate = -1;
        } else {
            iUpdate = contentResolver.update(uriB, contentValues, "package_name=?", new String[]{contentValues.getAsString("package_name")});
        }
        if (iUpdate > 0) {
            contentResolver.notifyChange(uriB, null);
        }
        b.a("SmartPhoneTag_GameContentProviderHelper", "update uri: " + uriB.toString() + " update rows: " + iUpdate);
        return iUpdate;
    }
}
