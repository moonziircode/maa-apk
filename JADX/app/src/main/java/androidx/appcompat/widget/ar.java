package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class ar extends ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<Context> f641a;

    public ar(Context context, Resources resources) {
        super(resources);
        this.f641a = new WeakReference<>(context);
    }

    @Override // androidx.appcompat.widget.ai, android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Drawable drawable = super.getDrawable(i);
        Context context = this.f641a.get();
        if (drawable != null && context != null) {
            ah.a().a(context, i, drawable);
        }
        return drawable;
    }
}
