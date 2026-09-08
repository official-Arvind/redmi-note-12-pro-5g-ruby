package com.android.camera2;

import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MiCustomFpsRange {
    private static final int MAX_MINIMAL_FPS = 60;
    private final int mFpsMax;
    private final int mHeight;
    private final int mWidth;

    private MiCustomFpsRange(int i, int i2, int i3) {
        this.mFpsMax = i3;
        this.mWidth = checkArgumentPositive(i, "width must be positive");
        this.mHeight = checkArgumentPositive(i2, "height must be positive");
    }

    @JacocoForceIgnore
    private static int checkArgumentPositive(int i, String str) {
        if (i > 0) {
            return i;
        }
        throw new IllegalArgumentException(str);
    }

    public static List<MiCustomFpsRange> unmarshal(int[] iArr, int i) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("empty buffer");
        }
        if (iArr.length % i > 0) {
            throw new IllegalArgumentException("invalid buffer length " + iArr.length);
        }
        int length = iArr.length / i;
        ArrayList arrayList = new ArrayList(length);
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i * i2;
            int i5 = iArr[i4];
            int i6 = iArr[i4 + 1];
            int i7 = iArr[i4 + 2];
            if (i5 > 0 && i6 > 0) {
                arrayList.add(new MiCustomFpsRange(i5, i6, i7));
            }
            i2++;
        }
        return arrayList;
    }

    @JacocoForceIgnore
    public int getFpsMax() {
        return this.mFpsMax;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public String toString() {
        return "MiCustomFpsRange{mWidth=" + this.mWidth + ", mHeight=" + this.mHeight + ", mFpsMax=" + this.mFpsMax + '}';
    }
}
