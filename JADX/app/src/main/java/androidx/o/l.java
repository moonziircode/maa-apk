package androidx.o;

import android.view.ViewGroup;
import androidx.o.j;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewGroup f2948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f2949b;

    public void a() {
        Runnable runnable;
        if (a(this.f2948a) != this || (runnable = this.f2949b) == null) {
            return;
        }
        runnable.run();
    }

    static void a(ViewGroup viewGroup, l lVar) {
        viewGroup.setTag(j.a.f2945c, lVar);
    }

    public static l a(ViewGroup viewGroup) {
        return (l) viewGroup.getTag(j.a.f2945c);
    }
}
