package id.anteraja.maa.common.app;

import android.content.Context;
import androidx.j.b;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.common.a.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004¨\u0006\t"}, d2 = {"Lid/anteraja/maa/common/app/CommonLib;", "Landroidx/multidex/MultiDexApplication;", "()V", "getContext", "Landroid/content/Context;", "init", BuildConfig.FLAVOR, "context", "Companion", "common_release"}, k = 1, mv = {1, 1, 15})
public final class CommonLib extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f16470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f16471b = new a(null);

    public final Context a() {
        Context context = f16470a;
        if (context == null) {
            j.b("mContext");
        }
        return context;
    }

    public final void a(Context context) {
        j.c(context, "context");
        f16470a = context;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.common.a.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lid/anteraja/maa/common/app/CommonLib$Companion;", BuildConfig.FLAVOR, "()V", "mContext", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "common_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final Context a() {
            Context context = CommonLib.f16470a;
            if (context == null) {
                j.b("mContext");
            }
            return context;
        }
    }
}
