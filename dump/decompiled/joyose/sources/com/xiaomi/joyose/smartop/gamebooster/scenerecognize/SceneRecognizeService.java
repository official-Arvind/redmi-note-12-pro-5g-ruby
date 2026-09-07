package com.xiaomi.joyose.smartop.gamebooster.scenerecognize;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.IBinder;
import c0.b0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SceneRecognizeService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IPhashSceneRecognizeInterface.Stub f1511a = new IPhashSceneRecognizeInterface.Stub() { // from class: com.xiaomi.joyose.smartop.gamebooster.scenerecognize.SceneRecognizeService.1
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.xiaomi.joyose.smartop.gamebooster.scenerecognize.IPhashSceneRecognizeInterface
        public String recognizeScene(String str) {
            v0.b.d("PhashSceneRecognizeService", "remote call recognizeScene");
            SceneRecognizeService sceneRecognizeService = SceneRecognizeService.this;
            return sceneRecognizeService.a(sceneRecognizeService, str);
        }
    };

    public String a(Context context, String str) {
        v0.b.a("PhashSceneRecognizeService", "recognizeScenePhash, " + str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        b0 b0VarR2 = b0.r2(context);
        boolean zK4 = b0VarR2.k4();
        int iL2 = b0VarR2.L2();
        int[] iArrM2 = b0VarR2.M2();
        int i2 = iArrM2[0];
        int i3 = iArrM2[1];
        String str2 = "unknown";
        if (!zK4 || iL2 < 0 || i2 <= 0 || i3 <= 0) {
            v0.b.h("PhashSceneRecognizeService", "don't support phash scene recognize");
            return "unknown";
        }
        List<d> listN3 = b0VarR2.n3(str);
        if (listN3 == null) {
            v0.b.h("PhashSceneRecognizeService", "scenePhashInfoList is null");
            return "unknown";
        }
        Bitmap bitmapA = f.a(context, str);
        if (bitmapA == null) {
            v0.b.c("PhashSceneRecognizeService", "capture screen error!");
            return "unknown";
        }
        int width = bitmapA.getWidth();
        int height = bitmapA.getHeight();
        if (width < height) {
            v0.b.a("PhashSceneRecognizeService", "capture screen portrait");
            i2 = i3;
            i3 = i2;
        }
        if (i2 != width && i3 != height) {
            bitmapA = f.b(bitmapA, i2, i3, true);
        }
        for (d dVar : listN3) {
            int iIntValue = dVar.f1522b.get(0).intValue();
            int iIntValue2 = dVar.f1522b.get(1).intValue();
            int iIntValue3 = dVar.f1522b.get(2).intValue();
            int iIntValue4 = dVar.f1522b.get(3).intValue();
            if (iIntValue <= bitmapA.getWidth() && iIntValue + iIntValue3 <= bitmapA.getWidth() && iIntValue2 <= bitmapA.getHeight() && iIntValue2 + iIntValue4 <= bitmapA.getHeight()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapA, iIntValue, iIntValue2, iIntValue3, iIntValue4);
                long jA = c.a(bitmapCreateBitmap);
                bitmapCreateBitmap.recycle();
                int iG = c.g(jA, dVar.f1523c.longValue());
                v0.b.a("PhashSceneRecognizeService", "scene: " + dVar.f1521a + "-subImgFinger: " + jA + "-dist: " + iG);
                if (iG < iL2) {
                    str2 = dVar.f1521a;
                    break;
                }
            } else {
                v0.b.c("PhashSceneRecognizeService", "create sub img params error!");
            }
        }
        bitmapA.recycle();
        v0.b.d("PhashSceneRecognizeService", "recognizeScenePhash consume: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        return str2;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        v0.b.a("PhashSceneRecognizeService", "onBind");
        return this.f1511a;
    }
}
