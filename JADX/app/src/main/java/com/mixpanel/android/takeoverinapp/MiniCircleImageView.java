package com.mixpanel.android.takeoverinapp;

import android.R;
import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class MiniCircleImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f11065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11067c;

    public MiniCircleImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    private void a() {
        this.f11065a = new Paint(1);
        if (Build.VERSION.SDK_INT >= 23) {
            this.f11065a.setColor(getResources().getColor(R.color.white, null));
        } else {
            this.f11065a.setColor(getResources().getColor(R.color.white));
        }
        this.f11065a.setStyle(Paint.Style.STROKE);
        this.f11065a.setStrokeWidth(TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics()));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f11066b = i;
        this.f11067c = i2;
    }
}
