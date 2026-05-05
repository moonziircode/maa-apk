package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.db;
import id.anteraja.maa.agent.viewmodel.MaaRequestOtpViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\n\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\u000fH\u0002J\"\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u0012\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\u0010\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaRequestOtpActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaRequestOtpBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaRequestOtpBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaRequestOtpBinding;)V", "confirmListener", "id/anteraja/maa/agent/view/ui/MaaRequestOtpActivity$confirmListener$1", "Lid/anteraja/maa/agent/view/ui/MaaRequestOtpActivity$confirmListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaRequestOtpViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "showDialogSuccess", "starredEmail", BuildConfig.FLAVOR, "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaRequestOtpActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f13837b = new a(null);
    private static androidx.appcompat.app.c e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public db f13838a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaaRequestOtpViewModel f13839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f13840d = new f();

    public static final /* synthetic */ MaaRequestOtpViewModel a(MaaRequestOtpActivity maaRequestOtpActivity) {
        MaaRequestOtpViewModel maaRequestOtpViewModel = maaRequestOtpActivity.f13839c;
        if (maaRequestOtpViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaRequestOtpViewModel;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaRequestOtpActivity$Companion;", BuildConfig.FLAVOR, "()V", "dialog", "Landroidx/appcompat/app/AlertDialog;", "agent_release"}, k = 1, mv = {1, 1, 15})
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
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaRequestOtpViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…OtpViewModel::class.java)");
        this.f13839c = (MaaRequestOtpViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.ah);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…activity_maa_request_otp)");
        db dbVar = (db) viewDataBindingA;
        this.f13838a = dbVar;
        if (dbVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dbVar.a((androidx.lifecycle.p) this);
        db dbVar2 = this.f13838a;
        if (dbVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaRequestOtpViewModel maaRequestOtpViewModel = this.f13839c;
        if (maaRequestOtpViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        dbVar2.a(maaRequestOtpViewModel);
        b();
        c();
        d();
    }

    private final void b() {
        e = UiHelper.f16652a.b(this);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UiHelper.f16652a.a((Activity) MaaRequestOtpActivity.this);
            MaaRequestOtpActivity.a(MaaRequestOtpActivity.this).g();
        }
    }

    private final void c() {
        db dbVar = this.f13838a;
        if (dbVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dbVar.f11325d.setOnClickListener(new b());
        db dbVar2 = this.f13838a;
        if (dbVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dbVar2.f11324c.setOnClickListener(new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRequestOtpActivity.this.finish();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f13843a = new d();

        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                androidx.appcompat.app.c cVar = MaaRequestOtpActivity.e;
                if (cVar == null) {
                    kotlin.jvm.internal.j.b("dialog");
                }
                cVar.show();
                return;
            }
            androidx.appcompat.app.c cVar2 = MaaRequestOtpActivity.e;
            if (cVar2 == null) {
                kotlin.jvm.internal.j.b("dialog");
            }
            cVar2.dismiss();
        }
    }

    private final void d() {
        MaaRequestOtpViewModel maaRequestOtpViewModel = this.f13839c;
        if (maaRequestOtpViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaRequestOtpActivity maaRequestOtpActivity = this;
        maaRequestOtpViewModel.e().a(maaRequestOtpActivity, d.f13843a);
        MaaRequestOtpViewModel maaRequestOtpViewModel2 = this.f13839c;
        if (maaRequestOtpViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRequestOtpViewModel2.f().a(maaRequestOtpActivity, new e());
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
                MaaRequestOtpActivity maaRequestOtpActivity = MaaRequestOtpActivity.this;
                maaRequestOtpActivity.a(MaaRequestOtpActivity.a(maaRequestOtpActivity).i());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        Integer numValueOf = Integer.valueOf(b.e.v);
        String string = getString(b.l.bH, new Object[]{str});
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_msg_otp_sent, starredEmail)");
        String string2 = getString(b.l.D);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_button_close)");
        id.anteraja.maa.common.utils.m.b(this, false, numValueOf, string, string2, BuildConfig.FLAVOR, false, this.f13840d);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaRequestOtpActivity$confirmListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f implements CustomDialogListener {
        f() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (aj.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            Intent intentC = id.anteraja.maa.common.utils.w.c(MaaRequestOtpActivity.this, MaaOtpActivity.class);
            intentC.putExtra("nia", MaaRequestOtpActivity.a(MaaRequestOtpActivity.this).h());
            intentC.putExtra("starredEmail", MaaRequestOtpActivity.a(MaaRequestOtpActivity.this).i());
            MaaRequestOtpActivity.this.startActivityForResult(intentC, 1003);
        }
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1003 && resultCode == -1) {
            finish();
        }
    }
}
