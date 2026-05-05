package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
final class f extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f2143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Drawable.ConstantState f2144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ColorStateList f2145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    PorterDuff.Mode f2146d;

    f(f fVar) {
        this.f2145c = null;
        this.f2146d = d.f2138a;
        if (fVar != null) {
            this.f2143a = fVar.f2143a;
            this.f2144b = fVar.f2144b;
            this.f2145c = fVar.f2145c;
            this.f2146d = fVar.f2146d;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        if (Build.VERSION.SDK_INT >= 21) {
            return new e(this, resources);
        }
        return new d(this, resources);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i = this.f2143a;
        Drawable.ConstantState constantState = this.f2144b;
        return i | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    boolean a() {
        return this.f2144b != null;
    }
}
