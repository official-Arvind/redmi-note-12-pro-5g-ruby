package f;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f2950d;

    class a implements Parcelable.Creator<c> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i2) {
            return new c[i2];
        }
    }

    public c() {
    }

    public String a() {
        String[] strArrSplit;
        return (TextUtils.isEmpty(this.f2947a) || (strArrSplit = this.f2947a.split("/")) == null || strArrSplit.length <= 0) ? this.f2947a : strArrSplit[strArrSplit.length - 1];
    }

    public String b() {
        return this.f2947a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2947a);
        parcel.writeInt(this.f2948b);
        parcel.writeString(this.f2949c);
        parcel.writeString(this.f2950d);
    }

    protected c(Parcel parcel) {
        this.f2947a = parcel.readString();
        this.f2948b = parcel.readInt();
        this.f2949c = parcel.readString();
        this.f2950d = parcel.readString();
    }
}
