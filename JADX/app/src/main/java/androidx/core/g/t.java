package androidx.core.g;

import android.content.Context;
import android.os.Build;
import android.view.PointerIcon;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f2092a;

    private t(Object obj) {
        this.f2092a = obj;
    }

    public Object a() {
        return this.f2092a;
    }

    public static t a(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new t(PointerIcon.getSystemIcon(context, i));
        }
        return new t(null);
    }
}
