package com.android.camera.data.data.config;

import android.util.SparseBooleanArray;
import androidx.annotation.NonNull;
import com.android.camera.CameraAppImpl;
import com.android.camera.CameraSettings;
import com.android.camera.R;
import com.android.camera.data.data.ComponentData;
import com.android.camera.data.data.ComponentDataItem;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ComponentConfigVideoSubFPS extends ComponentData {
    private static List<ComponentDataItem> ALL_FPS_ITEMS = new ArrayList();
    public static final String FPS_120 = "120";
    public static final String FPS_24 = "24";
    public static final String FPS_30 = "";
    public static final String FPS_60 = "60";
    private static final String TAG = "ComponentConfigVideoSubFPS";
    private String[] mForceValue;
    private ComponentConfigVideoQuality mParentVideoQuality;

    public ComponentConfigVideoSubFPS(DataItemConfig dataItemConfig, ComponentConfigVideoQuality componentConfigVideoQuality) {
        super(dataItemConfig);
        this.mForceValue = null;
        this.mParentVideoQuality = componentConfigVideoQuality;
    }

    private ComponentDataItem generateItemBySize(int i, boolean z) {
        String string;
        String str;
        int i2;
        String str2;
        String str3;
        if (i == 24) {
            string = CameraAppImpl.getAndroidContext().getString(R.string.pref_video_quality_sub_24fps);
            str = FPS_24;
            i2 = R.drawable.ic_config_24fps;
        } else if (i == 30) {
            string = CameraAppImpl.getAndroidContext().getString(R.string.pref_video_quality_sub_30fps);
            str = "";
            i2 = R.drawable.ic_config_30fps;
        } else {
            if (i != 60) {
                if (i != 120) {
                    str3 = null;
                    i2 = -1;
                    str2 = null;
                } else {
                    string = CameraAppImpl.getAndroidContext().getString(R.string.pref_video_quality_sub_120fps);
                    str = "120";
                    i2 = R.drawable.ic_config_120fps;
                }
                ComponentDataItem componentDataItem = new ComponentDataItem(str3, i2, i2, str2);
                componentDataItem.mIsDisabled = !z;
                return componentDataItem;
            }
            string = CameraAppImpl.getAndroidContext().getString(R.string.pref_video_quality_sub_60fps);
            str = "60";
            i2 = R.drawable.ic_config_60fps;
        }
        String str4 = str;
        str2 = string;
        str3 = str4;
        ComponentDataItem componentDataItem2 = new ComponentDataItem(str3, i2, i2, str2);
        componentDataItem2.mIsDisabled = !z;
        return componentDataItem2;
    }

    @Override // com.android.camera.data.data.ComponentData
    public boolean checkValueValid(int i, String str) {
        if (isContain(str, this.mItems, true)) {
            return true;
        }
        Log.d(TAG, "checkValueValid: invalid value: " + str, new Object[0]);
        return false;
    }

    public void generateFPSItems(SparseBooleanArray sparseBooleanArray, ComponentConfigVideoQuality.QualityLimitation qualityLimitation, int i) {
        ArrayList arrayList = new ArrayList();
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 = 0; i2 < sparseBooleanArray.size(); i2++) {
            int iKeyAt = sparseBooleanArray.keyAt(i2);
            boolean z = sparseBooleanArray.get(iKeyAt);
            int subSize = ComponentConfigVideoQuality.getSubSize(iKeyAt);
            int i3 = subSize ^ iKeyAt;
            if (subSize != i) {
                z = false;
            }
            if (z && !qualityLimitation.inRegion(iKeyAt)) {
                z = false;
            }
            if (!sparseBooleanArray2.get(i3, false)) {
                sparseBooleanArray2.put(i3, z);
            }
        }
        for (int i4 = 0; i4 < sparseBooleanArray2.size(); i4++) {
            int iKeyAt2 = sparseBooleanArray2.keyAt(i4);
            arrayList.add(generateItemBySize(iKeyAt2, sparseBooleanArray2.get(iKeyAt2)));
        }
        this.mItems = arrayList;
    }

    @Override // com.android.camera.data.data.ComponentData
    public String getComponentValue(int i) {
        return this.mParentVideoQuality.getComponentValueDivideFPS(i);
    }

    @Override // com.android.camera.data.data.ComponentData
    @NonNull
    public String getDefaultValue(int i) {
        return "";
    }

    @Override // com.android.camera.data.data.ComponentData
    @JacocoForceIgnore
    public int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.ComponentData
    @JacocoForceIgnore
    public List<ComponentDataItem> getItems() {
        if (this.mItems == null) {
            Log.e(TAG, "List is empty!", new Object[0]);
        }
        return this.mItems == null ? Collections.emptyList() : this.mItems;
    }

    @Override // com.android.camera.data.data.ComponentData
    public String getKey(int i) {
        return CameraSettings.KEY_VIDEO_SUB_FPS;
    }

    @Override // com.android.camera.data.data.ComponentData
    public void setComponentValue(int i, String str) {
        this.mParentVideoQuality.setComponentValueDivideFPS(i, str);
    }
}
