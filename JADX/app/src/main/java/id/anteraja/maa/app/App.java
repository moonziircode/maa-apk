package id.anteraja.maa.app;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.camera.a.p;
import androidx.camera.camera2.Camera2Config;
import androidx.j.b;
import androidx.l.a.a;
import androidx.l.a.b;
import com.d.a.a.a;
import com.google.firebase.crashlytics.c;
import com.karumi.dexter.BuildConfig;
import d.a.a;
import id.anteraja.maa.agent.app.MaaAgentLib;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.DeviceUtil;
import id.anteraja.maa.db.app.DbLib;
import java.io.IOException;
import java.security.GeneralSecurityException;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u00012\u00020\u0002:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010\b\u001a\u00020\tH\u0002J\b\u0010\n\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lid/anteraja/maa/app/App;", "Landroidx/multidex/MultiDexApplication;", "Landroidx/camera/core/CameraXConfig$Provider;", "()V", "getCameraXConfig", "Landroidx/camera/core/CameraXConfig;", "getContext", "Landroid/content/Context;", "initFileLog", BuildConfig.FLAVOR, "onCreate", "Companion", "app_release"}, k = 1, mv = {1, 1, 15})
public final class App extends b implements p.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f16395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static SharedPreferences f16396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f16397c = new a(null);

    @Override // android.app.Application
    public void onCreate() throws GeneralSecurityException, IOException {
        super.onCreate();
        Context applicationContext = getApplicationContext();
        j.a((Object) applicationContext, "applicationContext");
        f16395a = applicationContext;
        App app = this;
        com.google.firebase.b.a(app);
        c.a().a(true);
        new a.C0110a().a(app).a(0).a(getPackageName()).a(true).a();
        Context context = f16395a;
        if (context == null) {
            j.b("context");
        }
        androidx.l.a.b bVarA = new b.a(context).a(b.EnumC0065b.AES256_GCM).a();
        j.a((Object) bVarA, "MasterKey.Builder(contex…\n                .build()");
        Context context2 = f16395a;
        if (context2 == null) {
            j.b("context");
        }
        SharedPreferences sharedPreferencesA = androidx.l.a.a.a(context2, "secret_shared_prefs", bVarA, a.c.AES256_SIV, a.d.AES256_GCM);
        j.a((Object) sharedPreferencesA, "EncryptedSharedPreferenc…heme.AES256_GCM\n        )");
        f16396b = sharedPreferencesA;
        new CommonLib().a(app);
        DbLib dbLib = new DbLib();
        SharedPreferences sharedPreferences = f16396b;
        if (sharedPreferences == null) {
            j.b("encSprefs");
        }
        dbLib.a(app, sharedPreferences);
        MaaAgentLib maaAgentLib = new MaaAgentLib();
        SharedPreferences sharedPreferences2 = f16396b;
        if (sharedPreferences2 == null) {
            j.b("encSprefs");
        }
        maaAgentLib.a(app, sharedPreferences2);
        DeviceUtil.f16520b.a(app);
        if ((getApplicationInfo().flags & 2) != 0) {
            d.a.a.a(new a.C0236a());
        }
        androidx.j.a.a(app);
        c();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/app/App$Companion;", BuildConfig.FLAVOR, "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "encSprefs", "Landroid/content/SharedPreferences;", "getEncSprefs", "()Landroid/content/SharedPreferences;", "setEncSprefs", "(Landroid/content/SharedPreferences;)V", "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final Context a() {
            Context context = App.f16395a;
            if (context == null) {
                j.b("context");
            }
            return context;
        }

        public final SharedPreferences b() {
            SharedPreferences sharedPreferences = App.f16396b;
            if (sharedPreferences == null) {
                j.b("encSprefs");
            }
            return sharedPreferences;
        }
    }

    private final void c() {
        Context context = f16395a;
        if (context == null) {
            j.b("context");
        }
        int i = context.getApplicationInfo().flags & 2;
    }

    @Override // androidx.camera.a.p.b
    public p getCameraXConfig() {
        p pVarA = Camera2Config.a();
        j.a((Object) pVarA, "Camera2Config.defaultConfig()");
        return pVarA;
    }
}
