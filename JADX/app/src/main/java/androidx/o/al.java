package androidx.o;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: loaded from: classes.dex */
class al implements am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WindowId f2905a;

    al(View view) {
        this.f2905a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof al) && ((al) obj).f2905a.equals(this.f2905a);
    }

    public int hashCode() {
        return this.f2905a.hashCode();
    }
}
