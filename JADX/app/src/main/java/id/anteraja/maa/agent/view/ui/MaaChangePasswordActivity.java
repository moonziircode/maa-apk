package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.text.TextWatcher;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaChangePasswordViewModel;
import id.anteraja.maa.agent.viewmodel.MaaPartnerViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontButton;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\u0012\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u0016H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaChangePasswordActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaChangePasswordBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaChangePasswordBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaChangePasswordBinding;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaChangePasswordViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaChangePasswordViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaChangePasswordViewModel;)V", "viewModel2", "Lid/anteraja/maa/agent/viewmodel/MaaPartnerViewModel;", "getViewModel2", "()Lid/anteraja/maa/agent/viewmodel/MaaPartnerViewModel;", "setViewModel2", "(Lid/anteraja/maa/agent/viewmodel/MaaPartnerViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "showDialogSuccess", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaChangePasswordActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f13344d = new a(null);
    private static androidx.appcompat.app.c e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.x f13345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaChangePasswordViewModel f13346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaPartnerViewModel f13347c;

    public final id.anteraja.maa.agent.b.x a() {
        id.anteraja.maa.agent.b.x xVar = this.f13345a;
        if (xVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return xVar;
    }

    public final MaaChangePasswordViewModel b() {
        MaaChangePasswordViewModel maaChangePasswordViewModel = this.f13346b;
        if (maaChangePasswordViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaChangePasswordViewModel;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaChangePasswordActivity$Companion;", BuildConfig.FLAVOR, "()V", "dialog", "Landroidx/appcompat/app/AlertDialog;", "agent_release"}, k = 1, mv = {1, 1, 15})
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
        MaaChangePasswordActivity maaChangePasswordActivity = this;
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(maaChangePasswordActivity).a(MaaChangePasswordViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ordViewModel::class.java)");
        this.f13346b = (MaaChangePasswordViewModel) aeVarA;
        androidx.lifecycle.ae aeVarA2 = new androidx.lifecycle.ah(maaChangePasswordActivity).a(MaaPartnerViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA2, "ViewModelProvider(this).…nerViewModel::class.java)");
        this.f13347c = (MaaPartnerViewModel) aeVarA2;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.q);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…vity_maa_change_password)");
        id.anteraja.maa.agent.b.x xVar = (id.anteraja.maa.agent.b.x) viewDataBindingA;
        this.f13345a = xVar;
        if (xVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        xVar.a((androidx.lifecycle.p) this);
        id.anteraja.maa.agent.b.x xVar2 = this.f13345a;
        if (xVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaChangePasswordViewModel maaChangePasswordViewModel = this.f13346b;
        if (maaChangePasswordViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        xVar2.a(maaChangePasswordViewModel);
        id.anteraja.maa.agent.b.x xVar3 = this.f13345a;
        if (xVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontButton fontButton = xVar3.f12026d;
        kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnConfirm");
        fontButton.setEnabled(false);
        id.anteraja.maa.agent.b.x xVar4 = this.f13345a;
        if (xVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TextInputLayout textInputLayout = xVar4.n;
        kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilOldPass");
        textInputLayout.setEndIconVisible(false);
        id.anteraja.maa.agent.b.x xVar5 = this.f13345a;
        if (xVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TextInputLayout textInputLayout2 = xVar5.m;
        kotlin.jvm.internal.j.a((Object) textInputLayout2, "binding.tilNewPass");
        textInputLayout2.setEndIconVisible(false);
        id.anteraja.maa.agent.b.x xVar6 = this.f13345a;
        if (xVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TextInputLayout textInputLayout3 = xVar6.l;
        kotlin.jvm.internal.j.a((Object) textInputLayout3, "binding.tilConfirmNewPass");
        textInputLayout3.setEndIconVisible(false);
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
            MaaChangePasswordActivity.this.onBackPressed();
        }
    }

    private final void e() {
        id.anteraja.maa.agent.b.x xVar = this.f13345a;
        if (xVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        xVar.f12025c.setOnClickListener(new b());
        id.anteraja.maa.agent.b.x xVar2 = this.f13345a;
        if (xVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        xVar2.f12026d.setOnClickListener(new c());
        e eVar = new e();
        id.anteraja.maa.agent.b.x xVar3 = this.f13345a;
        if (xVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        e eVar2 = eVar;
        xVar3.k.addTextChangedListener(eVar2);
        id.anteraja.maa.agent.b.x xVar4 = this.f13345a;
        if (xVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        xVar4.j.addTextChangedListener(eVar2);
        id.anteraja.maa.agent.b.x xVar5 = this.f13345a;
        if (xVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        xVar5.i.addTextChangedListener(eVar2);
        d dVar = new d();
        id.anteraja.maa.agent.b.x xVar6 = this.f13345a;
        if (xVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TextInputEditText textInputEditText = xVar6.k;
        kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etOldPass");
        textInputEditText.setOnFocusChangeListener(dVar);
        id.anteraja.maa.agent.b.x xVar7 = this.f13345a;
        if (xVar7 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TextInputEditText textInputEditText2 = xVar7.j;
        kotlin.jvm.internal.j.a((Object) textInputEditText2, "binding.etNewPass");
        textInputEditText2.setOnFocusChangeListener(dVar);
        id.anteraja.maa.agent.b.x xVar8 = this.f13345a;
        if (xVar8 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TextInputEditText textInputEditText3 = xVar8.i;
        kotlin.jvm.internal.j.a((Object) textInputEditText3, "binding.etConfirmNewPass");
        textInputEditText3.setOnFocusChangeListener(dVar);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaChangePasswordActivity.this.b().o();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaChangePasswordActivity$bindViewEvent$textWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class e implements TextWatcher {
        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        e() {
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void afterTextChanged(android.text.Editable r8) {
            /*
                Method dump skipped, instruction units count: 355
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.MaaChangePasswordActivity.e.afterTextChanged(android.text.Editable):void");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            TextInputEditText textInputEditText = MaaChangePasswordActivity.this.a().k;
            kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etOldPass");
            String strValueOf = String.valueOf(textInputEditText.getText());
            TextInputEditText textInputEditText2 = MaaChangePasswordActivity.this.a().j;
            kotlin.jvm.internal.j.a((Object) textInputEditText2, "binding.etNewPass");
            String strValueOf2 = String.valueOf(textInputEditText2.getText());
            TextInputEditText textInputEditText3 = MaaChangePasswordActivity.this.a().i;
            kotlin.jvm.internal.j.a((Object) textInputEditText3, "binding.etConfirmNewPass");
            String strValueOf3 = String.valueOf(textInputEditText3.getText());
            if (strValueOf.length() > 0) {
                TextInputLayout textInputLayout = MaaChangePasswordActivity.this.a().n;
                kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilOldPass");
                textInputLayout.setError((CharSequence) null);
            }
            if (strValueOf2.length() > 0) {
                TextInputLayout textInputLayout2 = MaaChangePasswordActivity.this.a().m;
                kotlin.jvm.internal.j.a((Object) textInputLayout2, "binding.tilNewPass");
                textInputLayout2.setError((CharSequence) null);
            }
            if (strValueOf3.length() > 0) {
                TextInputLayout textInputLayout3 = MaaChangePasswordActivity.this.a().l;
                kotlin.jvm.internal.j.a((Object) textInputLayout3, "binding.tilConfirmNewPass");
                textInputLayout3.setError((CharSequence) null);
            }
            TextInputLayout textInputLayout4 = MaaChangePasswordActivity.this.a().n;
            kotlin.jvm.internal.j.a((Object) textInputLayout4, "binding.tilOldPass");
            textInputLayout4.setErrorEnabled(false);
            TextInputLayout textInputLayout5 = MaaChangePasswordActivity.this.a().m;
            kotlin.jvm.internal.j.a((Object) textInputLayout5, "binding.tilNewPass");
            textInputLayout5.setErrorEnabled(false);
            TextInputLayout textInputLayout6 = MaaChangePasswordActivity.this.a().l;
            kotlin.jvm.internal.j.a((Object) textInputLayout6, "binding.tilConfirmNewPass");
            textInputLayout6.setErrorEnabled(false);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "hasFocus", BuildConfig.FLAVOR, "onFocusChange"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z) {
            if (z) {
                TextInputLayout textInputLayout = MaaChangePasswordActivity.this.a().n;
                kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilOldPass");
                textInputLayout.setError((CharSequence) null);
                TextInputLayout textInputLayout2 = MaaChangePasswordActivity.this.a().n;
                kotlin.jvm.internal.j.a((Object) textInputLayout2, "binding.tilOldPass");
                textInputLayout2.setErrorEnabled(false);
                return;
            }
            TextInputLayout textInputLayout3 = MaaChangePasswordActivity.this.a().n;
            kotlin.jvm.internal.j.a((Object) textInputLayout3, "binding.tilOldPass");
            textInputLayout3.setError((CharSequence) null);
            TextInputLayout textInputLayout4 = MaaChangePasswordActivity.this.a().n;
            kotlin.jvm.internal.j.a((Object) textInputLayout4, "binding.tilOldPass");
            textInputLayout4.setErrorEnabled(false);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<String> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaChangePasswordActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaChangePasswordActivity.this.b().j().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void f() {
        MaaChangePasswordViewModel maaChangePasswordViewModel = this.f13346b;
        if (maaChangePasswordViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaChangePasswordActivity maaChangePasswordActivity = this;
        maaChangePasswordViewModel.j().a(maaChangePasswordActivity, new f());
        MaaChangePasswordViewModel maaChangePasswordViewModel2 = this.f13346b;
        if (maaChangePasswordViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaChangePasswordViewModel2.k().a(maaChangePasswordActivity, g.f13353a);
        MaaChangePasswordViewModel maaChangePasswordViewModel3 = this.f13346b;
        if (maaChangePasswordViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaChangePasswordViewModel3.l().a(maaChangePasswordActivity, new h());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f13353a = new g();

        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                androidx.appcompat.app.c cVar = MaaChangePasswordActivity.e;
                if (cVar == null) {
                    kotlin.jvm.internal.j.b("dialog");
                }
                cVar.show();
                return;
            }
            androidx.appcompat.app.c cVar2 = MaaChangePasswordActivity.e;
            if (cVar2 == null) {
                kotlin.jvm.internal.j.b("dialog");
            }
            cVar2.dismiss();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<Boolean> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaChangePasswordActivity.this.b().n();
                MaaChangePasswordActivity.this.g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        UiHelper uiHelper = UiHelper.f16652a;
        MaaChangePasswordActivity maaChangePasswordActivity = this;
        id.anteraja.maa.agent.b.x xVar = this.f13345a;
        if (xVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        CoordinatorLayout coordinatorLayout = xVar.h;
        kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
        uiHelper.a(maaChangePasswordActivity, coordinatorLayout, "Kata sandi berhasil diubah.");
    }
}
