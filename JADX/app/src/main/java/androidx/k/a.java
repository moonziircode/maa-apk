package androidx.k;

import android.content.Context;
import androidx.k.f;
import androidx.m.a.c;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.InterfaceC0069c f2542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f.d f2545d;
    public final List<f.b> e;
    public final boolean f;
    public final f.c g;
    public final Executor h;
    public final boolean i;
    private final Set<Integer> j;

    public a(Context context, String str, c.InterfaceC0069c interfaceC0069c, f.d dVar, List<f.b> list, boolean z, f.c cVar, Executor executor, boolean z2, Set<Integer> set) {
        this.f2542a = interfaceC0069c;
        this.f2543b = context;
        this.f2544c = str;
        this.f2545d = dVar;
        this.e = list;
        this.f = z;
        this.g = cVar;
        this.h = executor;
        this.i = z2;
        this.j = set;
    }

    public boolean a(int i) {
        Set<Integer> set;
        return this.i && ((set = this.j) == null || !set.contains(Integer.valueOf(i)));
    }
}
