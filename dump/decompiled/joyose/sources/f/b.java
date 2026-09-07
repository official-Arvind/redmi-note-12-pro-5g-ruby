package f;

import android.database.Cursor;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import e.m;

/* JADX INFO: loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f2945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f.a f2946g;

    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i2) {
            return new b[i2];
        }
    }

    public b() {
    }

    public static b a(Cursor cursor) {
        String string;
        f.a aVar = null;
        if (cursor == null) {
            v0.b.d("CloudStrategy", "could not generate cloud bean from null cursor");
            return null;
        }
        b bVar = new b();
        bVar.f2940a = cursor.getInt(3) != 0;
        bVar.f2941b = cursor.getString(1);
        bVar.f2942c = cursor.getString(2);
        bVar.f2943d = cursor.getInt(4);
        bVar.f2944e = cursor.getInt(5) != 0;
        String string2 = cursor.getString(6);
        try {
            string = cursor.getString(8);
        } catch (Exception unused) {
            v0.b.c("CloudStrategy", "makeCommonBean error!");
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            aVar = new f.a();
            JsonParser jsonParser = new JsonParser();
            aVar.f2935a = string;
            aVar.f2936b = jsonParser.parse(cursor.getString(9)).getAsJsonArray();
            aVar.f2939e = cursor.getString(11);
            aVar.f2938d = cursor.getString(12);
            aVar.f2937c = jsonParser.parse(cursor.getString(10)).getAsJsonArray();
        }
        bVar.f2946g = aVar;
        if (!TextUtils.isEmpty(string2)) {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(c.class, new m());
            bVar.f2945f = (c) gsonBuilder.create().fromJson(string2, c.class);
        }
        return bVar;
    }

    public static b b(JsonObject jsonObject) {
        if (jsonObject == null) {
            v0.b.a("CloudStrategy", "could not generate cloud bean from null json string");
            return null;
        }
        try {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(b.class, new e.c());
            gsonBuilder.registerTypeAdapter(c.class, new m());
            gsonBuilder.registerTypeAdapter(f.a.class, new e.a());
            b bVar = (b) gsonBuilder.create().fromJson((JsonElement) jsonObject, b.class);
            v0.b.a("CloudStrategy", "common cloud bean is " + bVar);
            return bVar;
        } catch (Exception unused) {
            v0.b.c("CloudStrategy", "error generating cloud bean");
            return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "config_name: " + this.f2941b + "\\group_name: " + this.f2942c + "\\enable: " + this.f2940a + "\\version: " + this.f2943d + "\\with_model: " + this.f2944e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeByte(this.f2940a ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f2941b);
        parcel.writeString(this.f2942c);
        parcel.writeInt(this.f2943d);
        parcel.writeByte(this.f2944e ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f2945f, i2);
        parcel.writeParcelable(this.f2946g, i2);
    }

    protected b(Parcel parcel) {
        this.f2940a = parcel.readByte() != 0;
        this.f2941b = parcel.readString();
        this.f2942c = parcel.readString();
        this.f2943d = parcel.readInt();
        this.f2944e = parcel.readByte() != 0;
        this.f2945f = (c) parcel.readParcelable(c.class.getClassLoader());
        this.f2946g = (f.a) parcel.readParcelable(f.a.class.getClassLoader());
    }
}
