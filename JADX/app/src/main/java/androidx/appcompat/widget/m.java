package androidx.appcompat.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.a;

/* JADX INFO: loaded from: classes.dex */
class m extends PopupWindow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f716b;

    static {
        f715a = Build.VERSION.SDK_INT < 21;
    }

    public m(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        a(context, attributeSet, i, i2);
    }

    private void a(Context context, AttributeSet attributeSet, int i, int i2) {
        as asVarA = as.a(context, attributeSet, a.j.cb, i, i2);
        if (asVarA.g(a.j.cd)) {
            a(asVarA.a(a.j.cd, false));
        }
        setBackgroundDrawable(asVarA.a(a.j.cc));
        asVarA.b();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2) {
        if (f715a && this.f716b) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2, int i3) {
        if (f715a && this.f716b) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2, i3);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i, int i2, int i3, int i4) {
        if (f715a && this.f716b) {
            i2 -= view.getHeight();
        }
        super.update(view, i, i2, i3, i4);
    }

    private void a(boolean z) {
        if (f715a) {
            this.f716b = z;
        } else {
            androidx.core.widget.h.a(this, z);
        }
    }
}
