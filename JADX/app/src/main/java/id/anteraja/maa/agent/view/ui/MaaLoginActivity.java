package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.bt;
import id.anteraja.maa.agent.viewmodel.MaaLoginViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomNoIconDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.model.Profile;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000O\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006*\u0001\f\u0018\u0000 $2\u00020\u0001:\u0001$B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0002J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\u0012\u0010\u0015\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J+\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016¢\u0006\u0002\u0010 J\b\u0010!\u001a\u00020\u0011H\u0002J\b\u0010\"\u001a\u00020\u0011H\u0002J\b\u0010#\u001a\u00020\u0011H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaLoginActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaLoginBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaLoginBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaLoginBinding;)V", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "rejectedListener", "id/anteraja/maa/agent/view/ui/MaaLoginActivity$rejectedListener$1", "Lid/anteraja/maa/agent/view/ui/MaaLoginActivity$rejectedListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaLoginViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onRequestPermissionsResult", "requestCode", BuildConfig.FLAVOR, "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "requestMultiplePermissions", "sendEventLog", "showDialogInfo", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaLoginActivity extends androidx.appcompat.app.d {
    private static androidx.appcompat.app.c f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bt f13632a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaaLoginViewModel f13633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FirebaseAnalytics f13634d;
    private final h e = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f13631b = new a(null);
    private static final String[] g = {"android.permission.READ_PHONE_STATE"};

    public static final /* synthetic */ MaaLoginViewModel b(MaaLoginActivity maaLoginActivity) {
        MaaLoginViewModel maaLoginViewModel = maaLoginActivity.f13633c;
        if (maaLoginViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaLoginViewModel;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\t"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaLoginActivity$Companion;", BuildConfig.FLAVOR, "()V", "dialog", "Landroidx/appcompat/app/AlertDialog;", "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "[Ljava/lang/String;", "agent_release"}, k = 1, mv = {1, 1, 15})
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
        this.f13634d = FirebaseAnalytics.getInstance(this);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaLoginViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ginViewModel::class.java)");
        this.f13633c = (MaaLoginViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.Q);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ayout.activity_maa_login)");
        bt btVar = (bt) viewDataBindingA;
        this.f13632a = btVar;
        if (btVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        btVar.a((androidx.lifecycle.p) this);
        bt btVar2 = this.f13632a;
        if (btVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaLoginViewModel maaLoginViewModel = this.f13633c;
        if (maaLoginViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        btVar2.a(maaLoginViewModel);
        b();
        c();
        d();
    }

    private final void b() {
        f();
        f = UiHelper.f16652a.b(this);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UiHelper.f16652a.a((Activity) MaaLoginActivity.this);
            MaaLoginActivity.this.e();
            MaaLoginActivity.b(MaaLoginActivity.this).n();
        }
    }

    private final void c() {
        bt btVar = this.f13632a;
        if (btVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        btVar.f11284c.setOnClickListener(new b());
        bt btVar2 = this.f13632a;
        if (btVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        btVar2.f11285d.setOnClickListener(new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaLoginActivity.this.startActivity(id.anteraja.maa.common.utils.w.b(MaaLoginActivity.this, MaaRequestOtpActivity.class));
        }
    }

    private final void d() {
        MaaLoginViewModel maaLoginViewModel = this.f13633c;
        if (maaLoginViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaLoginActivity maaLoginActivity = this;
        maaLoginViewModel.j().a(maaLoginActivity, new d());
        MaaLoginViewModel maaLoginViewModel2 = this.f13633c;
        if (maaLoginViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaLoginViewModel2.k().a(maaLoginActivity, new e());
        MaaLoginViewModel maaLoginViewModel3 = this.f13633c;
        if (maaLoginViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaLoginViewModel3.l().a(maaLoginActivity, new f());
        MaaLoginViewModel maaLoginViewModel4 = this.f13633c;
        if (maaLoginViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaLoginViewModel4.m().a(maaLoginActivity, g.f13640a);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<String> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                MaaLoginActivity.this.g();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "user", "Lid/anteraja/maa/db/service/model/MaaUser;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<MaaUser> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaUser maaUser) {
            if (maaUser != null) {
                MaaLoginActivity.b(MaaLoginActivity.this).o();
                Intent intent = new Intent(MaaLoginActivity.this, Class.forName("id.anteraja.maa.view.ui.MaaMainActivity"));
                intent.addFlags(335577088);
                MaaLoginActivity.this.startActivity(intent);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "user", "Lid/anteraja/maa/db/service/model/Profile;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<Profile> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Profile profile) {
            if (profile != null) {
                MaaLoginActivity.b(MaaLoginActivity.this).o();
                Intent intent = new Intent(MaaLoginActivity.this, Class.forName("id.anteraja.maa.view.ui.MaaMainActivity"));
                intent.addFlags(335577088);
                MaaLoginActivity.this.startActivity(intent);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f13640a = new g();

        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                androidx.appcompat.app.c cVar = MaaLoginActivity.f;
                if (cVar == null) {
                    kotlin.jvm.internal.j.b("dialog");
                }
                cVar.show();
                return;
            }
            androidx.appcompat.app.c cVar2 = MaaLoginActivity.f;
            if (cVar2 == null) {
                kotlin.jvm.internal.j.b("dialog");
            }
            cVar2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        Bundle bundle = new Bundle();
        MaaLoginViewModel maaLoginViewModel = this.f13633c;
        if (maaLoginViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("nia", maaLoginViewModel.f().a());
        FirebaseAnalytics firebaseAnalytics = this.f13634d;
        if (firebaseAnalytics != null) {
            firebaseAnalytics.a("log_in", bundle);
        }
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.c(permissions, "permissions");
        kotlin.jvm.internal.j.c(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != 1001) {
            return;
        }
        boolean z = true;
        if (!(grantResults.length == 0)) {
            int length = grantResults.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                } else {
                    if (grantResults[i] == -1) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            if (!z) {
                return;
            }
        }
        UiHelper uiHelper = UiHelper.f16652a;
        bt btVar = this.f13632a;
        if (btVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        View viewD = btVar.d();
        kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
        uiHelper.a(viewD, "Please allow the permission");
        finishAffinity();
    }

    private final void f() {
        ArrayList arrayList = new ArrayList();
        for (String str : g) {
            if (androidx.core.content.a.b(this, str) != 0) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            Object[] array = arrayList2.toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            androidx.core.app.a.a(this, (String[]) array, 1001);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        MaaLoginActivity maaLoginActivity = this;
        MaaLoginViewModel maaLoginViewModel = this.f13633c;
        if (maaLoginViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        id.anteraja.maa.common.utils.m.a((Activity) maaLoginActivity, false, (CharSequence) str, (CharSequence) String.valueOf(maaLoginViewModel.j().a()), "Tutup", BuildConfig.FLAVOR, true, (CustomNoIconDialogListener) this.e);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaLoginActivity$rejectedListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h implements CustomNoIconDialogListener {
        h() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            Button button2 = Button.YES;
        }
    }

    @Override // androidx.activity.b, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finishAffinity();
    }
}
