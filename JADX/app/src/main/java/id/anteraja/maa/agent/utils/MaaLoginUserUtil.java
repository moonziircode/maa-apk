package id.anteraja.maa.agent.utils;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import c.m;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.Login;
import id.anteraja.maa.agent.model.MaaUserResponse;
import id.anteraja.maa.agent.model.PartnerInfo;
import id.anteraja.maa.agent.network.BackendService;
import id.anteraja.maa.agent.network.MaaCasApi;
import id.anteraja.maa.agent.network.MaaGatewayApi;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.model.Partner;
import id.anteraja.maa.db.service.model.Profile;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import id.anteraja.maa.db.service.repository.NonFirebaseNotifRepository;
import id.anteraja.maa.db.service.repository.PartnerRepository;
import id.anteraja.maa.db.service.repository.ProfileRepository;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.p;
import kotlin.v;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.utils.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\u0018\u0000 Q2\u00020\u0001:\u0001QB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0012JK\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\f2\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0016j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f`\u0017H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0018J/\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001dJa\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\"\u0010\"\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0016j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f`\u00172\"\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0016j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f`\u0017H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010$J\"\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0&2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J\u0010\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u001fH\u0002J\u0010\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020.H\u0002J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u0002000&2\u0006\u00101\u001a\u000200H\u0002J\u0016\u00102\u001a\u00020\n2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002JÇ\u0001\u00104\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010 \u001a\u00020!2\u0006\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020\f2\f\u00107\u001a\b\u0012\u0004\u0012\u000200082\f\u00109\u001a\b\u0012\u0004\u0012\u00020.082\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020;\u0018\u0001082\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\f082\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\f082\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\f082\u0006\u0010?\u001a\u00020\f2\u0006\u0010@\u001a\u00020\f2\u0006\u0010A\u001a\u00020\f2\u0006\u0010B\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f2\u0006\u0010D\u001a\u00020\f2\u0006\u0010E\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010FJ\u0010\u0010G\u001a\u00020\n2\u0006\u0010H\u001a\u00020;H\u0002J\b\u0010I\u001a\u00020\nH\u0002Jq\u0010J\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010 \u001a\u00020!2\u0006\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020\f2\u0006\u0010?\u001a\u00020\f2\u0006\u0010@\u001a\u00020\f2\u0006\u0010A\u001a\u00020\f2\u0006\u0010B\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f2\u0006\u0010D\u001a\u00020\f2\u0006\u0010E\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010KJ\u0010\u0010L\u001a\u00020\n2\u0006\u0010M\u001a\u00020\fH\u0002J?\u0010N\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010 \u001a\u00020!2\u0006\u00105\u001a\u00020\f2\u0006\u0010E\u001a\u00020\f2\u0006\u0010?\u001a\u00020\f2\u0006\u0010O\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010PR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006R"}, d2 = {"Lid/anteraja/maa/agent/utils/MaaLoginUserUtil;", BuildConfig.FLAVOR, "()V", "companion", "Lid/anteraja/maa/agent/utils/MaaLoginUserUtil$Companion;", "getCompanion", "()Lid/anteraja/maa/agent/utils/MaaLoginUserUtil$Companion;", "setCompanion", "(Lid/anteraja/maa/agent/utils/MaaLoginUserUtil$Companion;)V", "activateSpecialFeature", BuildConfig.FLAVOR, "partnerCode", BuildConfig.FLAVOR, "getHeaders", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "mCasApi", "Lid/anteraja/maa/agent/network/MaaCasApi;", "(Lid/anteraja/maa/agent/network/MaaCasApi;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTgc", "mLastCookie", "mParams", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Lid/anteraja/maa/agent/network/MaaCasApi;Ljava/lang/String;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTicket", "mTgc", "mService", "Lid/anteraja/maa/agent/network/BackendService;", "(Lid/anteraja/maa/agent/network/MaaCasApi;Ljava/lang/String;Lid/anteraja/maa/agent/network/BackendService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getToken", "Lid/anteraja/maa/agent/model/MaaUserResponse;", "mGatewayApi", "Lid/anteraja/maa/agent/network/MaaGatewayApi;", "mReqBody", "mReqHeaders", "(Lid/anteraja/maa/agent/network/MaaGatewayApi;Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertPackaging", "Landroidx/lifecycle/LiveData;", BuildConfig.FLAVOR, "Lid/anteraja/maa/db/service/model/MaaPackaging;", "mPackingSizes", "insertPartner", "mMitra", "insertProfile", "mProfile", "Lid/anteraja/maa/db/service/model/Profile;", "insertUser", "Lid/anteraja/maa/db/service/model/MaaUser;", "mUser", "invalidUserNameOrPassword", "response", "loginUser", "username", "password", "mUserOutlet", "Landroidx/lifecycle/MutableLiveData;", "mUserRekan", "mProgressRunning", BuildConfig.FLAVOR, "mErrorUsername", "mErrorPassword", "mErrorAuth", "deviceId", "hardwareSerialNo", "manufacture", "model", "os", "osVersion", "pushToken", "(Lid/anteraja/maa/agent/network/BackendService;Lid/anteraja/maa/agent/network/MaaCasApi;Lid/anteraja/maa/agent/network/MaaGatewayApi;Ljava/lang/String;Ljava/lang/String;Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/MutableLiveData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onProgressFinish", "hasToken", "onProgressStart", "tryToLoginUser", "(Lid/anteraja/maa/agent/network/BackendService;Lid/anteraja/maa/agent/network/MaaCasApi;Lid/anteraja/maa/agent/network/MaaGatewayApi;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unauthorized", "errInfo", "updatePushToken", "authToken", "(Lid/anteraja/maa/agent/network/MaaGatewayApi;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaLoginUserUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static BackendService f12715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static MaaCasApi f12716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static MaaGatewayApi f12717c;
    private static w<Boolean> i;
    private a e = f12718d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f12718d = new a(null);
    private static HashMap<String, String> f = new HashMap<>();
    private static w<MaaUser> g = new w<>();
    private static w<Profile> h = new w<>();
    private static w<String> j = new w<>();
    private static w<String> k = new w<>();
    private static w<String> l = new w<>();

    /* JADX INFO: renamed from: id.anteraja.maa.agent.utils.d$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*J\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010*J\u0006\u0010-\u001a\u00020.R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0017j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R \u0010%\u001a\b\u0012\u0004\u0012\u00020&0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$¨\u0006/"}, d2 = {"Lid/anteraja/maa/agent/utils/MaaLoginUserUtil$Companion;", BuildConfig.FLAVOR, "()V", "casApi", "Lid/anteraja/maa/agent/network/MaaCasApi;", "getCasApi", "()Lid/anteraja/maa/agent/network/MaaCasApi;", "setCasApi", "(Lid/anteraja/maa/agent/network/MaaCasApi;)V", "errorAuth", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "errorPassword", "errorUsername", "getwayApi", "Lid/anteraja/maa/agent/network/MaaGatewayApi;", "getGetwayApi", "()Lid/anteraja/maa/agent/network/MaaGatewayApi;", "setGetwayApi", "(Lid/anteraja/maa/agent/network/MaaGatewayApi;)V", "isProgressRunning", BuildConfig.FLAVOR, "params", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "service", "Lid/anteraja/maa/agent/network/BackendService;", "getService", "()Lid/anteraja/maa/agent/network/BackendService;", "setService", "(Lid/anteraja/maa/agent/network/BackendService;)V", "userOutlet", "Lid/anteraja/maa/db/service/model/MaaUser;", "getUserOutlet", "()Landroidx/lifecycle/MutableLiveData;", "setUserOutlet", "(Landroidx/lifecycle/MutableLiveData;)V", "userRekan", "Lid/anteraja/maa/db/service/model/Profile;", "getUserRekan", "setUserRekan", "getPertnerRepo", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/Partner;", "getUserRepo", "resetNotification", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final void a(BackendService backendService) {
            j.c(backendService, "<set-?>");
            MaaLoginUserUtil.f12715a = backendService;
        }

        public final void a(MaaCasApi maaCasApi) {
            j.c(maaCasApi, "<set-?>");
            MaaLoginUserUtil.f12716b = maaCasApi;
        }

        public final void a(MaaGatewayApi maaGatewayApi) {
            j.c(maaGatewayApi, "<set-?>");
            MaaLoginUserUtil.f12717c = maaGatewayApi;
        }

        public final w<MaaUser> a() {
            return MaaLoginUserUtil.g;
        }

        public final void a(w<MaaUser> wVar) {
            j.c(wVar, "<set-?>");
            MaaLoginUserUtil.g = wVar;
        }

        public final w<Profile> b() {
            return MaaLoginUserUtil.h;
        }

        public final void b(w<Profile> wVar) {
            j.c(wVar, "<set-?>");
            MaaLoginUserUtil.h = wVar;
        }

        public final int c() {
            return NonFirebaseNotifRepository.f16692a.a().c();
        }

        public final LiveData<MaaUser> d() {
            return MaaUserRepository.f16690a.a().a();
        }

        public final LiveData<Partner> e() {
            return PartnerRepository.f16694a.a().a();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.utils.d$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(b = "MaaLoginUserUtil.kt", c = {R.styleable.AppCompatTheme_listPreferredItemPaddingLeft, R.styleable.AppCompatTheme_ratingBarStyleSmall, R.styleable.AppCompatTheme_textAppearanceLargePopupMenu, R.styleable.AppCompatTheme_windowMinWidthMinor, 134}, d = "invokeSuspend", e = "id.anteraja.maa.agent.utils.MaaLoginUserUtil$tryToLoginUser$2")
    static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f12723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f12724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f12725c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f12726d;
        Object e;
        Object f;
        Object g;
        Object h;
        Object i;
        Object j;
        Object k;
        Object l;
        int m;
        int n;
        int o;
        final /* synthetic */ MaaCasApi q;
        final /* synthetic */ String r;
        final /* synthetic */ String s;
        final /* synthetic */ BackendService t;
        final /* synthetic */ String u;
        final /* synthetic */ MaaGatewayApi v;
        final /* synthetic */ String w;
        private CoroutineScope x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(MaaCasApi maaCasApi, String str, String str2, BackendService backendService, String str3, MaaGatewayApi maaGatewayApi, String str4, Continuation continuation) {
            super(2, continuation);
            this.q = maaCasApi;
            this.r = str;
            this.s = str2;
            this.t = backendService;
            this.u = str3;
            this.v = maaGatewayApi;
            this.w = str4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
            return ((c) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<v> a(Object obj, Continuation<?> continuation) {
            j.c(continuation, "completion");
            c cVar = MaaLoginUserUtil.this.new c(this.q, this.r, this.s, this.t, this.u, this.v, this.w, continuation);
            cVar.x = (CoroutineScope) obj;
            return cVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:109:0x0375  */
        /* JADX WARN: Removed duplicated region for block: B:112:0x037f  */
        /* JADX WARN: Removed duplicated region for block: B:126:0x03b4 A[Catch: Exception -> 0x01f1, TryCatch #3 {Exception -> 0x01f1, blocks: (B:104:0x0354, B:106:0x036a, B:108:0x0370, B:110:0x0376, B:137:0x03e3, B:139:0x03eb, B:141:0x03f1, B:143:0x0400, B:145:0x0406, B:146:0x0409, B:115:0x0385, B:117:0x038d, B:119:0x0395, B:121:0x039b, B:123:0x03aa, B:125:0x03b0, B:126:0x03b4, B:128:0x03bc, B:130:0x03c4, B:132:0x03ca, B:134:0x03d9, B:136:0x03df, B:76:0x02b4, B:78:0x02c4, B:80:0x02ca, B:82:0x02d6, B:83:0x02db, B:85:0x02e5, B:89:0x02f0, B:91:0x02f6, B:93:0x02fc, B:95:0x0306, B:97:0x0313, B:99:0x031f, B:101:0x0328, B:147:0x0410, B:55:0x01ea, B:61:0x01f9, B:49:0x01ad, B:51:0x01c2, B:63:0x0202, B:65:0x0208, B:67:0x0216, B:68:0x0219, B:70:0x022d, B:72:0x023b, B:148:0x042a), top: B:198:0x01ea }] */
        /* JADX WARN: Removed duplicated region for block: B:137:0x03e3 A[Catch: Exception -> 0x01f1, TryCatch #3 {Exception -> 0x01f1, blocks: (B:104:0x0354, B:106:0x036a, B:108:0x0370, B:110:0x0376, B:137:0x03e3, B:139:0x03eb, B:141:0x03f1, B:143:0x0400, B:145:0x0406, B:146:0x0409, B:115:0x0385, B:117:0x038d, B:119:0x0395, B:121:0x039b, B:123:0x03aa, B:125:0x03b0, B:126:0x03b4, B:128:0x03bc, B:130:0x03c4, B:132:0x03ca, B:134:0x03d9, B:136:0x03df, B:76:0x02b4, B:78:0x02c4, B:80:0x02ca, B:82:0x02d6, B:83:0x02db, B:85:0x02e5, B:89:0x02f0, B:91:0x02f6, B:93:0x02fc, B:95:0x0306, B:97:0x0313, B:99:0x031f, B:101:0x0328, B:147:0x0410, B:55:0x01ea, B:61:0x01f9, B:49:0x01ad, B:51:0x01c2, B:63:0x0202, B:65:0x0208, B:67:0x0216, B:68:0x0219, B:70:0x022d, B:72:0x023b, B:148:0x042a), top: B:198:0x01ea }] */
        /* JADX WARN: Removed duplicated region for block: B:147:0x0410 A[Catch: Exception -> 0x01f1, TryCatch #3 {Exception -> 0x01f1, blocks: (B:104:0x0354, B:106:0x036a, B:108:0x0370, B:110:0x0376, B:137:0x03e3, B:139:0x03eb, B:141:0x03f1, B:143:0x0400, B:145:0x0406, B:146:0x0409, B:115:0x0385, B:117:0x038d, B:119:0x0395, B:121:0x039b, B:123:0x03aa, B:125:0x03b0, B:126:0x03b4, B:128:0x03bc, B:130:0x03c4, B:132:0x03ca, B:134:0x03d9, B:136:0x03df, B:76:0x02b4, B:78:0x02c4, B:80:0x02ca, B:82:0x02d6, B:83:0x02db, B:85:0x02e5, B:89:0x02f0, B:91:0x02f6, B:93:0x02fc, B:95:0x0306, B:97:0x0313, B:99:0x031f, B:101:0x0328, B:147:0x0410, B:55:0x01ea, B:61:0x01f9, B:49:0x01ad, B:51:0x01c2, B:63:0x0202, B:65:0x0208, B:67:0x0216, B:68:0x0219, B:70:0x022d, B:72:0x023b, B:148:0x042a), top: B:198:0x01ea }] */
        /* JADX WARN: Removed duplicated region for block: B:158:0x0449  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x018b A[Catch: Exception -> 0x0440, TRY_LEAVE, TryCatch #0 {Exception -> 0x0440, blocks: (B:10:0x0053, B:15:0x0091, B:18:0x00b8, B:21:0x00cf, B:42:0x0183, B:44:0x018b, B:152:0x0439, B:24:0x00db, B:30:0x00fa, B:32:0x0102, B:34:0x011e, B:35:0x0121, B:37:0x0134, B:38:0x0137, B:27:0x00eb), top: B:194:0x0017 }] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x01ad A[Catch: Exception -> 0x01f1, TRY_ENTER, TryCatch #3 {Exception -> 0x01f1, blocks: (B:104:0x0354, B:106:0x036a, B:108:0x0370, B:110:0x0376, B:137:0x03e3, B:139:0x03eb, B:141:0x03f1, B:143:0x0400, B:145:0x0406, B:146:0x0409, B:115:0x0385, B:117:0x038d, B:119:0x0395, B:121:0x039b, B:123:0x03aa, B:125:0x03b0, B:126:0x03b4, B:128:0x03bc, B:130:0x03c4, B:132:0x03ca, B:134:0x03d9, B:136:0x03df, B:76:0x02b4, B:78:0x02c4, B:80:0x02ca, B:82:0x02d6, B:83:0x02db, B:85:0x02e5, B:89:0x02f0, B:91:0x02f6, B:93:0x02fc, B:95:0x0306, B:97:0x0313, B:99:0x031f, B:101:0x0328, B:147:0x0410, B:55:0x01ea, B:61:0x01f9, B:49:0x01ad, B:51:0x01c2, B:63:0x0202, B:65:0x0208, B:67:0x0216, B:68:0x0219, B:70:0x022d, B:72:0x023b, B:148:0x042a), top: B:198:0x01ea }] */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0200  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x02c4 A[Catch: Exception -> 0x01f1, TryCatch #3 {Exception -> 0x01f1, blocks: (B:104:0x0354, B:106:0x036a, B:108:0x0370, B:110:0x0376, B:137:0x03e3, B:139:0x03eb, B:141:0x03f1, B:143:0x0400, B:145:0x0406, B:146:0x0409, B:115:0x0385, B:117:0x038d, B:119:0x0395, B:121:0x039b, B:123:0x03aa, B:125:0x03b0, B:126:0x03b4, B:128:0x03bc, B:130:0x03c4, B:132:0x03ca, B:134:0x03d9, B:136:0x03df, B:76:0x02b4, B:78:0x02c4, B:80:0x02ca, B:82:0x02d6, B:83:0x02db, B:85:0x02e5, B:89:0x02f0, B:91:0x02f6, B:93:0x02fc, B:95:0x0306, B:97:0x0313, B:99:0x031f, B:101:0x0328, B:147:0x0410, B:55:0x01ea, B:61:0x01f9, B:49:0x01ad, B:51:0x01c2, B:63:0x0202, B:65:0x0208, B:67:0x0216, B:68:0x0219, B:70:0x022d, B:72:0x023b, B:148:0x042a), top: B:198:0x01ea }] */
        /* JADX WARN: Removed duplicated region for block: B:79:0x02c9  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x02d6 A[Catch: Exception -> 0x01f1, TryCatch #3 {Exception -> 0x01f1, blocks: (B:104:0x0354, B:106:0x036a, B:108:0x0370, B:110:0x0376, B:137:0x03e3, B:139:0x03eb, B:141:0x03f1, B:143:0x0400, B:145:0x0406, B:146:0x0409, B:115:0x0385, B:117:0x038d, B:119:0x0395, B:121:0x039b, B:123:0x03aa, B:125:0x03b0, B:126:0x03b4, B:128:0x03bc, B:130:0x03c4, B:132:0x03ca, B:134:0x03d9, B:136:0x03df, B:76:0x02b4, B:78:0x02c4, B:80:0x02ca, B:82:0x02d6, B:83:0x02db, B:85:0x02e5, B:89:0x02f0, B:91:0x02f6, B:93:0x02fc, B:95:0x0306, B:97:0x0313, B:99:0x031f, B:101:0x0328, B:147:0x0410, B:55:0x01ea, B:61:0x01f9, B:49:0x01ad, B:51:0x01c2, B:63:0x0202, B:65:0x0208, B:67:0x0216, B:68:0x0219, B:70:0x022d, B:72:0x023b, B:148:0x042a), top: B:198:0x01ea }] */
        /* JADX WARN: Removed duplicated region for block: B:85:0x02e5 A[Catch: Exception -> 0x01f1, TryCatch #3 {Exception -> 0x01f1, blocks: (B:104:0x0354, B:106:0x036a, B:108:0x0370, B:110:0x0376, B:137:0x03e3, B:139:0x03eb, B:141:0x03f1, B:143:0x0400, B:145:0x0406, B:146:0x0409, B:115:0x0385, B:117:0x038d, B:119:0x0395, B:121:0x039b, B:123:0x03aa, B:125:0x03b0, B:126:0x03b4, B:128:0x03bc, B:130:0x03c4, B:132:0x03ca, B:134:0x03d9, B:136:0x03df, B:76:0x02b4, B:78:0x02c4, B:80:0x02ca, B:82:0x02d6, B:83:0x02db, B:85:0x02e5, B:89:0x02f0, B:91:0x02f6, B:93:0x02fc, B:95:0x0306, B:97:0x0313, B:99:0x031f, B:101:0x0328, B:147:0x0410, B:55:0x01ea, B:61:0x01f9, B:49:0x01ad, B:51:0x01c2, B:63:0x0202, B:65:0x0208, B:67:0x0216, B:68:0x0219, B:70:0x022d, B:72:0x023b, B:148:0x042a), top: B:198:0x01ea }] */
        /* JADX WARN: Removed duplicated region for block: B:90:0x02f5  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x02fc A[Catch: Exception -> 0x01f1, TryCatch #3 {Exception -> 0x01f1, blocks: (B:104:0x0354, B:106:0x036a, B:108:0x0370, B:110:0x0376, B:137:0x03e3, B:139:0x03eb, B:141:0x03f1, B:143:0x0400, B:145:0x0406, B:146:0x0409, B:115:0x0385, B:117:0x038d, B:119:0x0395, B:121:0x039b, B:123:0x03aa, B:125:0x03b0, B:126:0x03b4, B:128:0x03bc, B:130:0x03c4, B:132:0x03ca, B:134:0x03d9, B:136:0x03df, B:76:0x02b4, B:78:0x02c4, B:80:0x02ca, B:82:0x02d6, B:83:0x02db, B:85:0x02e5, B:89:0x02f0, B:91:0x02f6, B:93:0x02fc, B:95:0x0306, B:97:0x0313, B:99:0x031f, B:101:0x0328, B:147:0x0410, B:55:0x01ea, B:61:0x01f9, B:49:0x01ad, B:51:0x01c2, B:63:0x0202, B:65:0x0208, B:67:0x0216, B:68:0x0219, B:70:0x022d, B:72:0x023b, B:148:0x042a), top: B:198:0x01ea }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x01e8 -> B:198:0x01ea). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x01f7 -> B:56:0x01ef). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object a(java.lang.Object r25) {
            /*
                Method dump skipped, instruction units count: 1333
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.utils.MaaLoginUserUtil.c.a(java.lang.Object):java.lang.Object");
        }
    }

    final /* synthetic */ Object a(BackendService backendService, MaaCasApi maaCasApi, MaaGatewayApi maaGatewayApi, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Continuation<? super v> continuation) {
        return kotlinx.coroutines.e.a(Dispatchers.b(), new c(maaCasApi, str, str2, backendService, str3, maaGatewayApi, str9, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        l.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(m<ResponseBody> mVar) {
        a(false);
        String strA = mVar.c().a("error");
        if (j.a((Object) strA, (Object) "AccountNotFoundException")) {
            j.b(CommonLib.f16471b.a().getString(b.l.ct));
        } else if (j.a((Object) strA, (Object) "FailedLoginException")) {
            k.b(CommonLib.f16471b.a().getString(b.l.l));
        }
    }

    final /* synthetic */ Object a(MaaCasApi maaCasApi, Continuation<? super m<ResponseBody>> continuation) {
        return maaCasApi.a("true", "emp").a(continuation);
    }

    final /* synthetic */ Object a(MaaCasApi maaCasApi, String str, HashMap<String, String> map, Continuation<? super m<ResponseBody>> continuation) {
        return maaCasApi.a("true", "emp", str, map).a(continuation);
    }

    final /* synthetic */ Object a(MaaCasApi maaCasApi, String str, BackendService backendService, Continuation<? super m<ResponseBody>> continuation) {
        return maaCasApi.b(str, backendService.a()).a(continuation);
    }

    final /* synthetic */ Object a(MaaGatewayApi maaGatewayApi, HashMap<String, String> map, HashMap<String, String> map2, Continuation<? super MaaUserResponse> continuation) {
        return maaGatewayApi.a(map, map2).a(continuation);
    }

    final /* synthetic */ Object a(MaaGatewayApi maaGatewayApi, String str, String str2, String str3, String str4, Continuation<? super m<ResponseBody>> continuation) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = map;
        map3.put("phone", str);
        map3.put("pushToken", str2);
        map3.put("deviceUuid", str3);
        HashMap map4 = map2;
        map4.put("token", str4);
        return maaGatewayApi.c(map3, map4).a(continuation);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.utils.d$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(b = "MaaLoginUserUtil.kt", c = {345}, d = "invokeSuspend", e = "id.anteraja.maa.agent.utils.MaaLoginUserUtil$loginUser$2")
    static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f12719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12720b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ BackendService f12722d;
        final /* synthetic */ MaaCasApi e;
        final /* synthetic */ MaaGatewayApi f;
        final /* synthetic */ w g;
        final /* synthetic */ w h;
        final /* synthetic */ w i;
        final /* synthetic */ w j;
        final /* synthetic */ w k;
        final /* synthetic */ w l;
        final /* synthetic */ String m;
        final /* synthetic */ String n;
        final /* synthetic */ String o;
        final /* synthetic */ String p;
        final /* synthetic */ String q;
        final /* synthetic */ String r;
        final /* synthetic */ String s;
        final /* synthetic */ String t;
        final /* synthetic */ String u;
        private CoroutineScope v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(BackendService backendService, MaaCasApi maaCasApi, MaaGatewayApi maaGatewayApi, w wVar, w wVar2, w wVar3, w wVar4, w wVar5, w wVar6, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Continuation continuation) {
            super(2, continuation);
            this.f12722d = backendService;
            this.e = maaCasApi;
            this.f = maaGatewayApi;
            this.g = wVar;
            this.h = wVar2;
            this.i = wVar3;
            this.j = wVar4;
            this.k = wVar5;
            this.l = wVar6;
            this.m = str;
            this.n = str2;
            this.o = str3;
            this.p = str4;
            this.q = str5;
            this.r = str6;
            this.s = str7;
            this.t = str8;
            this.u = str9;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
            return ((b) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<v> a(Object obj, Continuation<?> continuation) {
            j.c(continuation, "completion");
            b bVar = MaaLoginUserUtil.this.new b(this.f12722d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, continuation);
            bVar.v = (CoroutineScope) obj;
            return bVar;
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Object a(Object obj) {
            Object objA = kotlin.coroutines.intrinsics.b.a();
            int i = this.f12720b;
            if (i == 0) {
                p.a(obj);
                CoroutineScope coroutineScope = this.v;
                MaaLoginUserUtil.f12718d.a(this.f12722d);
                MaaLoginUserUtil.f12718d.a(this.e);
                MaaLoginUserUtil.f12718d.a(this.f);
                MaaLoginUserUtil.f12718d.a(this.g);
                MaaLoginUserUtil.f12718d.b(this.h);
                MaaLoginUserUtil.i = this.i;
                MaaLoginUserUtil.j = this.j;
                MaaLoginUserUtil.k = this.k;
                MaaLoginUserUtil.l = this.l;
                MaaLoginUserUtil maaLoginUserUtil = MaaLoginUserUtil.this;
                BackendService backendService = this.f12722d;
                MaaCasApi maaCasApi = this.e;
                MaaGatewayApi maaGatewayApi = this.f;
                String str = this.m;
                String str2 = this.n;
                String str3 = this.o;
                String str4 = this.p;
                String str5 = this.q;
                String str6 = this.r;
                String str7 = this.s;
                String str8 = this.t;
                String str9 = this.u;
                this.f12719a = coroutineScope;
                this.f12720b = 1;
                if (maaLoginUserUtil.a(backendService, maaCasApi, maaGatewayApi, str, str2, str3, str4, str5, str6, str7, str8, str9, this) == objA) {
                    return objA;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p.a(obj);
            }
            return v.f17480a;
        }
    }

    public final Object a(BackendService backendService, MaaCasApi maaCasApi, MaaGatewayApi maaGatewayApi, String str, String str2, w<MaaUser> wVar, w<Profile> wVar2, w<Boolean> wVar3, w<String> wVar4, w<String> wVar5, w<String> wVar6, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Continuation<? super v> continuation) {
        return kotlinx.coroutines.e.a(Dispatchers.b(), new b(backendService, maaCasApi, maaGatewayApi, wVar, wVar2, wVar3, wVar4, wVar5, wVar6, str, str2, str3, str4, str5, str6, str7, str8, str9, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        w<Boolean> wVar = i;
        if (wVar != null) {
            wVar.b(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        w<Boolean> wVar = i;
        if (wVar != null) {
            wVar.a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveData<MaaUser> a(MaaUser maaUser) {
        com.d.a.a.a.b("RATING_ENABLE", Boolean.parseBoolean(maaUser.getRatingEnabled()));
        return MaaUserRepository.f16690a.a().a(maaUser);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Profile profile) {
        ProfileRepository.f16696a.a().a(profile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaUserResponse maaUserResponse) {
        PartnerInfo partnerType;
        PartnerInfo partnerType2;
        PartnerInfo partnerType3;
        Login content = maaUserResponse.getContent();
        String nir = content != null ? content.getNir() : null;
        String agentStaffId = maaUserResponse.getContent().getAgentStaffId();
        String authToken = maaUserResponse.getContent().getAuthToken();
        Login content2 = maaUserResponse.getContent();
        String code = (content2 == null || (partnerType3 = content2.getPartnerType()) == null) ? null : partnerType3.getCode();
        Login content3 = maaUserResponse.getContent();
        String name = (content3 == null || (partnerType2 = content3.getPartnerType()) == null) ? null : partnerType2.getName();
        Login content4 = maaUserResponse.getContent();
        PartnerRepository.f16694a.a().a(new Partner(0, nir, agentStaffId, authToken, code, name, (content4 == null || (partnerType = content4.getPartnerType()) == null) ? null : partnerType.getDescription()));
    }

    public final void a(String str) {
        String cashEnabled;
        String cashEnabled2;
        j.c(str, "partnerCode");
        int iHashCode = str.hashCode();
        boolean z = true;
        if (iHashCode != -1558241561) {
            if (iHashCode == -1462189506 && str.equals("REKAN_SATRIA")) {
                com.d.a.a.a.b("JUST_FINISHED_UPDATE", false);
                return;
            }
        } else if (str.equals("REKAN_OUTLET")) {
            MaaUser maaUserA = g.a();
            if (maaUserA != null && (cashEnabled = maaUserA.getCashEnabled()) != null) {
                z = Boolean.parseBoolean(cashEnabled);
            }
            com.d.a.a.a.b("cashEnabled", z);
            com.d.a.a.a.b("JUST_FINISHED_UPDATE", false);
            return;
        }
        MaaUser maaUserA2 = g.a();
        if (maaUserA2 != null && (cashEnabled2 = maaUserA2.getCashEnabled()) != null) {
            z = Boolean.parseBoolean(cashEnabled2);
        }
        com.d.a.a.a.b("cashEnabled", z);
        com.d.a.a.a.b("JUST_FINISHED_UPDATE", false);
    }
}
