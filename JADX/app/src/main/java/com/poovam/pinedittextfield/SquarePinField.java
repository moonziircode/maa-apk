package com.poovam.pinedittextfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.text.Editable;
import android.util.AttributeSet;
import com.karumi.dexter.BuildConfig;
import com.poovam.pinedittextfield.c;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.text.n;
import kotlin.v;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ:\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0012\u0010\u001c\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014R\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/poovam/pinedittextfield/SquarePinField;", "Lcom/poovam/pinedittextfield/PinField;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attr", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", BuildConfig.FLAVOR, "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", BuildConfig.FLAVOR, "cornerRadius", "setCornerRadius", "(F)V", "cursorPadding", "drawRect", BuildConfig.FLAVOR, "canvas", "Landroid/graphics/Canvas;", "paddedX1", "paddedY1", "paddedX2", "paddedY2", "paint", "Landroid/graphics/Paint;", "initParams", "onDraw", "app_release"}, k = 1, mv = {1, 4, 2})
public final class SquarePinField extends PinField {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f11068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f11069c;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "invoke"}, k = 3, mv = {1, 4, 2})
    static final class a extends Lambda implements Function0<v> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Canvas f11071b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f11072c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f11073d;
        final /* synthetic */ float e;
        final /* synthetic */ float f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Canvas canvas, float f, float f2, float f3, float f4) {
            super(0);
            this.f11071b = canvas;
            this.f11072c = f;
            this.f11073d = f2;
            this.e = f3;
            this.f = f4;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ v a() {
            b();
            return v.f17480a;
        }

        public final void b() {
            SquarePinField squarePinField = SquarePinField.this;
            squarePinField.a(this.f11071b, this.f11072c, this.f11073d, this.e, this.f, squarePinField.getM());
        }
    }

    private final void setCornerRadius(float f) {
        this.f11068b = f;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SquarePinField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.d(context, "context");
        j.d(attributeSet, "attr");
        this.f11069c = d.a(5.0f);
        a(attributeSet);
    }

    private final void a(AttributeSet attributeSet) {
        Context context = getContext();
        j.b(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, c.b.W, 0, 0);
        try {
            setCornerRadius(typedArrayObtainStyledAttributes.getDimension(c.b.X, this.f11068b));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int numberOfFields = getF11081d();
        int i = 0;
        while (i < numberOfFields) {
            int singleFieldWidth = getE() * i;
            float f = 2;
            float distanceInBetween = (getF11080c() != -1.0f ? getF11080c() : getDefaultDistanceInBetween()) / f;
            float f2 = singleFieldWidth + distanceInBetween;
            float singleFieldWidth2 = (singleFieldWidth + getE()) - distanceInBetween;
            float f3 = (singleFieldWidth2 - f2) / f;
            float height = (getHeight() / 2) - f3;
            float height2 = (getHeight() / 2) + f3;
            float f4 = f3 + f2;
            float lineThickness = ((height2 - height) / f) + height + getF() + (getK().getTextSize() / 4);
            Character chA = a(i);
            int i2 = numberOfFields;
            a(canvas, f2, height, singleFieldWidth2, height2, getW());
            if (e() && hasFocus()) {
                a(canvas, f2, height, singleFieldWidth2, height2, getM());
            } else {
                a(canvas, f2, height, singleFieldWidth2, height2, getJ());
            }
            if (chA != null && canvas != null) {
                canvas.drawText(String.valueOf(chA.charValue()), f4, lineThickness, getK());
            }
            if (b()) {
                CharSequence hint = getHint();
                j.b(hint, "hint");
                Character chB = n.b(hint, i);
                if (chB != null && canvas != null) {
                    canvas.drawText(String.valueOf(chB.charValue()), f4, lineThickness, getL());
                }
            }
            if (hasFocus()) {
                Editable text = getText();
                if (i == (text != null ? text.length() : 0) && getI()) {
                    float highLightThickness = this.f11069c + getHighLightThickness();
                    a(canvas, f4, height + highLightThickness, height2 - highLightThickness, getM());
                }
            }
            Editable text2 = getText();
            a(i, text2 != null ? Integer.valueOf(text2.length()) : null, new a(canvas, f2, height, singleFieldWidth2, height2));
            i++;
            numberOfFields = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        if (this.f11068b <= 0 || Build.VERSION.SDK_INT < 21) {
            if (canvas != null) {
                canvas.drawRect(f, f2, f3, f4, paint);
            }
        } else if (canvas != null) {
            float f5 = this.f11068b;
            canvas.drawRoundRect(f, f2, f3, f4, f5, f5, paint);
        }
    }
}
