package androidx.core.g.a;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f2042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2043c;

    public a(int i, c cVar, int i2) {
        this.f2041a = i;
        this.f2042b = cVar;
        this.f2043c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f2041a);
        this.f2042b.a(this.f2043c, bundle);
    }
}
