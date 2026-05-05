package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.CheckBox;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.eb;
import id.anteraja.maa.agent.viewmodel.MaaTutupTokoFormViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomNoIconDialogListener;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010\u001a\u001a\u00020\u0018J\u0012\u0010\u001b\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u0018H\u0002J\b\u0010\u001f\u001a\u00020\u0018H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaTerminateContractActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaTerminateContractFormBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaTerminateContractFormBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaTerminateContractFormBinding;)V", "dialogListener", "id/anteraja/maa/agent/view/ui/MaaTerminateContractActivity$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/MaaTerminateContractActivity$dialogListener$1;", "end", "Ljava/util/Date;", "getEnd", "()Ljava/util/Date;", "setEnd", "(Ljava/util/Date;)V", "start", "getStart", "setStart", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaTutupTokoFormViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setDefaultDate", "showSubmissionRejectedDialog", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaTerminateContractActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public eb f14004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MaaTutupTokoFormViewModel f14005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f14006c = new g();

    public final void b() {
    }

    public static final /* synthetic */ MaaTutupTokoFormViewModel a(MaaTerminateContractActivity maaTerminateContractActivity) {
        MaaTutupTokoFormViewModel maaTutupTokoFormViewModel = maaTerminateContractActivity.f14005b;
        if (maaTutupTokoFormViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaTutupTokoFormViewModel;
    }

    public final eb a() {
        eb ebVar = this.f14004a;
        if (ebVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return ebVar;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MaaTerminateContractActivity maaTerminateContractActivity = this;
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(maaTerminateContractActivity).a(MaaTutupTokoFormViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ormViewModel::class.java)");
        this.f14005b = (MaaTutupTokoFormViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.au);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…_terminate_contract_form)");
        eb ebVar = (eb) viewDataBindingA;
        this.f14004a = ebVar;
        if (ebVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ebVar.a((androidx.lifecycle.p) this);
        eb ebVar2 = this.f14004a;
        if (ebVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaTutupTokoFormViewModel maaTutupTokoFormViewModel = this.f14005b;
        if (maaTutupTokoFormViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        ebVar2.a(maaTutupTokoFormViewModel);
        androidx.lifecycle.ae aeVarA2 = new androidx.lifecycle.ah(maaTerminateContractActivity).a(MaaTutupTokoFormViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA2, "ViewModelProvider(this).…ormViewModel::class.java)");
        this.f14005b = (MaaTutupTokoFormViewModel) aeVarA2;
        b();
        c();
        d();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaTerminateContractActivity.a(MaaTerminateContractActivity.this).n()) {
                MaaTerminateContractActivity.a(MaaTerminateContractActivity.this).m();
            }
            UiHelper.f16652a.a((Activity) MaaTerminateContractActivity.this);
        }
    }

    public final void c() {
        eb ebVar = this.f14004a;
        if (ebVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ebVar.f11368d.setOnClickListener(new a());
        eb ebVar2 = this.f14004a;
        if (ebVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ebVar2.f11367c.setOnClickListener(new b());
        eb ebVar3 = this.f14004a;
        if (ebVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ebVar3.e.setOnClickListener(new c());
        eb ebVar4 = this.f14004a;
        if (ebVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ebVar4.f.setOnClickListener(new d());
        e();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaTerminateContractActivity.this.onBackPressed();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intent intentB = id.anteraja.maa.common.utils.w.b(MaaTerminateContractActivity.this, MaaSopWebViewActivity.class);
            intentB.putExtra("WebViewActivity.INTENT_WEBVIEW_URL", MaaTerminateContractActivity.a(MaaTerminateContractActivity.this).j().a());
            intentB.putExtra("titlePage", "Terminate Contract");
            MaaTerminateContractActivity.this.startActivity(intentB);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.lifecycle.w<Boolean> wVarK = MaaTerminateContractActivity.a(MaaTerminateContractActivity.this).k();
            CheckBox checkBox = MaaTerminateContractActivity.this.a().f;
            kotlin.jvm.internal.j.a((Object) checkBox, "binding.cbTnc");
            wVarK.b(Boolean.valueOf(checkBox.isChecked()));
        }
    }

    public final void d() {
        if (this.f14005b == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaTutupTokoFormViewModel maaTutupTokoFormViewModel = this.f14005b;
        if (maaTutupTokoFormViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaTutupTokoFormViewModel.o();
        MaaTutupTokoFormViewModel maaTutupTokoFormViewModel2 = this.f14005b;
        if (maaTutupTokoFormViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaTerminateContractActivity maaTerminateContractActivity = this;
        maaTutupTokoFormViewModel2.h().a(maaTerminateContractActivity, new e());
        MaaTutupTokoFormViewModel maaTutupTokoFormViewModel3 = this.f14005b;
        if (maaTutupTokoFormViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaTutupTokoFormViewModel3.b().a(maaTerminateContractActivity, new f());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<String> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaTerminateContractActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            uiHelper.a(viewD, str);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (!bool.booleanValue()) {
                MaaTerminateContractActivity.this.f();
            } else {
                MaaTerminateContractActivity.this.setResult(-1);
                MaaTerminateContractActivity.this.finish();
            }
        }
    }

    private final void e() {
        Calendar calendar = Calendar.getInstance();
        StringUtils stringUtils = StringUtils.f16651a;
        kotlin.jvm.internal.j.a((Object) calendar, "c");
        Date time = calendar.getTime();
        kotlin.jvm.internal.j.a((Object) time, "c.time");
        String strA = stringUtils.a(time, "dd/MM/yyyy", (Locale) null);
        MaaTutupTokoFormViewModel maaTutupTokoFormViewModel = this.f14005b;
        if (maaTutupTokoFormViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaTutupTokoFormViewModel.e().b(strA);
        MaaTutupTokoFormViewModel maaTutupTokoFormViewModel2 = this.f14005b;
        if (maaTutupTokoFormViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaTutupTokoFormViewModel2.f().b(strA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        SpannableString spannableString = new SpannableString(getString(b.l.bN));
        spannableString.setSpan(new StyleSpan(1), 0, 48, 33);
        String string = getString(b.l.C);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_btn_yes)");
        id.anteraja.maa.common.utils.m.a((Activity) this, false, (CharSequence) BuildConfig.FLAVOR, (CharSequence) spannableString, (32 & 16) != 0 ? "Yes" : string, (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, (CustomNoIconDialogListener) this.f14006c);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaTerminateContractActivity$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class g implements CustomNoIconDialogListener {
        g() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaTerminateContractActivity.this.setResult(-1);
                MaaTerminateContractActivity.this.finish();
            }
        }
    }
}
