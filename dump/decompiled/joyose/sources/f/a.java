package f;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.JsonArray;

/* JADX INFO: loaded from: classes.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0027a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JsonArray f2936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JsonArray f2937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f2938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f2939e;

    /* JADX INFO: renamed from: f.a$a, reason: collision with other inner class name */
    class C0027a implements Parcelable.Creator<a> {
        C0027a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i2) {
            return new a[i2];
        }
    }

    public a() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2935a);
        parcel.writeString(this.f2938d);
        parcel.writeString(this.f2939e);
    }

    protected a(Parcel parcel) {
        this.f2935a = parcel.readString();
        this.f2938d = parcel.readString();
        this.f2939e = parcel.readString();
    }
}
