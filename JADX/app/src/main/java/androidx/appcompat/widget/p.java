package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import androidx.appcompat.a;

/* JADX INFO: loaded from: classes.dex */
public class p extends RatingBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f723a;

    public p(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.C0008a.H);
    }

    public p(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        an.a(this, getContext());
        n nVar = new n(this);
        this.f723a = nVar;
        nVar.a(attributeSet, i);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap bitmapA = this.f723a.a();
        if (bitmapA != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmapA.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }
}
