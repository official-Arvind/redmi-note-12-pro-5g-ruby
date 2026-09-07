package miui.process;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ForegroundInfo implements Parcelable {
    public static final Parcelable.Creator<ForegroundInfo> CREATOR = new Parcelable.Creator<ForegroundInfo>() { // from class: miui.process.ForegroundInfo.1
        @Override // android.os.Parcelable.Creator
        public ForegroundInfo createFromParcel(Parcel parcel) {
            return new ForegroundInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ForegroundInfo[] newArray(int i2) {
            return new ForegroundInfo[i2];
        }
    };
    public static final int FLAG_FOREGROUND_COLD_START = 1;
    public int mFlags;
    public int mForegroundDisplayId;
    public String mForegroundPackageName;
    public int mForegroundPid;
    public int mForegroundUid;
    public int mLastForegroundDisplayId;
    public String mLastForegroundPackageName;
    public int mLastForegroundPid;
    public int mLastForegroundUid;
    public String mMultiWindowForegroundPackageName;
    public int mMultiWindowForegroundUid;

    public ForegroundInfo() {
        this.mForegroundUid = -1;
        this.mForegroundPid = -1;
        this.mForegroundDisplayId = -1;
        this.mLastForegroundUid = -1;
        this.mLastForegroundPid = -1;
        this.mLastForegroundDisplayId = -1;
        this.mMultiWindowForegroundUid = -1;
    }

    public void addFlags(int i2) {
        this.mFlags = i2 | this.mFlags;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isColdStart() {
        return (this.mFlags & 1) != 0;
    }

    public void resetFlags() {
        this.mFlags = 0;
    }

    public String toString() {
        return "ForegroundInfo{mForegroundPackageName='" + this.mForegroundPackageName + "', mForegroundUid=" + this.mForegroundUid + ", mForegroundPid=" + this.mForegroundPid + ", mForegroundDisplayId=" + this.mForegroundDisplayId + ", mLastForegroundPackageName='" + this.mLastForegroundPackageName + "', mLastForegroundUid=" + this.mLastForegroundUid + ", mLastForegroundPid=" + this.mLastForegroundPid + ", mLastForegroundDisplayId=" + this.mLastForegroundDisplayId + ", mMultiWindowForegroundPackageName='" + this.mMultiWindowForegroundPackageName + "', mMultiWindowForegroundUid=" + this.mMultiWindowForegroundUid + ", mFlags=" + Integer.toHexString(this.mFlags) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.mForegroundPackageName);
        parcel.writeInt(this.mForegroundUid);
        parcel.writeInt(this.mForegroundPid);
        parcel.writeInt(this.mForegroundDisplayId);
        parcel.writeString(this.mLastForegroundPackageName);
        parcel.writeInt(this.mLastForegroundUid);
        parcel.writeInt(this.mLastForegroundPid);
        parcel.writeInt(this.mLastForegroundDisplayId);
        parcel.writeString(this.mMultiWindowForegroundPackageName);
        parcel.writeInt(this.mMultiWindowForegroundUid);
        parcel.writeInt(this.mFlags);
    }

    public ForegroundInfo(ForegroundInfo foregroundInfo) {
        this.mForegroundUid = -1;
        this.mForegroundPid = -1;
        this.mForegroundDisplayId = -1;
        this.mLastForegroundUid = -1;
        this.mLastForegroundPid = -1;
        this.mLastForegroundDisplayId = -1;
        this.mMultiWindowForegroundUid = -1;
        this.mForegroundPackageName = foregroundInfo.mForegroundPackageName;
        this.mForegroundUid = foregroundInfo.mForegroundUid;
        this.mForegroundPid = foregroundInfo.mForegroundPid;
        this.mForegroundDisplayId = foregroundInfo.mForegroundDisplayId;
        this.mLastForegroundPackageName = foregroundInfo.mLastForegroundPackageName;
        this.mLastForegroundUid = foregroundInfo.mLastForegroundUid;
        this.mLastForegroundPid = foregroundInfo.mLastForegroundPid;
        this.mLastForegroundDisplayId = foregroundInfo.mLastForegroundDisplayId;
        this.mMultiWindowForegroundPackageName = foregroundInfo.mMultiWindowForegroundPackageName;
        this.mMultiWindowForegroundUid = foregroundInfo.mMultiWindowForegroundUid;
        this.mFlags = foregroundInfo.mFlags;
    }

    private ForegroundInfo(Parcel parcel) {
        this.mForegroundUid = -1;
        this.mForegroundPid = -1;
        this.mForegroundDisplayId = -1;
        this.mLastForegroundUid = -1;
        this.mLastForegroundPid = -1;
        this.mLastForegroundDisplayId = -1;
        this.mMultiWindowForegroundUid = -1;
        this.mForegroundPackageName = parcel.readString();
        this.mForegroundUid = parcel.readInt();
        this.mForegroundPid = parcel.readInt();
        this.mForegroundDisplayId = parcel.readInt();
        this.mLastForegroundPackageName = parcel.readString();
        this.mLastForegroundUid = parcel.readInt();
        this.mLastForegroundPid = parcel.readInt();
        this.mLastForegroundDisplayId = parcel.readInt();
        this.mMultiWindowForegroundPackageName = parcel.readString();
        this.mMultiWindowForegroundUid = parcel.readInt();
        this.mFlags = parcel.readInt();
    }
}
