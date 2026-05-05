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
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ah;
import com.esafirm.imagepicker.model.Image;
import com.google.android.material.textfield.TextInputEditText;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.CashOpnameViewModel;
import id.anteraja.maa.common.utils.CashOpnameListener;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.db.service.model.MaaPackaging;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0002\u0018\u001b\u0018\u0000 52\u00020\u0001:\u00015B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020$H\u0002J\u0006\u0010&\u001a\u00020$J\b\u0010'\u001a\u00020$H\u0002J\b\u0010(\u001a\u00020$H\u0002J\"\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\b\u0010-\u001a\u0004\u0018\u00010.H\u0014J\u0012\u0010/\u001a\u00020$2\b\u00100\u001a\u0004\u0018\u000101H\u0014J\b\u00102\u001a\u00020$H\u0014J\u0006\u00103\u001a\u00020$J\b\u00104\u001a\u00020$H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0016X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u0010\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 ¨\u00066"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaCashOpnameActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaCashOpnameBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaCashOpnameBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaCashOpnameBinding;)V", "c", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "datePickerListener", "Landroid/app/DatePickerDialog$OnDateSetListener;", "maxDate", "Ljava/util/Date;", "packagingList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/db/service/model/MaaPackaging;", "postalCodeList", BuildConfig.FLAVOR, "spinnerArrayAdapter", "Landroid/widget/ArrayAdapter;", "submitListener", "id/anteraja/maa/agent/view/ui/MaaCashOpnameActivity$submitListener$1", "Lid/anteraja/maa/agent/view/ui/MaaCashOpnameActivity$submitListener$1;", "sumCashTextWatcher", "id/anteraja/maa/agent/view/ui/MaaCashOpnameActivity$sumCashTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/MaaCashOpnameActivity$sumCashTextWatcher$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/CashOpnameViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/CashOpnameViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "calendarConf", "initCamera", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "setCurrentTime", "showAddCashDetail", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaCashOpnameActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f13324a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(MaaCashOpnameActivity.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/CashOpnameViewModel;"))};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f13325c = new c(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public id.anteraja.maa.agent.b.v f13326b;
    private Date g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<String> f13327d = new ArrayList<>();
    private ArrayList<MaaPackaging> e = new ArrayList<>();
    private final Lazy f = new ViewModelLazy(kotlin.jvm.internal.t.b(CashOpnameViewModel.class), new b(this), new a(this));
    private Calendar h = Calendar.getInstance();
    private final q i = new q();
    private final DatePickerDialog.OnDateSetListener j = new n();
    private final p k = new p();

    /* JADX INFO: Access modifiers changed from: private */
    public final CashOpnameViewModel d() {
        Lazy lazy = this.f;
        KProperty kProperty = f13324a[0];
        return (CashOpnameViewModel) lazy.b();
    }

    public MaaCashOpnameActivity() {
    }

    public final id.anteraja.maa.agent.b.v a() {
        id.anteraja.maa.agent.b.v vVar = this.f13326b;
        if (vVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return vVar;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f13328a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.activity.b bVar) {
            super(0);
            this.f13328a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            ah.b defaultViewModelProviderFactory = this.f13328a.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaCashOpnameActivity$Companion;", BuildConfig.FLAVOR, "()V", "KTP_REQUEST_CODE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f13329a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.activity.b bVar) {
            super(0);
            this.f13329a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = this.f13329a.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "viewModelStore");
            return viewModelStore;
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.o);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…activity_maa_cash_opname)");
        id.anteraja.maa.agent.b.v vVar = (id.anteraja.maa.agent.b.v) viewDataBindingA;
        this.f13326b = vVar;
        if (vVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar.a((androidx.lifecycle.p) this);
        id.anteraja.maa.agent.b.v vVar2 = this.f13326b;
        if (vVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar2.a(d());
        e();
        f();
        g();
    }

    private final void e() {
        b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaCashOpnameActivity.this.onBackPressed();
            UiHelper.f16652a.a((Activity) MaaCashOpnameActivity.this);
        }
    }

    private final void f() {
        id.anteraja.maa.agent.b.v vVar = this.f13326b;
        if (vVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar.f12011c.setOnClickListener(new d());
        id.anteraja.maa.agent.b.v vVar2 = this.f13326b;
        if (vVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar2.w.setOnClickListener(new e());
        id.anteraja.maa.agent.b.v vVar3 = this.f13326b;
        if (vVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar3.f.setOnClickListener(new f());
        id.anteraja.maa.agent.b.v vVar4 = this.f13326b;
        if (vVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar4.e.setOnClickListener(new g());
        id.anteraja.maa.agent.b.v vVar5 = this.f13326b;
        if (vVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar5.j.setOnClickListener(new h());
        id.anteraja.maa.agent.b.v vVar6 = this.f13326b;
        if (vVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar6.f12012d.setOnClickListener(new i());
        id.anteraja.maa.agent.b.v vVar7 = this.f13326b;
        if (vVar7 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar7.l.addTextChangedListener(this.i);
        id.anteraja.maa.agent.b.v vVar8 = this.f13326b;
        if (vVar8 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar8.o.addTextChangedListener(this.i);
        id.anteraja.maa.agent.b.v vVar9 = this.f13326b;
        if (vVar9 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar9.p.addTextChangedListener(this.i);
        id.anteraja.maa.agent.b.v vVar10 = this.f13326b;
        if (vVar10 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar10.q.addTextChangedListener(this.i);
        id.anteraja.maa.agent.b.v vVar11 = this.f13326b;
        if (vVar11 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar11.r.addTextChangedListener(this.i);
        id.anteraja.maa.agent.b.v vVar12 = this.f13326b;
        if (vVar12 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar12.s.addTextChangedListener(this.i);
        id.anteraja.maa.agent.b.v vVar13 = this.f13326b;
        if (vVar13 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar13.t.addTextChangedListener(this.i);
        id.anteraja.maa.agent.b.v vVar14 = this.f13326b;
        if (vVar14 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar14.u.addTextChangedListener(this.i);
        id.anteraja.maa.agent.b.v vVar15 = this.f13326b;
        if (vVar15 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar15.v.addTextChangedListener(this.i);
        id.anteraja.maa.agent.b.v vVar16 = this.f13326b;
        if (vVar16 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar16.m.addTextChangedListener(this.i);
        id.anteraja.maa.agent.b.v vVar17 = this.f13326b;
        if (vVar17 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        vVar17.n.addTextChangedListener(this.i);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaCashOpnameActivity.this.c();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaCashOpnameActivity.this.i();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaCashOpnameActivity.this.i();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaCashOpnameActivity.this.h();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaCashOpnameActivity.this.d().V()) {
                MaaCashOpnameActivity.this.d().W();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements androidx.lifecycle.x<Boolean> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                return;
            }
            MaaCashOpnameActivity.this.finish();
        }
    }

    private final void g() {
        MaaCashOpnameActivity maaCashOpnameActivity = this;
        d().R().a(maaCashOpnameActivity, new j());
        d().g().a(maaCashOpnameActivity, new k());
        d().c().a(maaCashOpnameActivity, new l());
        d().e().a(maaCashOpnameActivity, new m());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements androidx.lifecycle.x<String> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                View viewD = MaaCashOpnameActivity.this.a().d();
                kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
                uiHelper.a(viewD, str);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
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
            com.bumptech.glide.b.a((androidx.fragment.app.f) MaaCashOpnameActivity.this).a(str).a((ImageView) MaaCashOpnameActivity.this.a().G);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lcom/esafirm/imagepicker/model/Image;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements androidx.lifecycle.x<Image> {
        m() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Image image) {
            if (image != null) {
                MaaCashOpnameActivity.this.d().a((Context) MaaCashOpnameActivity.this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        Dexter.withContext(this).withPermissions("android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE").withListener(new o()).check();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaCashOpnameActivity$initCamera$1", "Lcom/karumi/dexter/listener/multi/MultiplePermissionsListener;", "onPermissionRationaleShouldBeShown", BuildConfig.FLAVOR, "p0", BuildConfig.FLAVOR, "Lcom/karumi/dexter/listener/PermissionRequest;", "p1", "Lcom/karumi/dexter/PermissionToken;", "onPermissionsChecked", "Lcom/karumi/dexter/MultiplePermissionsReport;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class o implements MultiplePermissionsListener {
        o() {
        }

        @Override // com.karumi.dexter.listener.multi.MultiplePermissionsListener
        public void onPermissionsChecked(MultiplePermissionsReport p0) {
            if (p0 == null || !p0.areAllPermissionsGranted()) {
                return;
            }
            com.esafirm.imagepicker.features.a.a((Activity) MaaCashOpnameActivity.this).a().b(b.m.f).a(0);
        }

        @Override // com.karumi.dexter.listener.multi.MultiplePermissionsListener
        public void onPermissionRationaleShouldBeShown(List<PermissionRequest> p0, PermissionToken p1) {
            if (p1 != null) {
                p1.continuePermissionRequest();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J(\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000f"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaCashOpnameActivity$sumCashTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "cursorPosition", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class q implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            kotlin.jvm.internal.j.c(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int cursorPosition, int before, int count) {
            kotlin.jvm.internal.j.c(s, "s");
        }

        q() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            kotlin.jvm.internal.j.c(s, "s");
            if (kotlin.text.n.a(s)) {
                return;
            }
            MaaCashOpnameActivity.this.d().U();
        }
    }

    public final void b() {
        id.anteraja.maa.agent.b.v vVar = this.f13326b;
        if (vVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TextInputEditText textInputEditText = vVar.w;
        kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etDate");
        Editable text = textInputEditText.getText();
        if (!(text == null || text.length() == 0)) {
            try {
                StringUtils stringUtils = StringUtils.f16651a;
                id.anteraja.maa.agent.b.v vVar2 = this.f13326b;
                if (vVar2 == null) {
                    kotlin.jvm.internal.j.b("binding");
                }
                TextInputEditText textInputEditText2 = vVar2.w;
                kotlin.jvm.internal.j.a((Object) textInputEditText2, "binding.etDate");
                Date dateA = stringUtils.a(String.valueOf(textInputEditText2.getText()), "dd-MM-yyyy", (Locale) null);
                Calendar calendar = this.h;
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
        Calendar calendar2 = this.h;
        kotlin.jvm.internal.j.a((Object) calendar2, "c");
        this.g = calendar2.getTime();
    }

    public final void c() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(this, this.j, this.h.get(1), this.h.get(2), this.h.get(5));
        DatePicker datePicker = datePickerDialog.getDatePicker();
        kotlin.jvm.internal.j.a((Object) datePicker, "startDatePicker.datePicker");
        datePicker.setMaxDate(System.currentTimeMillis());
        datePickerDialog.show();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "view", "Landroid/widget/DatePicker;", "kotlin.jvm.PlatformType", "year", BuildConfig.FLAVOR, "month", "dayOfMonth", "onDateSet"}, k = 3, mv = {1, 1, 15})
    static final class n implements DatePickerDialog.OnDateSetListener {
        n() {
        }

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
            MaaCashOpnameActivity.this.h.set(i, i2, i3);
            Calendar calendar = MaaCashOpnameActivity.this.h;
            kotlin.jvm.internal.j.a((Object) calendar, "c");
            if (calendar.getTime().after(MaaCashOpnameActivity.this.g)) {
                return;
            }
            StringUtils stringUtils = StringUtils.f16651a;
            Calendar calendar2 = MaaCashOpnameActivity.this.h;
            kotlin.jvm.internal.j.a((Object) calendar2, "c");
            Date time = calendar2.getTime();
            kotlin.jvm.internal.j.a((Object) time, "c.time");
            String strA = stringUtils.a(time, "dd-MM-yyyy", (Locale) null);
            MaaCashOpnameActivity.this.d().a(strA != null ? strA : "01-10-1995");
            MaaCashOpnameActivity.this.a().w.setText(strA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        ArrayList<String> arrayListA = d().b().a();
        String string = getString(b.l.y);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_bnt_save)");
        id.anteraja.maa.common.utils.m.a((Activity) this, (ArrayList) arrayListA, false, string, (String) null, true, (CashOpnameListener) this.k, 16, (Object) null);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaCashOpnameActivity$submitListener$1", "Lid/anteraja/maa/common/utils/CashOpnameListener;", "onButtonClicked", BuildConfig.FLAVOR, "selectedList", "Ljava/util/ArrayList;", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class p implements CashOpnameListener {
        p() {
        }

        @Override // id.anteraja.maa.common.utils.CashOpnameListener
        public void a(ArrayList<String> arrayList) {
            kotlin.jvm.internal.j.c(arrayList, "selectedList");
            MaaCashOpnameActivity.this.d().a(arrayList);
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
            d().c(imageB.getF4495d());
            d().e().b(imageB);
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
