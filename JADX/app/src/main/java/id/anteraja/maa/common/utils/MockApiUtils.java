package id.anteraja.maa.common.utils;

import android.content.Context;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.common.utils.r, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004J\u001e\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004J\u001e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004J\u001e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004J\u001e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lid/anteraja/maa/common/utils/MockApiUtils;", BuildConfig.FLAVOR, "()V", "MAA_AGENT_API", BuildConfig.FLAVOR, "MAA_BUSINESS_API", "MAA_COMMISSION_API", "MAA_TASK_API", "getBaseAgentURL", "context", "Landroid/content/Context;", "baseUrl", "apiType", "getBaseBusinessURL", "getBaseTaskURL", "getBaseURL", "getBaseUrl", "common_release"}, k = 1, mv = {1, 1, 15})
public final class MockApiUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MockApiUtils f16625a = new MockApiUtils();

    private MockApiUtils() {
    }

    public final String a(Context context, String str, String str2) {
        kotlin.jvm.internal.j.c(context, "context");
        kotlin.jvm.internal.j.c(str, "baseUrl");
        kotlin.jvm.internal.j.c(str2, "apiType");
        Boolean boolC = p.c(context, "USING_MOCK_API");
        boolean zBooleanValue = boolC != null ? boolC.booleanValue() : false;
        String strA = p.a(context, "MAA_MOCK_API_URL");
        return (!zBooleanValue || strA == null) ? str + str2 : strA;
    }

    public final String b(Context context, String str, String str2) {
        kotlin.jvm.internal.j.c(context, "context");
        kotlin.jvm.internal.j.c(str, "baseUrl");
        kotlin.jvm.internal.j.c(str2, "apiType");
        Boolean boolC = p.c(context, "USING_MOCK_API");
        boolean zBooleanValue = boolC != null ? boolC.booleanValue() : false;
        String strA = p.a(context, "MAA_MOCK_AGENT_API_URL");
        return (!zBooleanValue || strA == null) ? str + str2 : strA;
    }

    public final String c(Context context, String str, String str2) {
        kotlin.jvm.internal.j.c(context, "context");
        kotlin.jvm.internal.j.c(str, "baseUrl");
        kotlin.jvm.internal.j.c(str2, "apiType");
        Boolean boolC = p.c(context, "USING_MOCK_API");
        boolean zBooleanValue = boolC != null ? boolC.booleanValue() : false;
        String strA = p.a(context, "MAA_MOCK_TASK_API_URL");
        return (!zBooleanValue || strA == null) ? str + str2 : strA;
    }

    public final String d(Context context, String str, String str2) {
        kotlin.jvm.internal.j.c(context, "context");
        kotlin.jvm.internal.j.c(str, "baseUrl");
        kotlin.jvm.internal.j.c(str2, "apiType");
        Boolean boolC = p.c(context, "USING_MOCK_API");
        boolean zBooleanValue = boolC != null ? boolC.booleanValue() : false;
        String strA = p.a(context, "MAA_MOCK_BUSINESS_API_URL");
        return (!zBooleanValue || strA == null) ? str + str2 : strA;
    }
}
