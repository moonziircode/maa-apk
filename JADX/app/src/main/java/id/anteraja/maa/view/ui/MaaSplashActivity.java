package id.anteraja.maa.view.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.x;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.R;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.db.service.model.MaaNotificationDb;
import id.anteraja.maa.db.service.repository.UserPreferenceRepository;
import id.anteraja.maa.model.MaaNotificationPayload;
import id.anteraja.maa.viewmodel.MaaSplashViewModel;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.v;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u0012\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J-\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001b2\u000e\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0016¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\u0010H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006$"}, d2 = {"Lid/anteraja/maa/view/ui/MaaSplashActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/databinding/ActivityMaaSplashBinding;", "getBinding", "()Lid/anteraja/maa/databinding/ActivityMaaSplashBinding;", "setBinding", "(Lid/anteraja/maa/databinding/ActivityMaaSplashBinding;)V", "viewModel", "Lid/anteraja/maa/viewmodel/MaaSplashViewModel;", "getViewModel", "()Lid/anteraja/maa/viewmodel/MaaSplashViewModel;", "setViewModel", "(Lid/anteraja/maa/viewmodel/MaaSplashViewModel;)V", "checkVersionMaa", BuildConfig.FLAVOR, "initViewModel", "isDataExist", BuildConfig.FLAVOR, "data", "Lid/anteraja/maa/model/MaaNotificationPayload;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onRequestPermissionsResult", "requestCode", BuildConfig.FLAVOR, "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "requestMultiplePermissions", "Companion", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSplashActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f16922c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f16923d = {"android.permission.READ_PHONE_STATE"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.b.g f16924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaSplashViewModel f16925b;

    public final id.anteraja.maa.b.g a() {
        id.anteraja.maa.b.g gVar = this.f16924a;
        if (gVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return gVar;
    }

    public final MaaSplashViewModel b() {
        MaaSplashViewModel maaSplashViewModel = this.f16925b;
        if (maaSplashViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaSplashViewModel;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/view/ui/MaaSplashActivity$Companion;", BuildConfig.FLAVOR, "()V", "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "[Ljava/lang/String;", "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(1024, 1024);
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, R.layout.activity_maa_splash);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…yout.activity_maa_splash)");
        this.f16924a = (id.anteraja.maa.b.g) viewDataBindingA;
        ae aeVarA = new ah(this).a(MaaSplashViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ashViewModel::class.java)");
        MaaSplashViewModel maaSplashViewModel = (MaaSplashViewModel) aeVarA;
        this.f16925b = maaSplashViewModel;
        if (maaSplashViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSplashViewModel.a(UserPreferenceRepository.f16698a.a(this));
        c();
        e();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements x<String> {
        b() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaSplashActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaSplashActivity.this.b().b().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
            new Handler().postDelayed(new Runnable() { // from class: id.anteraja.maa.view.ui.MaaSplashActivity.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    MaaSplashActivity.this.finish();
                }
            }, 5000L);
        }
    }

    private final void c() {
        MaaSplashViewModel maaSplashViewModel = this.f16925b;
        if (maaSplashViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaSplashActivity maaSplashActivity = this;
        maaSplashViewModel.b().a(maaSplashActivity, new b());
        MaaSplashViewModel maaSplashViewModel2 = this.f16925b;
        if (maaSplashViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSplashViewModel2.e().a(maaSplashActivity, new c());
        MaaSplashViewModel maaSplashViewModel3 = this.f16925b;
        if (maaSplashViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSplashViewModel3.c().a(maaSplashActivity, new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements x<String> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaSplashActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            kotlin.jvm.internal.j.a((Object) str, "it");
            uiHelper.a(viewD, str);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements x<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                Intent intent = new Intent(MaaSplashActivity.this, (Class<?>) MaaMainActivity.class);
                intent.addFlags(67108864);
                Intent intent2 = MaaSplashActivity.this.getIntent();
                kotlin.jvm.internal.j.a((Object) intent2, "intent");
                Bundle extras = intent2.getExtras();
                if (extras != null) {
                    try {
                        MaaNotificationPayload maaNotificationPayload = (MaaNotificationPayload) new com.google.gson.f().a(extras.getString("data", BuildConfig.FLAVOR), (Class) MaaNotificationPayload.class);
                        if (MaaSplashActivity.this.a(maaNotificationPayload)) {
                            StringUtils stringUtils = StringUtils.f16651a;
                            String timestamp = maaNotificationPayload.getTimestamp();
                            if (timestamp == null) {
                                kotlin.jvm.internal.j.a();
                            }
                            long time = stringUtils.a(timestamp, "yyyy-MM-dd'T'HH:mm:ss.SSSX", (Locale) null).getTime();
                            MaaSplashViewModel maaSplashViewModelB = MaaSplashActivity.this.b();
                            String code = maaNotificationPayload.getCode();
                            if (code == null) {
                                kotlin.jvm.internal.j.a();
                            }
                            if (maaSplashViewModelB.a(time, code)) {
                                v vVar = v.f17480a;
                            } else {
                                MaaSplashViewModel maaSplashViewModelB2 = MaaSplashActivity.this.b();
                                String title = maaNotificationPayload.getTitle();
                                if (title == null) {
                                    kotlin.jvm.internal.j.a();
                                }
                                String body = maaNotificationPayload.getBody();
                                if (body == null) {
                                    kotlin.jvm.internal.j.a();
                                }
                                String event = maaNotificationPayload.getEvent();
                                if (event == null) {
                                    kotlin.jvm.internal.j.a();
                                }
                                String type = maaNotificationPayload.getType();
                                if (type == null) {
                                    kotlin.jvm.internal.j.a();
                                }
                                String code2 = maaNotificationPayload.getCode();
                                if (code2 == null) {
                                    kotlin.jvm.internal.j.a();
                                }
                                String group = maaNotificationPayload.getGroup();
                                if (group == null) {
                                    kotlin.jvm.internal.j.a();
                                }
                                maaSplashViewModelB2.a(new MaaNotificationDb(0, title, body, event, type, code2, group, time, true, 1, null));
                                kotlin.jvm.internal.j.a((Object) intent.putExtra("actionTo", "notifikasi"), "i.putExtra(\"actionTo\", \"notifikasi\")");
                            }
                        } else {
                            v vVar2 = v.f17480a;
                        }
                    } catch (Exception e) {
                        d.a.a.a("TimberLog").c("Exception Parsing MaaNotificationPayload", new Object[0]);
                        d.a.a.a(">>>Exception notif").c(String.valueOf(e.getMessage()), new Object[0]);
                        v vVar3 = v.f17480a;
                    }
                }
                MaaSplashActivity.this.startActivity(intent);
                MaaSplashActivity.this.finish();
            }
        }
    }

    private final void d() {
        MaaSplashViewModel maaSplashViewModel = this.f16925b;
        if (maaSplashViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSplashViewModel.f();
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.c(permissions, "permissions");
        kotlin.jvm.internal.j.c(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != 1001) {
            return;
        }
        boolean z = false;
        if (!(grantResults.length == 0)) {
            int length = grantResults.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = true;
                    break;
                } else {
                    if (!(grantResults[i] == 0)) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            if (z) {
                d();
                return;
            }
        }
        UiHelper uiHelper = UiHelper.f16652a;
        id.anteraja.maa.b.g gVar = this.f16924a;
        if (gVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        View viewD = gVar.d();
        kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
        uiHelper.a(viewD, "Please allow the permission");
        finish();
    }

    private final void e() {
        ArrayList arrayList = new ArrayList();
        for (String str : f16923d) {
            if (androidx.core.content.a.b(this, str) != 0) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            d();
            return;
        }
        Object[] array = arrayList.toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        androidx.core.app.a.a(this, (String[]) array, 1001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(MaaNotificationPayload maaNotificationPayload) {
        if (maaNotificationPayload != null) {
            String title = maaNotificationPayload.getTitle();
            if (!(title == null || title.length() == 0)) {
                String body = maaNotificationPayload.getBody();
                if (!(body == null || body.length() == 0)) {
                    String timestamp = maaNotificationPayload.getTimestamp();
                    if (!(timestamp == null || timestamp.length() == 0)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
