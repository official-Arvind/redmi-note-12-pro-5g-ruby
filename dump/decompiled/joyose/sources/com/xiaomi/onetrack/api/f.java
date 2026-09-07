package com.xiaomi.onetrack.api;

import com.xiaomi.onetrack.Configuration;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f2031a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f2032b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f2033c = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f2034d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f2035e = 16;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    public static int a(Configuration configuration) {
        ?? r1;
        if (configuration == null) {
            return 0;
        }
        boolean zIsGAIDEnable = configuration.isGAIDEnable();
        if (configuration.isIMSIEnable()) {
            r1 = zIsGAIDEnable;
            r1 = (zIsGAIDEnable ? 1 : 0) | 2;
        }
        r1 = zIsGAIDEnable;
        ?? r2 = r1;
        if (configuration.isIMEIEnable()) {
            r2 = (r1 == true ? 1 : 0) | 4;
        }
        ?? r3 = r2;
        if (configuration.isExceptionCatcherEnable()) {
            r3 = (r2 == true ? 1 : 0) | 8;
        }
        return configuration.isOverrideMiuiRegionSetting() ? r3 | 16 : r3;
    }
}
