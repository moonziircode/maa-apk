package id.anteraja.maa.view.ui;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.p;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.R;
import id.anteraja.maa.agent.view.ui.MaaChangePasswordActivity;
import id.anteraja.maa.agent.viewmodel.MaaSettingViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.common.utils.w;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0006\u0010\u0013\u001a\u00020\u0012J\u0012\u0010\u0014\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Lid/anteraja/maa/view/ui/MaaSettingActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/databinding/ActivityMaaSettingBinding;", "getBinding", "()Lid/anteraja/maa/databinding/ActivityMaaSettingBinding;", "setBinding", "(Lid/anteraja/maa/databinding/ActivityMaaSettingBinding;)V", "updateUrl", BuildConfig.FLAVOR, "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaSettingViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaSettingViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaSettingViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSettingActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.b.e f16918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaSettingViewModel f16919b;

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ae aeVarA = new ah(this).a(MaaSettingViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ingViewModel::class.java)");
        this.f16919b = (MaaSettingViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, R.layout.activity_maa_setting);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…out.activity_maa_setting)");
        id.anteraja.maa.b.e eVar = (id.anteraja.maa.b.e) viewDataBindingA;
        this.f16918a = eVar;
        if (eVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        eVar.a((p) this);
        id.anteraja.maa.b.e eVar2 = this.f16918a;
        if (eVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaSettingViewModel maaSettingViewModel = this.f16919b;
        if (maaSettingViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        eVar2.a(maaSettingViewModel);
        a();
        b();
    }

    public final void a() {
        MaaSettingViewModel maaSettingViewModel = this.f16919b;
        if (maaSettingViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSettingViewModel.b();
        id.anteraja.maa.b.e eVar = this.f16918a;
        if (eVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView = eVar.j;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvVersion");
        fontTextView.setText(CommonLib.f16471b.a().getString(R.string.maa_label_version, "2.2.2"));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaSettingActivity.this.onBackPressed();
        }
    }

    private final void b() {
        id.anteraja.maa.b.e eVar = this.f16918a;
        if (eVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        eVar.f16420c.setOnClickListener(new a());
        id.anteraja.maa.b.e eVar2 = this.f16918a;
        if (eVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        eVar2.f.setOnClickListener(new b());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaSettingActivity.this.startActivity(w.b(MaaSettingActivity.this, MaaChangePasswordActivity.class));
        }
    }
}
