package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.DatePicker;
import androidx.databinding.ViewDataBinding;
import com.esafirm.imagepicker.model.Image;
import com.google.android.material.textfield.TextInputEditText;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.dp;
import id.anteraja.maa.agent.viewmodel.MaaSetorCashViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.CustomNoIconDialogListener;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.db.service.model.MaaPackaging;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0093\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t*\u0005\u000f\u0012\u0015 %\u0018\u0000 G2\u00020\u0001:\u0001GB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020*H\u0002J\u0006\u0010,\u001a\u00020*J\b\u0010-\u001a\u00020*H\u0002J\u0012\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020\u001eH\u0002J\b\u00101\u001a\u00020*H\u0002J\b\u00102\u001a\u00020*H\u0002J\"\u00103\u001a\u00020*2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002052\b\u00107\u001a\u0004\u0018\u000108H\u0014J\u0012\u00109\u001a\u00020*2\b\u0010:\u001a\u0004\u0018\u00010;H\u0014J\b\u0010<\u001a\u00020*H\u0014J\u0016\u0010=\u001a\u00020*2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001e0?H\u0002J\b\u0010@\u001a\u00020*H\u0002J\u0006\u0010A\u001a\u00020*J\b\u0010B\u001a\u00020*H\u0002J\b\u0010C\u001a\u00020*H\u0002J\u0010\u0010D\u001a\u00020*2\u0006\u0010E\u001a\u00020\u001eH\u0002J\b\u0010F\u001a\u00020*H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001aj\b\u0012\u0004\u0012\u00020\u001e`\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0#X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0004\n\u0002\u0010&R\u000e\u0010'\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaSetorCashActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaSetorCashBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaSetorCashBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaSetorCashBinding;)V", "c", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "datePickerListener", "Landroid/app/DatePickerDialog$OnDateSetListener;", "dialogListener", "id/anteraja/maa/agent/view/ui/MaaSetorCashActivity$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/MaaSetorCashActivity$dialogListener$1;", "failedListener", "id/anteraja/maa/agent/view/ui/MaaSetorCashActivity$failedListener$1", "Lid/anteraja/maa/agent/view/ui/MaaSetorCashActivity$failedListener$1;", "itemValueTextWatcher", "id/anteraja/maa/agent/view/ui/MaaSetorCashActivity$itemValueTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/MaaSetorCashActivity$itemValueTextWatcher$1;", "maxDate", "Ljava/util/Date;", "packagingList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/db/service/model/MaaPackaging;", "Lkotlin/collections/ArrayList;", "postalCodeList", BuildConfig.FLAVOR, "saveAddressListener", "id/anteraja/maa/agent/view/ui/MaaSetorCashActivity$saveAddressListener$1", "Lid/anteraja/maa/agent/view/ui/MaaSetorCashActivity$saveAddressListener$1;", "spinnerArrayAdapter", "Landroid/widget/ArrayAdapter;", "successListener", "id/anteraja/maa/agent/view/ui/MaaSetorCashActivity$successListener$1", "Lid/anteraja/maa/agent/view/ui/MaaSetorCashActivity$successListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaSetorCashViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "calendarConf", "confirmSetorCash", "getCacheImagePath", "Landroid/net/Uri;", "fileName", "initCamera", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "populatePostalCodeList", "list", BuildConfig.FLAVOR, "refreshPostalCodeList", "setCurrentTime", "showDialogFailed", "showMinTresholdAlert", "showPopupInfo", "info", "takeCameraImage", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSetorCashActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f13927b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dp f13928a;
    private MaaSetorCashViewModel e;
    private Date f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<String> f13929c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<MaaPackaging> f13930d = new ArrayList<>();
    private Calendar g = Calendar.getInstance();
    private final o h = new o();
    private final DatePickerDialog.OnDateSetListener i = new m();
    private final r j = new r();
    private final q k = new q();
    private final n l = new n();
    private final s m = new s();

    private final void g() {
    }

    public static final /* synthetic */ MaaSetorCashViewModel a(MaaSetorCashActivity maaSetorCashActivity) {
        MaaSetorCashViewModel maaSetorCashViewModel = maaSetorCashActivity.e;
        if (maaSetorCashViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaSetorCashViewModel;
    }

    public final dp a() {
        dp dpVar = this.f13928a;
        if (dpVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return dpVar;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaSetorCashActivity$Companion;", BuildConfig.FLAVOR, "()V", "KTP_REQUEST_CODE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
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
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaSetorCashViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ashViewModel::class.java)");
        this.e = (MaaSetorCashViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.ao);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte….activity_maa_setor_cash)");
        dp dpVar = (dp) viewDataBindingA;
        this.f13928a = dpVar;
        if (dpVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dpVar.a((androidx.lifecycle.p) this);
        dp dpVar2 = this.f13928a;
        if (dpVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaSetorCashViewModel maaSetorCashViewModel = this.e;
        if (maaSetorCashViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        dpVar2.a(maaSetorCashViewModel);
        d();
        e();
        f();
    }

    private final void d() {
        MaaSetorCashViewModel maaSetorCashViewModel = this.e;
        if (maaSetorCashViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSetorCashViewModel.o().b(Double.valueOf(getIntent().getDoubleExtra("initialCashInPlace", 0.0d)));
        MaaSetorCashViewModel maaSetorCashViewModel2 = this.e;
        if (maaSetorCashViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSetorCashViewModel2.p().b(Double.valueOf(getIntent().getDoubleExtra("curCashBalance", 0.0d)));
        a(new ArrayList());
        g();
        b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaSetorCashActivity.this.onBackPressed();
            UiHelper.f16652a.a((Activity) MaaSetorCashActivity.this);
        }
    }

    private final void e() {
        dp dpVar = this.f13928a;
        if (dpVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dpVar.f11345c.setOnClickListener(new b());
        dp dpVar2 = this.f13928a;
        if (dpVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dpVar2.f11346d.setOnClickListener(new c());
        dp dpVar3 = this.f13928a;
        if (dpVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dpVar3.l.setOnClickListener(new d());
        dp dpVar4 = this.f13928a;
        if (dpVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dpVar4.e.setOnClickListener(new e());
        dp dpVar5 = this.f13928a;
        if (dpVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dpVar5.f.setOnClickListener(new f());
        dp dpVar6 = this.f13928a;
        if (dpVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dpVar6.i.setOnClickListener(new g());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaSetorCashActivity.this.c();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaSetorCashActivity.this.c();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaSetorCashActivity.a(MaaSetorCashActivity.this).z()) {
                MaaSetorCashActivity.this.i();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaSetorCashActivity.this.k();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaSetorCashActivity.a(MaaSetorCashActivity.this).r().a() != null) {
                MaaSetorCashActivity.a(MaaSetorCashActivity.this).y();
            }
        }
    }

    private final void f() {
        MaaSetorCashViewModel maaSetorCashViewModel = this.e;
        if (maaSetorCashViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaSetorCashActivity maaSetorCashActivity = this;
        maaSetorCashViewModel.r().a(maaSetorCashActivity, new h());
        MaaSetorCashViewModel maaSetorCashViewModel2 = this.e;
        if (maaSetorCashViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSetorCashViewModel2.g().a(maaSetorCashActivity, new i());
        MaaSetorCashViewModel maaSetorCashViewModel3 = this.e;
        if (maaSetorCashViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSetorCashViewModel3.q().a(maaSetorCashActivity, new j());
        MaaSetorCashViewModel maaSetorCashViewModel4 = this.e;
        if (maaSetorCashViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSetorCashViewModel4.t().a(maaSetorCashActivity, new k());
        MaaSetorCashViewModel maaSetorCashViewModel5 = this.e;
        if (maaSetorCashViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSetorCashViewModel5.h().a(maaSetorCashActivity, new l());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lcom/esafirm/imagepicker/model/Image;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<Image> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Image image) {
            if (image != null) {
                MaaSetorCashActivity.a(MaaSetorCashActivity.this).a((Context) MaaSetorCashActivity.this);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements androidx.lifecycle.x<String> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaSetorCashActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaSetorCashActivity.a(MaaSetorCashActivity.this).g().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements androidx.lifecycle.x<Boolean> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaSetorCashActivity.this.j();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements androidx.lifecycle.x<String> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            MaaSetorCashActivity.this.a(str);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements androidx.lifecycle.x<String> {
        l() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            MaaSetorCashActivity.this.h();
        }
    }

    public final void b() {
        dp dpVar = this.f13928a;
        if (dpVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TextInputEditText textInputEditText = dpVar.l;
        kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etDate");
        Editable text = textInputEditText.getText();
        if (!(text == null || text.length() == 0)) {
            try {
                StringUtils stringUtils = StringUtils.f16651a;
                dp dpVar2 = this.f13928a;
                if (dpVar2 == null) {
                    kotlin.jvm.internal.j.b("binding");
                }
                TextInputEditText textInputEditText2 = dpVar2.l;
                kotlin.jvm.internal.j.a((Object) textInputEditText2, "binding.etDate");
                Date dateA = stringUtils.a(String.valueOf(textInputEditText2.getText()), "dd-MM-yyyy", (Locale) null);
                Calendar calendar = this.g;
                kotlin.jvm.internal.j.a((Object) calendar, "c");
                calendar.setTime(dateA);
            } catch (Exception e2) {
                String message = e2.getMessage();
                if (message == null) {
                    message = "unknown error";
                }
                Log.e("Parse datepicker", message);
            }
        }
        Calendar calendar2 = this.g;
        kotlin.jvm.internal.j.a((Object) calendar2, "c");
        this.f = calendar2.getTime();
    }

    public final void c() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(this, this.i, this.g.get(1), this.g.get(2), this.g.get(5));
        DatePicker datePicker = datePickerDialog.getDatePicker();
        kotlin.jvm.internal.j.a((Object) datePicker, "startDatePicker.datePicker");
        datePicker.setMaxDate(System.currentTimeMillis());
        datePickerDialog.show();
    }

    private final void a(List<String> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        this.f13929c = arrayList;
        arrayList.add(getString(b.l.f11215a));
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f13929c.add(list.get(i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        MaaSetorCashActivity maaSetorCashActivity = this;
        MaaSetorCashViewModel maaSetorCashViewModel = this.e;
        if (maaSetorCashViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String strA = maaSetorCashViewModel.h().a();
        if (strA == null) {
            strA = "Request Failed";
        }
        id.anteraja.maa.common.utils.m.a((Activity) maaSetorCashActivity, false, (CharSequence) str, (CharSequence) strA, "Tutup", BuildConfig.FLAVOR, true, (CustomNoIconDialogListener) this.h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        MaaSetorCashActivity maaSetorCashActivity = this;
        StringBuilder sb = new StringBuilder();
        sb.append("Setor cash ");
        MaaSetorCashViewModel maaSetorCashViewModel = this.e;
        if (maaSetorCashViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        sb.append(maaSetorCashViewModel.k().a());
        sb.append(" ?");
        id.anteraja.maa.common.utils.m.c(maaSetorCashActivity, true, null, sb.toString(), "Ya", "Batal", false, this.j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        Integer numValueOf = Integer.valueOf(b.e.v);
        String string = getString(b.l.D);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_button_close)");
        id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : numValueOf, str, (32 & 16) != 0 ? "Yes" : string, (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        String string = getString(b.l.C);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_btn_yes)");
        id.anteraja.maa.common.utils.m.a((Activity) this, true, (CharSequence) "Konfirmasi", (CharSequence) "Jumlah yang Anda masukkan akan mengurangi Cash in Place yang seharusnya. Apakah Anda menyetujui untuk lanjut?", (32 & 16) != 0 ? "Yes" : string, (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, (CustomNoIconDialogListener) this.l);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaSetorCashActivity$failedListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class o implements CustomNoIconDialogListener {
        o() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaSetorCashActivity.a(MaaSetorCashActivity.this).h().b((String) null);
                MaaSetorCashActivity.a(MaaSetorCashActivity.this).v();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "view", "Landroid/widget/DatePicker;", "kotlin.jvm.PlatformType", "year", BuildConfig.FLAVOR, "month", "dayOfMonth", "onDateSet"}, k = 3, mv = {1, 1, 15})
    static final class m implements DatePickerDialog.OnDateSetListener {
        m() {
        }

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
            MaaSetorCashActivity.this.g.set(i, i2, i3);
            Calendar calendar = MaaSetorCashActivity.this.g;
            kotlin.jvm.internal.j.a((Object) calendar, "c");
            if (calendar.getTime().after(MaaSetorCashActivity.this.f)) {
                return;
            }
            StringUtils stringUtils = StringUtils.f16651a;
            Calendar calendar2 = MaaSetorCashActivity.this.g;
            kotlin.jvm.internal.j.a((Object) calendar2, "c");
            Date time = calendar2.getTime();
            kotlin.jvm.internal.j.a((Object) time, "c.time");
            String strA = stringUtils.a(time, "dd-MM-yyyy", (Locale) null);
            MaaSetorCashActivity.a(MaaSetorCashActivity.this).a(strA != null ? strA : "01-10-1995");
            MaaSetorCashActivity.a(MaaSetorCashActivity.this).w();
            MaaSetorCashActivity.this.a().l.setText(strA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaSetorCashActivity$saveAddressListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class r implements CustomDialogListener {
        r() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (an.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            MaaSetorCashActivity.a(MaaSetorCashActivity.this).x();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaSetorCashActivity$itemValueTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class q implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        q() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            if (!kotlin.jvm.internal.j.a((Object) String.valueOf(s), (Object) "0")) {
                String strValueOf = String.valueOf(s);
                Regex regex = new Regex("[^A-Za-z0-9 ]");
                String str = strValueOf;
                String strA = kotlin.jvm.internal.j.a((Object) regex.a(str, BuildConfig.FLAVOR), (Object) BuildConfig.FLAVOR) ? "0" : regex.a(str, BuildConfig.FLAVOR);
                MaaSetorCashActivity.a(MaaSetorCashActivity.this).k().b(StringUtils.f16651a.d(strA));
                MaaSetorCashActivity.a(MaaSetorCashActivity.this).l().b(strA);
                TextInputEditText textInputEditText = MaaSetorCashActivity.this.a().m;
                TextInputEditText textInputEditText2 = MaaSetorCashActivity.this.a().m;
                kotlin.jvm.internal.j.a((Object) textInputEditText2, "binding.etJumlah");
                Editable text = textInputEditText2.getText();
                if (text == null) {
                    kotlin.jvm.internal.j.a();
                }
                textInputEditText.setSelection(text.length());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaSetorCashActivity$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class n implements CustomNoIconDialogListener {
        n() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaSetorCashActivity.a(MaaSetorCashActivity.this).x();
            }
            if (button == Button.NO) {
                MaaSetorCashActivity.a(MaaSetorCashActivity.this).k().b((String) null);
                MaaSetorCashActivity.a(MaaSetorCashActivity.this).l().b((String) null);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaSetorCashActivity$successListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class s implements CustomDialogListener {
        s() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaSetorCashActivity.this.finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        Dexter.withContext(this).withPermissions("android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE").withListener(new p()).check();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaSetorCashActivity$initCamera$1", "Lcom/karumi/dexter/listener/multi/MultiplePermissionsListener;", "onPermissionRationaleShouldBeShown", BuildConfig.FLAVOR, "p0", BuildConfig.FLAVOR, "Lcom/karumi/dexter/listener/PermissionRequest;", "p1", "Lcom/karumi/dexter/PermissionToken;", "onPermissionsChecked", "Lcom/karumi/dexter/MultiplePermissionsReport;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class p implements MultiplePermissionsListener {
        p() {
        }

        @Override // com.karumi.dexter.listener.multi.MultiplePermissionsListener
        public void onPermissionsChecked(MultiplePermissionsReport p0) {
            if (p0 == null || !p0.areAllPermissionsGranted()) {
                return;
            }
            com.esafirm.imagepicker.features.a.a((Activity) MaaSetorCashActivity.this).a().b(b.m.f).a(0);
        }

        @Override // com.karumi.dexter.listener.multi.MultiplePermissionsListener
        public void onPermissionRationaleShouldBeShown(List<PermissionRequest> p0, PermissionToken p1) {
            if (p1 != null) {
                p1.continuePermissionRequest();
            }
        }
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1 || data == null) {
            return;
        }
        Image imageB = com.esafirm.imagepicker.features.a.b(data);
        kotlin.jvm.internal.j.a((Object) imageB, "ImagePicker.getFirstImageOrNull(data)");
        if (requestCode == 0) {
            MaaSetorCashViewModel maaSetorCashViewModel = this.e;
            if (maaSetorCashViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaSetorCashViewModel.r().b(imageB);
            MaaSetorCashViewModel maaSetorCashViewModel2 = this.e;
            if (maaSetorCashViewModel2 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaSetorCashViewModel2.c(imageB.getF4495d());
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
