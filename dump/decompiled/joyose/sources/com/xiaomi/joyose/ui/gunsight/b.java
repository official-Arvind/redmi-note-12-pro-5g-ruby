package com.xiaomi.joyose.ui.gunsight;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.xiaomi.joyose.R;

/* JADX INFO: loaded from: classes.dex */
public class b extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f1603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f1605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1607e;

    public b(Context context) {
        super(context);
        this.f1603a = 1.0f;
        this.f1604b = -65536;
        this.f1605c = getResources().getDrawable(R.drawable.ic_gunsight_1, null);
        this.f1606d = 1;
        this.f1607e = 1;
    }

    public void a(int i2, int i3, int i4) {
        if (i2 < 1 || i2 > 5) {
            i2 = 1;
        }
        if (i4 < 20) {
            i4 = 20;
        }
        if (i4 > 100) {
            i4 = 100;
        }
        this.f1606d = i2;
        this.f1604b = i3;
        this.f1603a = i4 / 100.0f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f2 = this.f1603a;
        canvas.scale(f2, f2, canvas.getWidth() / 2, canvas.getHeight() / 2);
        int i2 = this.f1606d;
        if (i2 != this.f1607e) {
            if (i2 == 1) {
                this.f1605c = getResources().getDrawable(R.drawable.ic_gunsight_1, null);
            } else if (i2 == 2) {
                this.f1605c = getResources().getDrawable(R.drawable.ic_gunsight_2, null);
            } else if (i2 == 3) {
                this.f1605c = getResources().getDrawable(R.drawable.ic_gunsight_3, null);
            } else if (i2 == 4) {
                this.f1605c = getResources().getDrawable(R.drawable.ic_gunsight_4, null);
            } else if (i2 != 5) {
                this.f1605c = getResources().getDrawable(R.drawable.ic_gunsight_1, null);
            } else {
                this.f1605c = getResources().getDrawable(R.drawable.ic_gunsight_5, null);
            }
            this.f1607e = this.f1606d;
        }
        this.f1605c.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        this.f1605c.setColorFilter(this.f1604b, PorterDuff.Mode.SRC_IN);
        this.f1605c.draw(canvas);
    }
}
