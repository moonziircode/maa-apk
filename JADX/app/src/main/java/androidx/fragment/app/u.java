package androidx.fragment.app;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
final class u implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Function2 f2483a;

    u(Function2 function2) {
        this.f2483a = function2;
    }

    @Override // androidx.fragment.app.r
    public final /* synthetic */ void a(String str, Bundle bundle) {
        kotlin.jvm.internal.j.c(str, "p0");
        kotlin.jvm.internal.j.c(bundle, "p1");
        kotlin.jvm.internal.j.a(this.f2483a.a(str, bundle), "invoke(...)");
    }
}
