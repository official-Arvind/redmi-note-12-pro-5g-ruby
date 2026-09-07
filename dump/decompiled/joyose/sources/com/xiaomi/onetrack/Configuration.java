package com.xiaomi.onetrack;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class Configuration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private OneTrack.Mode f1735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1738i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1739j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1740k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f1741l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f1742m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f1743n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f1744o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private OneTrack.IEventHook f1745p;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f1747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f1748c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f1749d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f1750e;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f1758m;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f1760o;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private OneTrack.Mode f1751f = OneTrack.Mode.APP;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f1752g = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f1753h = true;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f1754i = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f1755j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f1756k = true;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f1757l = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f1759n = false;

        public Configuration build() {
            return new Configuration(this);
        }

        public Builder setAdEventAppId(String str) {
            this.f1760o = str;
            return this;
        }

        public Builder setAppId(String str) {
            this.f1746a = str;
            return this;
        }

        public Builder setAutoTrackActivityAction(boolean z2) {
            this.f1756k = z2;
            return this;
        }

        public Builder setChannel(String str) {
            this.f1748c = str;
            return this;
        }

        public Builder setExceptionCatcherEnable(boolean z2) {
            this.f1755j = z2;
            return this;
        }

        @Deprecated
        public Builder setGAIDEnable(boolean z2) {
            this.f1752g = z2;
            return this;
        }

        public Builder setImeiEnable(boolean z2) {
            this.f1754i = z2;
            return this;
        }

        public Builder setImsiEnable(boolean z2) {
            this.f1753h = z2;
            return this;
        }

        public Builder setInstanceId(String str) {
            this.f1758m = str;
            return this;
        }

        public Builder setInternational(boolean z2) {
            this.f1749d = z2;
            return this;
        }

        public Builder setMode(OneTrack.Mode mode) {
            this.f1751f = mode;
            return this;
        }

        public Builder setOverrideMiuiRegionSetting(boolean z2) {
            this.f1757l = z2;
            return this;
        }

        public Builder setPluginId(String str) {
            this.f1747b = str;
            return this;
        }

        public Builder setRegion(String str) {
            this.f1750e = str;
            return this;
        }

        public Builder setUseCustomPrivacyPolicy(boolean z2) {
            this.f1759n = z2;
            return this;
        }
    }

    private String a(String str) {
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(str) || str.length() <= 4) {
            sb.append(str);
        } else {
            for (int i2 = 0; i2 < str.length(); i2++) {
                if (i2 == 0 || i2 == 1 || i2 == str.length() - 2 || i2 == str.length() - 1) {
                    sb.append(str.charAt(i2));
                } else {
                    sb.append("*");
                }
            }
        }
        return sb.toString();
    }

    public String getAdEventAppId() {
        return this.f1744o;
    }

    public String getAppId() {
        return this.f1730a;
    }

    public String getChannel() {
        return this.f1732c;
    }

    public String getInstanceId() {
        return this.f1742m;
    }

    public OneTrack.Mode getMode() {
        return this.f1735f;
    }

    public String getPluginId() {
        return this.f1731b;
    }

    public String getRegion() {
        return this.f1734e;
    }

    public boolean isAutoTrackActivityAction() {
        return this.f1740k;
    }

    public boolean isExceptionCatcherEnable() {
        return this.f1739j;
    }

    @Deprecated
    public boolean isGAIDEnable() {
        return this.f1736g;
    }

    public boolean isIMEIEnable() {
        return this.f1738i;
    }

    public boolean isIMSIEnable() {
        return this.f1737h;
    }

    public boolean isInternational() {
        return this.f1733d;
    }

    public boolean isOverrideMiuiRegionSetting() {
        return this.f1741l;
    }

    public boolean isUseCustomPrivacyPolicy() {
        return this.f1743n;
    }

    public String toString() {
        try {
            return "Configuration{appId='" + a(this.f1730a) + "', pluginId='" + a(this.f1731b) + "', channel='" + this.f1732c + "', international=" + this.f1733d + ", region='" + this.f1734e + "', overrideMiuiRegionSetting=" + this.f1741l + ", mode=" + this.f1735f + ", GAIDEnable=" + this.f1736g + ", IMSIEnable=" + this.f1737h + ", IMEIEnable=" + this.f1738i + ", ExceptionCatcherEnable=" + this.f1739j + ", instanceId=" + a(this.f1742m) + '}';
        } catch (Exception unused) {
            return "";
        }
    }

    private Configuration(Builder builder) {
        this.f1735f = OneTrack.Mode.APP;
        this.f1736g = true;
        this.f1737h = true;
        this.f1738i = true;
        this.f1740k = true;
        this.f1741l = false;
        this.f1743n = false;
        this.f1730a = builder.f1746a;
        this.f1731b = builder.f1747b;
        this.f1732c = builder.f1748c;
        this.f1733d = builder.f1749d;
        this.f1734e = builder.f1750e;
        this.f1735f = builder.f1751f;
        this.f1736g = builder.f1752g;
        this.f1738i = builder.f1754i;
        this.f1737h = builder.f1753h;
        this.f1739j = builder.f1755j;
        this.f1740k = builder.f1756k;
        this.f1741l = builder.f1757l;
        this.f1742m = builder.f1758m;
        this.f1743n = builder.f1759n;
        this.f1744o = builder.f1760o;
    }
}
