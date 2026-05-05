package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.fb;
import id.anteraja.maa.agent.viewmodel.MaaProfileRsaViewModel;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000e\u001a\u00020\fJ\u0012\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0012\u001a\u00020\fH\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lid/anteraja/maa/agent/view/ui/ProfileDetailsRsaActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityProfileDetailsRsaBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityProfileDetailsRsaBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityProfileDetailsRsaBinding;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaProfileRsaViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ProfileDetailsRsaActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public fb f14133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MaaProfileRsaViewModel f14134b;

    public final void c() {
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaProfileRsaViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…RsaViewModel::class.java)");
        this.f14134b = (MaaProfileRsaViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.aL);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…vity_profile_details_rsa)");
        fb fbVar = (fb) viewDataBindingA;
        this.f14133a = fbVar;
        if (fbVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fbVar.a((androidx.lifecycle.p) this);
        fb fbVar2 = this.f14133a;
        if (fbVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaProfileRsaViewModel maaProfileRsaViewModel = this.f14134b;
        if (maaProfileRsaViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        fbVar2.a(maaProfileRsaViewModel);
        a();
        b();
        c();
    }

    public final void a() {
        MaaProfileRsaViewModel maaProfileRsaViewModel = this.f14134b;
        if (maaProfileRsaViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaProfileRsaViewModel.q();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ProfileDetailsRsaActivity.this.finish();
        }
    }

    public final void b() {
        fb fbVar = this.f14133a;
        if (fbVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fbVar.f11405d.setOnClickListener(new a());
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        MaaProfileRsaViewModel maaProfileRsaViewModel = this.f14134b;
        if (maaProfileRsaViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaProfileRsaViewModel.q();
    }
}
