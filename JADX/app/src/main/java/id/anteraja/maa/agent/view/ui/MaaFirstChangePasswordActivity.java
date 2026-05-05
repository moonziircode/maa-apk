package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaChangePasswordViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\n\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\u0012\u0010\u0017\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0013H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaFirstChangePasswordActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaFirstChangePasswordBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaFirstChangePasswordBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaFirstChangePasswordBinding;)V", "dialogListener", "id/anteraja/maa/agent/view/ui/MaaFirstChangePasswordActivity$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/MaaFirstChangePasswordActivity$dialogListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaChangePasswordViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaChangePasswordViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaChangePasswordViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "showDialogSuccess", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaFirstChangePasswordActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f13587c = new a(null);
    private static androidx.appcompat.app.c e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.bi f13588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaChangePasswordViewModel f13589b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f13590d = new f();

    @Override // androidx.activity.b, android.app.Activity
    public void onBackPressed() {
    }

    public final id.anteraja.maa.agent.b.bi a() {
        id.anteraja.maa.agent.b.bi biVar = this.f13588a;
        if (biVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return biVar;
    }

    public final MaaChangePasswordViewModel b() {
        MaaChangePasswordViewModel maaChangePasswordViewModel = this.f13589b;
        if (maaChangePasswordViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaChangePasswordViewModel;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaFirstChangePasswordActivity$Companion;", BuildConfig.FLAVOR, "()V", "dialog", "Landroidx/appcompat/app/AlertDialog;", "agent_release"}, k = 1, mv = {1, 1, 15})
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
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaChangePasswordViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ordViewModel::class.java)");
        this.f13589b = (MaaChangePasswordViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.K);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…aa_first_change_password)");
        id.anteraja.maa.agent.b.bi biVar = (id.anteraja.maa.agent.b.bi) viewDataBindingA;
        this.f13588a = biVar;
        if (biVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        biVar.a((androidx.lifecycle.p) this);
        id.anteraja.maa.agent.b.bi biVar2 = this.f13588a;
        if (biVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaChangePasswordViewModel maaChangePasswordViewModel = this.f13589b;
        if (maaChangePasswordViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        biVar2.a(maaChangePasswordViewModel);
        d();
        e();
        f();
    }

    private final void d() {
        e = UiHelper.f16652a.b(this);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaFirstChangePasswordActivity.this.b().o();
        }
    }

    private final void e() {
        id.anteraja.maa.agent.b.bi biVar = this.f13588a;
        if (biVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        biVar.f11266c.setOnClickListener(new b());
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
            View viewD = MaaFirstChangePasswordActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaFirstChangePasswordActivity.this.b().j().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void f() {
        MaaChangePasswordViewModel maaChangePasswordViewModel = this.f13589b;
        if (maaChangePasswordViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaFirstChangePasswordActivity maaFirstChangePasswordActivity = this;
        maaChangePasswordViewModel.j().a(maaFirstChangePasswordActivity, new c());
        MaaChangePasswordViewModel maaChangePasswordViewModel2 = this.f13589b;
        if (maaChangePasswordViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaChangePasswordViewModel2.k().a(maaFirstChangePasswordActivity, d.f13593a);
        MaaChangePasswordViewModel maaChangePasswordViewModel3 = this.f13589b;
        if (maaChangePasswordViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaChangePasswordViewModel3.l().a(maaFirstChangePasswordActivity, new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f13593a = new d();

        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                androidx.appcompat.app.c cVar = MaaFirstChangePasswordActivity.e;
                if (cVar == null) {
                    kotlin.jvm.internal.j.b("dialog");
                }
                cVar.show();
                return;
            }
            androidx.appcompat.app.c cVar2 = MaaFirstChangePasswordActivity.e;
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
                MaaFirstChangePasswordActivity.this.b().n();
                MaaFirstChangePasswordActivity.this.g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        Integer numValueOf = Integer.valueOf(b.e.v);
        String string = getString(b.l.bw);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_msg_change_pass_success)");
        String string2 = getString(b.l.A);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_btn_ok)");
        id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : numValueOf, string, (32 & 16) != 0 ? "Yes" : string2, (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.f13590d);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaFirstChangePasswordActivity$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f implements CustomDialogListener {
        f() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaFirstChangePasswordActivity.this.getIntent().putExtra("hasChangePass", true);
                MaaFirstChangePasswordActivity maaFirstChangePasswordActivity = MaaFirstChangePasswordActivity.this;
                maaFirstChangePasswordActivity.setResult(-1, maaFirstChangePasswordActivity.getIntent());
                MaaFirstChangePasswordActivity.this.finish();
            }
        }
    }
}
