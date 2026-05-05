package id.anteraja.maa.service;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.k;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.aj;
import com.google.gson.f;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.R;
import id.anteraja.maa.agent.model.MaaUserResponse;
import id.anteraja.maa.agent.network.MaaGatewayApi;
import id.anteraja.maa.agent.view.ui.MaaRatingActivity;
import id.anteraja.maa.app.App;
import id.anteraja.maa.common.utils.DeviceUtil;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import id.anteraja.maa.model.MaaNotificationPayload;
import id.anteraja.maa.view.ui.MaaSakuajaNotificationDialogActivity;
import id.anteraja.maa.view.ui.MaaSplashActivity;
import io.b.d.d;
import java.util.HashMap;
import java.util.Random;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0016H\u0016J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0018\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010#\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010'\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0018\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lid/anteraja/maa/service/MaaFirebaseService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "()V", "api", "Lid/anteraja/maa/network/MaaMainApi;", "getApi", "()Lid/anteraja/maa/network/MaaMainApi;", "setApi", "(Lid/anteraja/maa/network/MaaMainApi;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "gatewayApi", "Lid/anteraja/maa/agent/network/MaaGatewayApi;", "getGatewayApi", "()Lid/anteraja/maa/agent/network/MaaGatewayApi;", "setGatewayApi", "(Lid/anteraja/maa/agent/network/MaaGatewayApi;)V", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "getPopupIntent", "Landroid/content/Intent;", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "onMessageReceived", BuildConfig.FLAVOR, "message", "onNewToken", "token", BuildConfig.FLAVOR, "onUpdateTokenFailed", "e", BuildConfig.FLAVOR, "onUpdateTokenSuccess", "response", "Lid/anteraja/maa/agent/model/MaaUserResponse;", "sendNotification", "showRatingScreen", "data", "Lid/anteraja/maa/model/MaaNotificationPayload;", "updateFcmToken", "updateToServer", "user", "Lid/anteraja/maa/db/service/model/MaaUser;", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MaaFirebaseService extends FirebaseMessagingService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaGatewayApi f16867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.a f16868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.b.b.b f16869d;

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void a(aj ajVar) {
        j.c(ajVar, "message");
        super.a(ajVar);
        MaaNotificationPayload maaNotificationPayload = (MaaNotificationPayload) new f().a(ajVar.a().get("data"), MaaNotificationPayload.class);
        if (n.a(maaNotificationPayload.getEvent(), "SAKUAJA_UNDER_MIN_THRESHOLD", false, 2, (Object) null)) {
            App.f16397c.a().startActivity(b(ajVar));
        }
        if (n.a(maaNotificationPayload.getEvent(), "PAYMENT_SUCCESS", false, 2, (Object) null) && com.d.a.a.a.a("RATING_ENABLE", false)) {
            Context contextA = App.f16397c.a();
            j.a((Object) maaNotificationPayload, "data");
            contextA.startActivity(a(maaNotificationPayload));
        }
        c(ajVar);
    }

    private final Intent a(MaaNotificationPayload maaNotificationPayload) {
        Intent intent = new Intent(App.f16397c.a(), (Class<?>) MaaRatingActivity.class);
        intent.putExtra("code", maaNotificationPayload.getCode());
        intent.setFlags(276824064);
        return intent;
    }

    public final Intent b(aj ajVar) {
        j.c(ajVar, "remoteMessage");
        Intent intent = new Intent(App.f16397c.a(), (Class<?>) MaaSakuajaNotificationDialogActivity.class);
        intent.putExtra("data", ajVar.a().get("data"));
        intent.setFlags(276824064);
        return intent;
    }

    private final void c(aj ajVar) {
        String strB;
        String strA;
        MaaFirebaseService maaFirebaseService = this;
        Intent intent = new Intent(maaFirebaseService, (Class<?>) MaaSplashActivity.class);
        intent.addFlags(335544320);
        intent.putExtra("data", ajVar.a().get("data"));
        PendingIntent activity = PendingIntent.getActivity(maaFirebaseService, 1008, intent, 1073741824);
        Uri defaultUri = RingtoneManager.getDefaultUri(2);
        k.e eVarE = new k.e(maaFirebaseService, "news").a(R.drawable.ic_notification_maa).e(getResources().getColor(R.color.colorAccent));
        aj.a aVarB = ajVar.b();
        k.e eVarA = eVarE.a((CharSequence) ((aVarB == null || (strA = aVarB.a()) == null) ? BuildConfig.FLAVOR : strA));
        aj.a aVarB2 = ajVar.b();
        k.e eVarA2 = eVarA.b((aVarB2 == null || (strB = aVarB2.b()) == null) ? BuildConfig.FLAVOR : strB).c(true).a(defaultUri).a(activity);
        Object systemService = getSystemService("notification");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.NotificationManager");
        }
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (Build.VERSION.SDK_INT >= 26) {
            notificationManager.createNotificationChannel(new NotificationChannel("news", "Default channel", 3));
        }
        notificationManager.notify(new Random().nextInt(100) + 1, eVarA2.b());
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void b(String str) {
        j.c(str, "token");
        super.b(str);
        FirebaseMessaging.a().a("all");
        c(str);
    }

    private final void c(String str) {
        MaaUser maaUserA = MaaUserRepository.f16690a.a().b().a();
        if (maaUserA != null) {
            j.a((Object) maaUserA, "it");
            a(maaUserA, str);
        }
    }

    private final void a(MaaUser maaUser, String str) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("phone", maaUser.getUserId());
        map2.put("pushToken", str);
        map2.put("deviceUuid", DeviceUtil.f16520b.a().getF16522d());
        MaaGatewayApi maaGatewayApi = this.f16867b;
        if (maaGatewayApi == null) {
            j.b("gatewayApi");
        }
        io.b.b.b bVarA = maaGatewayApi.b(map2, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(str), new b());
        this.f16869d = bVarA;
        io.b.b.a aVar = this.f16868c;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaUserResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements d<MaaUserResponse> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f16871b;

        a(String str) {
            this.f16871b = str;
        }

        @Override // io.b.d.d
        public final void a(MaaUserResponse maaUserResponse) {
            MaaFirebaseService maaFirebaseService = MaaFirebaseService.this;
            j.a((Object) maaUserResponse, "it");
            maaFirebaseService.a(maaUserResponse, this.f16871b);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaFirebaseService maaFirebaseService = MaaFirebaseService.this;
            j.a((Object) th, "it");
            maaFirebaseService.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaUserResponse maaUserResponse, String str) {
        if (j.a((Object) maaUserResponse.getStatus(), (Object) "200")) {
            App.f16397c.b().edit().putString("pushToken", str).apply();
            com.d.a.a.a.a("pushToken");
        }
    }
}
