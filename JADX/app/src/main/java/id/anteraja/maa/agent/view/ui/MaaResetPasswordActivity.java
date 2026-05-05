package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.dd;
import id.anteraja.maa.agent.viewmodel.MaaResetPasswordViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\n\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\u0012\u0010\u0017\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0013H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaResetPasswordActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaResetPasswordBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaResetPasswordBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaResetPasswordBinding;)V", "dialogListener", "id/anteraja/maa/agent/view/ui/MaaResetPasswordActivity$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/MaaResetPasswordActivity$dialogListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaResetPasswordViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaResetPasswordViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaResetPasswordViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "showSuccessDialog", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaResetPasswordActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f13846c = new a(null);
    private static String e;
    private static String f;
    private static androidx.appcompat.app.c g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dd f13847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaResetPasswordViewModel f13848b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f13849d = new f();

    public final dd a() {
        dd ddVar = this.f13847a;
        if (ddVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return ddVar;
    }

    public final MaaResetPasswordViewModel b() {
        MaaResetPasswordViewModel maaResetPasswordViewModel = this.f13848b;
        if (maaResetPasswordViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaResetPasswordViewModel;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaResetPasswordActivity$Companion;", BuildConfig.FLAVOR, "()V", "dialog", "Landroidx/appcompat/app/AlertDialog;", "nia", BuildConfig.FLAVOR, "token", "agent_release"}, k = 1, mv = {1, 1, 15})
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
        String stringExtra = getIntent().getStringExtra("nia");
        String str = BuildConfig.FLAVOR;
        if (stringExtra == null) {
            stringExtra = BuildConfig.FLAVOR;
        }
        e = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("token");
        if (stringExtra2 != null) {
            str = stringExtra2;
        }
        f = str;
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaResetPasswordViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ordViewModel::class.java)");
        this.f13848b = (MaaResetPasswordViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.ai);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ivity_maa_reset_password)");
        dd ddVar = (dd) viewDataBindingA;
        this.f13847a = ddVar;
        if (ddVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ddVar.a((androidx.lifecycle.p) this);
        dd ddVar2 = this.f13847a;
        if (ddVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaResetPasswordViewModel maaResetPasswordViewModel = this.f13848b;
        if (maaResetPasswordViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        ddVar2.a(maaResetPasswordViewModel);
        MaaResetPasswordViewModel maaResetPasswordViewModel2 = this.f13848b;
        if (maaResetPasswordViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String str2 = e;
        if (str2 == null) {
            kotlin.jvm.internal.j.b("nia");
        }
        maaResetPasswordViewModel2.a(str2);
        MaaResetPasswordViewModel maaResetPasswordViewModel3 = this.f13848b;
        if (maaResetPasswordViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String str3 = f;
        if (str3 == null) {
            kotlin.jvm.internal.j.b("token");
        }
        maaResetPasswordViewModel3.c(str3);
        d();
        e();
        f();
    }

    private final void d() {
        g = UiHelper.f16652a.b(this);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UiHelper.f16652a.a((Activity) MaaResetPasswordActivity.this);
            MaaResetPasswordActivity.this.b().j();
        }
    }

    private final void e() {
        dd ddVar = this.f13847a;
        if (ddVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ddVar.f11327c.setOnClickListener(new b());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements androidx.lifecycle.x<String> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaResetPasswordActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaResetPasswordActivity.this.b().h().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void f() {
        MaaResetPasswordViewModel maaResetPasswordViewModel = this.f13848b;
        if (maaResetPasswordViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaResetPasswordActivity maaResetPasswordActivity = this;
        maaResetPasswordViewModel.h().a(maaResetPasswordActivity, new c());
        MaaResetPasswordViewModel maaResetPasswordViewModel2 = this.f13848b;
        if (maaResetPasswordViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaResetPasswordViewModel2.g().a(maaResetPasswordActivity, d.f13852a);
        MaaResetPasswordViewModel maaResetPasswordViewModel3 = this.f13848b;
        if (maaResetPasswordViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaResetPasswordViewModel3.i().a(maaResetPasswordActivity, new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f13852a = new d();

        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                androidx.appcompat.app.c cVar = MaaResetPasswordActivity.g;
                if (cVar == null) {
                    kotlin.jvm.internal.j.b("dialog");
                }
                cVar.show();
                return;
            }
            androidx.appcompat.app.c cVar2 = MaaResetPasswordActivity.g;
            if (cVar2 == null) {
                kotlin.jvm.internal.j.b("dialog");
            }
            cVar2.dismiss();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaResetPasswordActivity.this.g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        Integer numValueOf = Integer.valueOf(b.e.v);
        String string = getString(b.l.bK);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_msg_reset_password_success)");
        String string2 = getString(b.l.A);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_btn_ok)");
        id.anteraja.maa.common.utils.m.b(this, false, numValueOf, string, string2, BuildConfig.FLAVOR, false, this.f13849d);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaResetPasswordActivity$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f implements CustomDialogListener {
        f() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaResetPasswordActivity.this.setResult(-1);
                MaaResetPasswordActivity.this.finish();
            }
        }
    }

    @Override // androidx.activity.b, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        UiHelper.f16652a.a((Activity) this);
    }
}
