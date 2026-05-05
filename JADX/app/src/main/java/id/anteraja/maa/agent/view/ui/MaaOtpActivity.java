package id.anteraja.maa.agent.view.ui;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import com.poovam.pinedittextfield.PinField;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.bx;
import id.anteraja.maa.agent.model.request.MaaVerifyOtpRequestBody;
import id.anteraja.maa.agent.viewmodel.MaaOtpViewModel;
import id.anteraja.maa.common.utils.SMSReceiver;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001(B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010\u001c\u001a\u00020\u001aH\u0002J\b\u0010\u001d\u001a\u00020\u001aH\u0002J\b\u0010\u001e\u001a\u00020\u001aH\u0002J\u0012\u0010\u001f\u001a\u00020\u001a2\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\u0010\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u000bH\u0016J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u000bH\u0016J\b\u0010&\u001a\u00020\u001aH\u0016J\b\u0010'\u001a\u00020\u001aH\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006)"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaOtpActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lid/anteraja/maa/common/utils/SMSReceiver$OTPReceiveListener;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaOtpBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaOtpBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaOtpBinding;)V", "nia", BuildConfig.FLAVOR, "getNia", "()Ljava/lang/String;", "setNia", "(Ljava/lang/String;)V", "starredEmail", "getStarredEmail", "setStarredEmail", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaOtpViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaOtpViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaOtpViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "countDownStart", "initOtp", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onOTPReceived", "otp", "onOTPReceivedError", "error", "onOTPTimeOut", "startSMSListener", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaOtpActivity extends androidx.appcompat.app.d implements SMSReceiver.a {
    public static final a e = new a(null);
    private static SMSReceiver f = new SMSReceiver();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bx f13654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaOtpViewModel f13655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f13657d;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "onSuccess"}, k = 3, mv = {1, 1, 15})
    static final class i<TResult> implements com.google.android.gms.j.h<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f13665a = new i();

        i() {
        }

        @Override // com.google.android.gms.j.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onSuccess(Void r1) {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/lang/Exception;", "onFailure"}, k = 3, mv = {1, 1, 15})
    static final class j implements com.google.android.gms.j.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f13666a = new j();

        j() {
        }

        @Override // com.google.android.gms.j.g
        public final void onFailure(Exception exc) {
            kotlin.jvm.internal.j.c(exc, "it");
        }
    }

    @Override // id.anteraja.maa.common.utils.SMSReceiver.a
    public void b(String str) {
        kotlin.jvm.internal.j.c(str, "error");
    }

    @Override // id.anteraja.maa.common.utils.SMSReceiver.a
    public void e() {
    }

    public final bx a() {
        bx bxVar = this.f13654a;
        if (bxVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return bxVar;
    }

    public final MaaOtpViewModel b() {
        MaaOtpViewModel maaOtpViewModel = this.f13655b;
        if (maaOtpViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaOtpViewModel;
    }

    public final String c() {
        String str = this.f13656c;
        if (str == null) {
            kotlin.jvm.internal.j.b("nia");
        }
        return str;
    }

    public final String d() {
        String str = this.f13657d;
        if (str == null) {
            kotlin.jvm.internal.j.b("starredEmail");
        }
        return str;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaOtpActivity$Companion;", BuildConfig.FLAVOR, "()V", "smsReceiver", "Lid/anteraja/maa/common/utils/SMSReceiver;", "getSmsReceiver", "()Lid/anteraja/maa/common/utils/SMSReceiver;", "setSmsReceiver", "(Lid/anteraja/maa/common/utils/SMSReceiver;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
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
        this.f13656c = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("starredEmail");
        if (stringExtra2 != null) {
            str = stringExtra2;
        }
        this.f13657d = str;
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaOtpViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…OtpViewModel::class.java)");
        this.f13655b = (MaaOtpViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.S);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte….layout.activity_maa_otp)");
        this.f13654a = (bx) viewDataBindingA;
        MaaOtpViewModel maaOtpViewModel = this.f13655b;
        if (maaOtpViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String str2 = this.f13657d;
        if (str2 == null) {
            kotlin.jvm.internal.j.b("starredEmail");
        }
        maaOtpViewModel.a(str2);
        MaaOtpViewModel maaOtpViewModel2 = this.f13655b;
        if (maaOtpViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String str3 = this.f13656c;
        if (str3 == null) {
            kotlin.jvm.internal.j.b("nia");
        }
        maaOtpViewModel2.c(str3);
        j();
        f();
        g();
        h();
        MaaOtpViewModel maaOtpViewModel3 = this.f13655b;
        if (maaOtpViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaOtpViewModel3.j();
    }

    private final void f() {
        bx bxVar = this.f13654a;
        if (bxVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView = bxVar.h;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftvNote");
        int i2 = b.l.aM;
        Object[] objArr = new Object[1];
        String str = this.f13657d;
        if (str == null) {
            kotlin.jvm.internal.j.b("starredEmail");
        }
        objArr[0] = str;
        fontTextView.setText(getString(i2, objArr));
        bx bxVar2 = this.f13654a;
        if (bxVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView2 = bxVar2.e;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftvBtnResend");
        fontTextView2.setVisibility(8);
        bx bxVar3 = this.f13654a;
        if (bxVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView3 = bxVar3.f;
        kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.ftvCounter");
        fontTextView3.setVisibility(8);
        bx bxVar4 = this.f13654a;
        if (bxVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView4 = bxVar4.f11291d;
        kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.ftvBtnCounter");
        fontTextView4.setVisibility(8);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaOtpActivity$bindViewEvent$1", "Lcom/poovam/pinedittextfield/PinField$OnTextCompleteListener;", "onTextComplete", BuildConfig.FLAVOR, "enteredText", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class b implements PinField.b {
        b() {
        }

        @Override // com.poovam.pinedittextfield.PinField.b
        public boolean a(String str) {
            kotlin.jvm.internal.j.c(str, "enteredText");
            MaaOtpActivity.this.b().a(new MaaVerifyOtpRequestBody(MaaOtpActivity.this.c(), str));
            return true;
        }
    }

    private final void g() {
        bx bxVar = this.f13654a;
        if (bxVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bxVar.j.setOnTextCompleteListener(new b());
        bx bxVar2 = this.f13654a;
        if (bxVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bxVar2.e.setOnClickListener(new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaOtpActivity.this.b().h();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<String> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaOtpActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaOtpActivity.this.b().f().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void h() {
        MaaOtpViewModel maaOtpViewModel = this.f13655b;
        if (maaOtpViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaOtpActivity maaOtpActivity = this;
        maaOtpViewModel.f().a(maaOtpActivity, new d());
        MaaOtpViewModel maaOtpViewModel2 = this.f13655b;
        if (maaOtpViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaOtpViewModel2.e().a(maaOtpActivity, new e());
        MaaOtpViewModel maaOtpViewModel3 = this.f13655b;
        if (maaOtpViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaOtpViewModel3.c().a(maaOtpActivity, new f());
        MaaOtpViewModel maaOtpViewModel4 = this.f13655b;
        if (maaOtpViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaOtpViewModel4.b().a(maaOtpActivity, new g());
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
                Intent intent = new Intent(MaaOtpActivity.this, (Class<?>) MaaResetPasswordActivity.class);
                intent.putExtra("nia", MaaOtpActivity.this.c());
                intent.putExtra("token", MaaOtpActivity.this.b().g());
                intent.addFlags(33554432);
                MaaOtpActivity.this.startActivity(intent);
                MaaOtpActivity.this.finish();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "result", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<String> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            FontTextView fontTextView = MaaOtpActivity.this.a().g;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftvErrorOtp");
            fontTextView.setText(str);
            if (kotlin.jvm.internal.j.a((Object) str, (Object) "system error")) {
                FontTextView fontTextView2 = MaaOtpActivity.this.a().e;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftvBtnResend");
                fontTextView2.setVisibility(0);
                FontTextView fontTextView3 = MaaOtpActivity.this.a().f;
                kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.ftvCounter");
                fontTextView3.setVisibility(8);
                FontTextView fontTextView4 = MaaOtpActivity.this.a().f11291d;
                kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.ftvBtnCounter");
                fontTextView4.setVisibility(8);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012&\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004 \u0005*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lkotlin/Pair;", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<Pair<? extends Boolean, ? extends Boolean>> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Pair<Boolean, Boolean> pair) {
            if (pair.a().booleanValue()) {
                FontTextView fontTextView = MaaOtpActivity.this.a().e;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftvBtnResend");
                fontTextView.setVisibility(8);
                FontTextView fontTextView2 = MaaOtpActivity.this.a().f;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftvCounter");
                fontTextView2.setVisibility(0);
                FontTextView fontTextView3 = MaaOtpActivity.this.a().f11291d;
                kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.ftvBtnCounter");
                fontTextView3.setVisibility(0);
                MaaOtpActivity.this.i();
                if (pair.b().booleanValue()) {
                    FontTextView fontTextView4 = MaaOtpActivity.this.a().h;
                    kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.ftvNote");
                    fontTextView4.setText(MaaOtpActivity.this.getString(b.l.aN, new Object[]{MaaOtpActivity.this.d()}));
                }
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaOtpActivity$countDownStart$1", "Landroid/os/CountDownTimer;", "onFinish", BuildConfig.FLAVOR, "onTick", "millisUntilFinished", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h extends CountDownTimer {
        h(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            FontTextView fontTextView = MaaOtpActivity.this.a().f11291d;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftvBtnCounter");
            fontTextView.setText(MaaOtpActivity.this.getString(b.l.aB, new Object[]{Long.valueOf(millisUntilFinished / ((long) com.a.a.a.k.DEFAULT_IMAGE_TIMEOUT_MS))}));
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            FontTextView fontTextView = MaaOtpActivity.this.a().e;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftvBtnResend");
            fontTextView.setVisibility(0);
            FontTextView fontTextView2 = MaaOtpActivity.this.a().f;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftvCounter");
            fontTextView2.setVisibility(8);
            FontTextView fontTextView3 = MaaOtpActivity.this.a().f11291d;
            kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.ftvBtnCounter");
            fontTextView3.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        new h(30000L, 1000L).start();
    }

    private final void j() {
        SMSReceiver sMSReceiver = f;
        if (sMSReceiver != null) {
            sMSReceiver.a(this);
        }
        com.google.android.gms.auth.api.a.b bVarA = com.google.android.gms.auth.api.a.a.a(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
        registerReceiver(f, intentFilter);
        com.google.android.gms.j.l<Void> lVarA = bVarA.a();
        lVarA.a(i.f13665a);
        lVarA.a(j.f13666a);
    }

    @Override // id.anteraja.maa.common.utils.SMSReceiver.a
    public void a(String str) {
        kotlin.jvm.internal.j.c(str, "otp");
        if (str.length() == 4) {
            bx bxVar = this.f13654a;
            if (bxVar == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            bxVar.j.setText(str);
        }
    }
}
