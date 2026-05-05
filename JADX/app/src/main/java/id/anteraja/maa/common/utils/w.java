package id.anteraja.maa.common.utils;

import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005\u001a\u001a\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005\u001a\u001a\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¨\u0006\b"}, d2 = {"createIntentClearActvity", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "cls", "Ljava/lang/Class;", "createIntentStartActivity", "createIntentStartActivityForResult", "common_release"}, k = 2, mv = {1, 1, 15})
public final class w {
    public static final Intent a(Context context, Class<?> cls) {
        kotlin.jvm.internal.j.c(context, "context");
        kotlin.jvm.internal.j.c(cls, "cls");
        Intent intent = new Intent(context, cls);
        intent.addFlags(268468224);
        return intent;
    }

    public static final Intent b(Context context, Class<?> cls) {
        kotlin.jvm.internal.j.c(context, "context");
        kotlin.jvm.internal.j.c(cls, "cls");
        Intent intent = new Intent(context, cls);
        intent.addFlags(536870912);
        return intent;
    }

    public static final Intent c(Context context, Class<?> cls) {
        kotlin.jvm.internal.j.c(context, "context");
        kotlin.jvm.internal.j.c(cls, "cls");
        Intent intent = new Intent(context, cls);
        intent.addFlags(603979776);
        return intent;
    }
}
