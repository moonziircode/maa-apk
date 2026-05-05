package id.anteraja.maa.common.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.karumi.dexter.BuildConfig;
import java.lang.reflect.Field;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.common.utils.l, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\t\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\n\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u0014\u0010\u0011\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\bR\u0011\u0010\u0013\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u0011\u0010\u0015\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\b¨\u0006\u0018"}, d2 = {"Lid/anteraja/maa/common/utils/DeviceUtil;", BuildConfig.FLAVOR, "mContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "deviceId", BuildConfig.FLAVOR, "getDeviceId", "()Ljava/lang/String;", "getPrefsId", "getGetPrefsId", "getPrefsId$delegate", "Lkotlin/Lazy;", "manufacture", "getManufacture", "model", "getModel", "os", "getOs", "osVersion", "getOsVersion", "serialNo", "getSerialNo", "Companion", "common_release"}, k = 1, mv = {1, 1, 15})
public final class DeviceUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f16519a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(DeviceUtil.class), "getPrefsId", "getGetPrefsId()Ljava/lang/String;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f16520b = new a(null);
    private static DeviceUtil k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f16521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f16522d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final Context j;

    private final String h() {
        Lazy lazy = this.f16521c;
        KProperty kProperty = f16519a[0];
        return (String) lazy.b();
    }

    private DeviceUtil(Context context) {
        String name;
        this.j = context;
        this.f16521c = kotlin.i.a(new b());
        String strH = h();
        kotlin.jvm.internal.j.a((Object) strH, "getPrefsId");
        this.f16522d = strH;
        String strH2 = h();
        kotlin.jvm.internal.j.a((Object) strH2, "getPrefsId");
        this.e = strH2;
        String str = Build.MANUFACTURER;
        kotlin.jvm.internal.j.a((Object) str, "Build.MANUFACTURER");
        this.f = str;
        String str2 = Build.MODEL;
        kotlin.jvm.internal.j.a((Object) str2, "Build.MODEL");
        this.g = str2;
        this.h = "Android";
        Field[] fields = Build.VERSION_CODES.class.getFields();
        kotlin.jvm.internal.j.a((Object) fields, "Build.VERSION_CODES::class.java.fields");
        int length = fields.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                name = BuildConfig.FLAVOR;
                break;
            }
            Field field = fields[i];
            kotlin.jvm.internal.j.a((Object) field, "fld");
            name = field.getName();
            kotlin.jvm.internal.j.a((Object) name, "fld.name");
            int i2 = -1;
            try {
                i2 = field.getInt(new Object());
            } catch (IllegalAccessException | IllegalArgumentException | NullPointerException unused) {
            }
            if (i2 == Build.VERSION.SDK_INT) {
                break;
            } else {
                i++;
            }
        }
        this.i = Build.VERSION.RELEASE + ' ' + name;
    }

    public /* synthetic */ DeviceUtil(Context context, kotlin.jvm.internal.g gVar) {
        this(context);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.common.utils.l$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lid/anteraja/maa/common/utils/DeviceUtil$Companion;", BuildConfig.FLAVOR, "()V", "DEVICE_ID", BuildConfig.FLAVOR, "DEVICE_UTIL", "mDeviceUtil", "Lid/anteraja/maa/common/utils/DeviceUtil;", "build", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "getInstance", "common_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a(Context context) {
            kotlin.jvm.internal.j.c(context, "context");
            DeviceUtil.k = new DeviceUtil(context, null);
        }

        public final DeviceUtil a() {
            DeviceUtil deviceUtil = DeviceUtil.k;
            if (deviceUtil == null) {
                kotlin.jvm.internal.j.b("mDeviceUtil");
            }
            return deviceUtil;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.common.utils.l$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "invoke"}, k = 3, mv = {1, 1, 15})
    static final class b extends Lambda implements Function0<String> {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String a() {
            SharedPreferences sharedPreferences = DeviceUtil.this.j.getSharedPreferences("device_util", 0);
            String string = sharedPreferences.getString("device_id_key", null);
            if (string != null) {
                return string;
            }
            String string2 = UUID.randomUUID().toString();
            sharedPreferences.edit().putString("device_id_key", string2).apply();
            return string2;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getF16522d() {
        return this.f16522d;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getE() {
        return this.e;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getF() {
        return this.f;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getG() {
        return this.g;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getH() {
        return this.h;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getI() {
        return this.i;
    }
}
