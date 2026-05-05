package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public abstract View a(int i);

    public abstract boolean a();

    @Deprecated
    public e a(Context context, String str, Bundle bundle) {
        return e.instantiate(context, str, bundle);
    }
}
