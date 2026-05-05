package id.anteraja.maa.common.utils;

import com.karumi.dexter.BuildConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;

/* JADX INFO: renamed from: id.anteraja.maa.common.utils.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lid/anteraja/maa/common/utils/Constants;", BuildConfig.FLAVOR, "()V", "Companion", "common_release"}, k = 1, mv = {1, 1, 15})
public final class Constants {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Void f16515b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16514a = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, String> f16516c = ab.a(ab.a(kotlin.r.a("TOKOPEDIA", "maa_ic_tokopedia"), kotlin.r.a("BLIBLI", "maa_ic_blibli"), kotlin.r.a("SHOPEE", "maa_ic_shopee"), kotlin.r.a("BUKALAPAK", "maa_ic_bukalapak"), kotlin.r.a("LAZADA", "maa_ic_lazada"), kotlin.r.a("MAA", "maa_ic_logomitra"), kotlin.r.a("MAA_MAA", "maa_ic_biza"), kotlin.r.a("ACA", "maa_ic_aca")), (Function1) b.f16518a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Regex f16517d = new Regex("[^A-Za-z0-9 ]");

    /* JADX INFO: renamed from: id.anteraja.maa.common.utils.c$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class b extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f16518a = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String a(String str) {
            kotlin.jvm.internal.j.c(str, "it");
            return "maa_ic_ecommerce";
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.common.utils.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b;\n\u0002\u0010\b\n\u0002\b9\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020DX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020DX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020DX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020DX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u001e\u0010}\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0~¢\u0006\t\n\u0000\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0015\u0010\u0081\u0001\u001a\u00030\u0082\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0085\u0001"}, d2 = {"Lid/anteraja/maa/common/utils/Constants$Companion;", BuildConfig.FLAVOR, "()V", "ALL_TYPE", BuildConfig.FLAVOR, "getALL_TYPE", "()Ljava/lang/Void;", "API_VERSION", BuildConfig.FLAVOR, "API_VERSION_RESOURCE_VAL", "API_VERSION_VAL", "APK_URL", "APP_ACCEPT", "APP_CONTENT_TYPE", "APP_CONTENT_TYPE_VAL", "APP_DEVICE_ID", "APP_DEVICE_UUID", "APP_EHEAD", "APP_EVENTID", "APP_EXECUTION", "APP_HARDWARE_SERIAL_NO", "APP_ID", "APP_IMEI", "APP_KEY", "APP_KEY_VAL", "APP_LATITUDE", "APP_LOGIN", "APP_LONGITUDE", "APP_LT", "APP_MANUFACTURE", "APP_MODEL", "APP_MSGID", "APP_OS", "APP_OS_VERSION", "APP_PASSWORD", "APP_PHONE", "APP_PUSH_TOKEN", "APP_REDIRECTURL", "APP_SECRET", "APP_SECRET_VAL", "APP_SERVICE", "APP_SET_COOKIE", "APP_SUBMIT", "APP_TGC", "APP_TICKET", "APP_TICKET_EQUAL", "APP_TOKEN", "APP_USERNAME", "APP_VERSION", "APP_VERSION_MATRIX_KEY", "ASC", "CANCELED_ORDER", "CANCELLED", "CEK_ONGKIR_URL", "CHANGE_ENGLISH", "CHILD", "CLAIMED", "CODE_REQUEST_VERSION", "COMMUNICATION", "CS_NUMBER", "CURRENT_VERSION", "DESC", "DISABLED", "DISTRICT_ZIP_NAME", "DROPOFF", "EXCEED_PICKUP_TIME", "FLAGSHIP", "FORCE_UPDATE", BuildConfig.FLAVOR, "HANDED_OVER_SERAH", "INACTIVE", "INSERT", "IN_BACKGROUND", "IS_AWB_ROLL_ENABLED", "IS_DELIVERY_ENABLED", "IS_DOWNLOADING", "IS_PICKUP_ENABLED", "IS_UPDATE_AVAILABLE", "JOB_ID", "JUST_FINISHED_UPDATE", "LAST_USER", "LAST_VERSION", "MARKETPLACE_SOURCE", "MOU_URL", "NOT_CLAIMED", "OK", "ORDER_SETTING_STATE", "OUTLET", "OUT_OF_COVERAGE", "OVERDUE", "PARENT", "PAYMENT_SUCCESS", "PER_PARCEL_MARKETPLACE", "PLATFORM_BIZA", "PLATFORM_MAA", "PREFERENCE_DISTRICT_VERSION", "PREFERENCE_ORDER_VERSION", "PRICE", "PRICE_MISMATCH", "RATING_ENABLE", "RECIPIENT", "REMAINING", "RENT_PLACE_COMMISSION", "RESPONSE_CODE_SUCCESS", "RETURN", "SAKUAJA_UNDER_MIN_THRESHOLD", "SATRIA", "SELECTED_LANGUAGE", "SERVICE", "SHIPPER", "SOP_URL", "SOURCE_REQUEST_VERSION_KEY", "SOURCE_REQUEST_VERSION_VALUE", "SUBMISSION_AWB_ROLL", "SUBMISSION_TERMINATE_CONTRACT", "SUBMISSION_TUTUP_TOKO", "TNC_CONTRACT_TERMINATION", "TNC_TUTUP_TOKO", "TRUE", "UNKNOWN", "UPDATE", "UPDATE_LATER", "UPDATE_STATE", "VALIDATED", "WAITING_TIME", "mitraIcons", BuildConfig.FLAVOR, "getMitraIcons", "()Ljava/util/Map;", "nonAlphaNumeric", "Lkotlin/text/Regex;", "getNonAlphaNumeric", "()Lkotlin/text/Regex;", "common_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final Void a() {
            return Constants.f16515b;
        }

        public final Map<String, String> b() {
            return Constants.f16516c;
        }

        public final Regex c() {
            return Constants.f16517d;
        }
    }
}
