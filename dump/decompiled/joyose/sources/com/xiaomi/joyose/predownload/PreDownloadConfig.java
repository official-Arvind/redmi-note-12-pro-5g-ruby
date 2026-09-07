package com.xiaomi.joyose.predownload;

/* JADX INFO: loaded from: classes.dex */
public class PreDownloadConfig {
    private boolean award;
    private String pkgName;
    private boolean predownload;

    public PreDownloadConfig() {
    }

    public PreDownloadConfig(String str, boolean z2) {
        this.pkgName = str;
        this.predownload = z2;
    }

    public boolean getAward() {
        return this.award;
    }

    public String getPkgName() {
        return this.pkgName;
    }

    public boolean getPredownload() {
        return this.predownload;
    }

    public void setAward(boolean z2) {
        this.award = z2;
    }

    public void setPkgName(String str) {
        this.pkgName = str;
    }

    public void setPredownload(boolean z2) {
        this.predownload = z2;
    }

    public String toString() {
        return "PreDownloadConfig{pkgName='" + this.pkgName + "', predownload=" + this.predownload + ", award=" + this.award + '}';
    }
}
