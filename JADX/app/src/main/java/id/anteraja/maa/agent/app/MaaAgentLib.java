package id.anteraja.maa.agent.app;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.j.b;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.a.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lid/anteraja/maa/agent/app/MaaAgentLib;", "Landroidx/multidex/MultiDexApplication;", "()V", "getContext", "Landroid/content/Context;", "init", BuildConfig.FLAVOR, "context", "encSPrefs", "Landroid/content/SharedPreferences;", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaAgentLib extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f11179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static SharedPreferences f11180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f11181c = new a(null);

    /* JADX INFO: renamed from: id.anteraja.maa.agent.a.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/app/MaaAgentLib$Companion;", BuildConfig.FLAVOR, "()V", "mContext", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mEncPrefs", "Landroid/content/SharedPreferences;", "getMEncPrefs", "()Landroid/content/SharedPreferences;", "setMEncPrefs", "(Landroid/content/SharedPreferences;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final Context a() {
            Context context = MaaAgentLib.f11179a;
            if (context == null) {
                j.b("mContext");
            }
            return context;
        }

        public final SharedPreferences b() {
            SharedPreferences sharedPreferences = MaaAgentLib.f11180b;
            if (sharedPreferences == null) {
                j.b("mEncPrefs");
            }
            return sharedPreferences;
        }
    }

    public final Context a() {
        Context context = f11179a;
        if (context == null) {
            j.b("mContext");
        }
        return context;
    }

    public final void a(Context context, SharedPreferences sharedPreferences) {
        j.c(context, "context");
        j.c(sharedPreferences, "encSPrefs");
        f11179a = context;
        f11180b = sharedPreferences;
    }
}
