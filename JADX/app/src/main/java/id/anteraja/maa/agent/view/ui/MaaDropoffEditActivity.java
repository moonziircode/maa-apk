package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.view.adapter.MaaViewPagerAdapter;
import id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.CustomNoIconDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.db.service.model.District;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005*\u0002\u0010\u0018\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010,\u001a\u00020-J\u0006\u0010.\u001a\u00020-J\u0006\u0010/\u001a\u00020-J\"\u00100\u001a\u00020-2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002022\b\u00104\u001a\u0004\u0018\u000105H\u0014J\u0012\u00106\u001a\u00020-2\b\u00107\u001a\u0004\u0018\u000108H\u0014J\u0016\u00109\u001a\u00020-2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00140;H\u0002J\b\u0010<\u001a\u00020-H\u0002J\b\u0010=\u001a\u00020-H\u0002J\b\u0010>\u001a\u00020-H\u0002J\b\u0010?\u001a\u00020-H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u00140 j\b\u0012\u0004\u0012\u00020\u0014`!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00140 j\b\u0012\u0004\u0012\u00020\u0014`!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140$X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140$X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010&\u001a\u00020'X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006@"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDropoffEditActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "adapterMaa", "Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "getAdapterMaa", "()Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "setAdapterMaa", "(Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;)V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffEditBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffEditBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffEditBinding;)V", "coverageListener", "id/anteraja/maa/agent/view/ui/MaaDropoffEditActivity$coverageListener$1", "Lid/anteraja/maa/agent/view/ui/MaaDropoffEditActivity$coverageListener$1;", "errorMessage", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getErrorMessage", "()Landroidx/lifecycle/MutableLiveData;", "failedListener", "id/anteraja/maa/agent/view/ui/MaaDropoffEditActivity$failedListener$1", "Lid/anteraja/maa/agent/view/ui/MaaDropoffEditActivity$failedListener$1;", "isInit", BuildConfig.FLAVOR, "()Z", "setInit", "(Z)V", "postalCodeList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "productDescList", "spinnerArrayAdapter", "Landroid/widget/ArrayAdapter;", "spinnerArrayAdapterProduct", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "populatePostalCodeList", "list", BuildConfig.FLAVOR, "refreshPostalCodeList", "refreshProductDescList", "selectTab", "showDialogFailed", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDropoffEditActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaViewPagerAdapter f13529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public id.anteraja.maa.agent.b.bc f13530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaDropoffViewAndEditViewModel f13531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayAdapter<String> f13532d;
    private ArrayList<String> e = new ArrayList<>();
    private ArrayList<String> f = new ArrayList<>();
    private final androidx.lifecycle.w<String> g = new androidx.lifecycle.w<>();
    private boolean h = true;
    private final k i = new k();
    private final j j = new j();

    public final id.anteraja.maa.agent.b.bc a() {
        id.anteraja.maa.agent.b.bc bcVar = this.f13530b;
        if (bcVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return bcVar;
    }

    public final MaaDropoffViewAndEditViewModel b() {
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f13531c;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaDropoffViewAndEditViewModel;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getH() {
        return this.h;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.G);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ctivity_maa_dropoff_edit)");
        this.f13530b = (id.anteraja.maa.agent.b.bc) viewDataBindingA;
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaDropoffViewAndEditViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ditViewModel::class.java)");
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = (MaaDropoffViewAndEditViewModel) aeVarA;
        this.f13531c = maaDropoffViewAndEditViewModel;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        Serializable serializableExtra = getIntent().getSerializableExtra("task");
        if (serializableExtra == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaTask");
        }
        maaDropoffViewAndEditViewModel.c((MaaTask) serializableExtra);
        id.anteraja.maa.agent.b.bc bcVar = this.f13530b;
        if (bcVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel2 = this.f13531c;
        if (maaDropoffViewAndEditViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bcVar.a(maaDropoffViewAndEditViewModel2);
        id.anteraja.maa.agent.b.bc bcVar2 = this.f13530b;
        if (bcVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bcVar2.a((androidx.lifecycle.p) this);
        d();
        e();
        f();
    }

    public final void d() {
        MaaRecipientDropoffEditFragment maaRecipientDropoffEditFragment;
        a(new ArrayList());
        h();
        MaaShipperDropoffEditFragment maaShipperDropoffEditFragment = new MaaShipperDropoffEditFragment();
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f13531c;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaTask maaTaskA = maaDropoffViewAndEditViewModel.b().a();
        if (kotlin.jvm.internal.j.a((Object) (maaTaskA != null ? maaTaskA.getOrderSource() : null), (Object) "MAA_MAA")) {
            MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel2 = this.f13531c;
            if (maaDropoffViewAndEditViewModel2 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaDropoffViewAndEditViewModel2.aB();
            maaRecipientDropoffEditFragment = new PlatformRecipientDropoffEditFragment();
        } else {
            MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel3 = this.f13531c;
            if (maaDropoffViewAndEditViewModel3 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaDropoffViewAndEditViewModel3.aA();
            maaRecipientDropoffEditFragment = new MaaRecipientDropoffEditFragment();
        }
        androidx.fragment.app.n supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.a((Object) supportFragmentManager, "supportFragmentManager");
        MaaViewPagerAdapter maaViewPagerAdapter = new MaaViewPagerAdapter(supportFragmentManager);
        this.f13529a = maaViewPagerAdapter;
        if (maaViewPagerAdapter == null) {
            kotlin.jvm.internal.j.b("adapterMaa");
        }
        String string = getString(b.l.aZ);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_label_pengirim)");
        maaViewPagerAdapter.a(maaShipperDropoffEditFragment, string);
        MaaViewPagerAdapter maaViewPagerAdapter2 = this.f13529a;
        if (maaViewPagerAdapter2 == null) {
            kotlin.jvm.internal.j.b("adapterMaa");
        }
        String string2 = getString(b.l.aY);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_label_penerima)");
        maaViewPagerAdapter2.a(maaRecipientDropoffEditFragment, string2);
        id.anteraja.maa.agent.b.bc bcVar = this.f13530b;
        if (bcVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ViewPager viewPager = bcVar.o;
        viewPager.setOffscreenPageLimit(2);
        MaaViewPagerAdapter maaViewPagerAdapter3 = this.f13529a;
        if (maaViewPagerAdapter3 == null) {
            kotlin.jvm.internal.j.b("adapterMaa");
        }
        viewPager.setAdapter(maaViewPagerAdapter3);
        id.anteraja.maa.agent.b.bc bcVar2 = this.f13530b;
        if (bcVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout tabLayout = bcVar2.j;
        id.anteraja.maa.agent.b.bc bcVar3 = this.f13530b;
        if (bcVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        tabLayout.setupWithViewPager(bcVar3.o);
        i();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffEditActivity$bindViewEvent$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", BuildConfig.FLAVOR, "state", BuildConfig.FLAVOR, "onPageScrolled", "position", "positionOffset", BuildConfig.FLAVOR, "positionOffsetPixels", "onPageSelected", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a implements ViewPager.f {
        @Override // androidx.viewpager.widget.ViewPager.f
        public void a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.f
        public void b(int i) {
        }

        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.f
        public void a(int i) {
            if (MaaDropoffEditActivity.this.getH()) {
                return;
            }
            if (i == 0) {
                MaaDropoffEditActivity.this.b().s().b(0);
                MaaDropoffEditActivity.this.b().z().b(8);
            } else {
                MaaDropoffEditActivity.this.b().s().b(8);
                MaaDropoffEditActivity.this.b().z().b(0);
            }
        }
    }

    public final void e() {
        id.anteraja.maa.agent.b.bc bcVar = this.f13530b;
        if (bcVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bcVar.o.a(new a());
        id.anteraja.maa.agent.b.bc bcVar2 = this.f13530b;
        if (bcVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bcVar2.f11259c.setOnClickListener(new b());
        id.anteraja.maa.agent.b.bc bcVar3 = this.f13530b;
        if (bcVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bcVar3.e.setOnClickListener(new c());
        id.anteraja.maa.agent.b.bc bcVar4 = this.f13530b;
        if (bcVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bcVar4.f11260d.setOnClickListener(new d());
        id.anteraja.maa.agent.b.bc bcVar5 = this.f13530b;
        if (bcVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bcVar5.f.setOnClickListener(new e());
        this.h = false;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDropoffEditActivity.this.onBackPressed();
            UiHelper.f16652a.a((Activity) MaaDropoffEditActivity.this);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UiHelper.f16652a.a((Activity) MaaDropoffEditActivity.this);
            Intent intentC = id.anteraja.maa.common.utils.w.c(MaaDropoffEditActivity.this, MaaRemarksActivity.class);
            intentC.putExtra("taskCode", MaaDropoffEditActivity.this.b().an().getTaskCode());
            MaaDropoffEditActivity.this.startActivityForResult(intentC, 1011);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaDropoffEditActivity.this.b().aq() && MaaDropoffEditActivity.this.b().at()) {
                MaaDropoffEditActivity.this.b().av();
            }
            UiHelper.f16652a.a((Activity) MaaDropoffEditActivity.this);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaDropoffEditActivity.this.b().ar() && MaaDropoffEditActivity.this.b().at()) {
                MaaDropoffEditActivity.this.b().ax();
            }
            UiHelper.f16652a.a((Activity) MaaDropoffEditActivity.this);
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
            View viewD = MaaDropoffEditActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaDropoffEditActivity.this.b().ag().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    public final void f() {
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f13531c;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaDropoffEditActivity maaDropoffEditActivity = this;
        maaDropoffViewAndEditViewModel.ag().a(maaDropoffEditActivity, new f());
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel2 = this.f13531c;
        if (maaDropoffViewAndEditViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel2.ae().a(maaDropoffEditActivity, new g());
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel3 = this.f13531c;
        if (maaDropoffViewAndEditViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel3.x().a(maaDropoffEditActivity, new h());
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel4 = this.f13531c;
        if (maaDropoffViewAndEditViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel4.ah().a(maaDropoffEditActivity, new i());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaDropoffEditActivity.this.finish();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "list", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<List<? extends String>> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<String> list) {
            List<String> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                MaaDropoffEditActivity.this.a(new ArrayList());
            } else {
                MaaDropoffEditActivity.this.a(list);
            }
            MaaDropoffEditActivity.this.h();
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
            MaaDropoffEditActivity.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        MaaDropoffEditActivity maaDropoffEditActivity = this;
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f13531c;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String strA = maaDropoffViewAndEditViewModel.ah().a();
        if (strA == null) {
            strA = "Request Failed";
        }
        id.anteraja.maa.common.utils.m.a((Activity) maaDropoffEditActivity, false, (CharSequence) str, (CharSequence) strA, "Tutup", BuildConfig.FLAVOR, false, (CustomNoIconDialogListener) this.i);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffEditActivity$failedListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k implements CustomNoIconDialogListener {
        k() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaDropoffEditActivity.this.finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<String> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        this.e = arrayList;
        arrayList.add(getString(b.l.f11215a));
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.e.add(list.get(i2));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffEditActivity$refreshPostalCodeList$1", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l extends ArrayAdapter<String> {
        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return position != 0;
        }

        l(Context context, int i, List list) {
            super(context, i, list);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            kotlin.jvm.internal.j.c(parent, "parent");
            View view = super.getView(position, convertView, parent);
            kotlin.jvm.internal.j.a((Object) view, "super.getView(position, convertView, parent)");
            if (view != null) {
                FontTextView fontTextView = (FontTextView) view;
                if (position == 0) {
                    fontTextView.setTextColor(-7829368);
                } else {
                    fontTextView.setTextColor(-16777216);
                }
                return view;
            }
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.common.utils.ui.FontTextView");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        this.f13532d = new l(this, b.g.dY, this.e);
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1 || requestCode != 1002) {
            if (resultCode == -1 && requestCode == 1011) {
                UiHelper.f16652a.a((Activity) this);
                finish();
                return;
            }
            return;
        }
        if (data == null) {
            kotlin.jvm.internal.j.a();
        }
        Serializable serializableExtra = data.getSerializableExtra("paramDistrict");
        if (serializableExtra == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.db.service.model.MaaDistrict");
        }
        District district = (District) serializableExtra;
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f13531c;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel.a(district);
        List<String> listB = kotlin.text.n.b((CharSequence) district.getPostalCode(), new String[]{","}, false, 0, 6, (Object) null);
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel2 = this.f13531c;
        if (maaDropoffViewAndEditViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel2.a(listB);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffEditActivity$coverageListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j implements CustomDialogListener {
        j() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            Button button2 = Button.YES;
        }
    }

    private final void i() {
        id.anteraja.maa.agent.b.bc bcVar = this.f13530b;
        if (bcVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout.f fVarA = bcVar.j.a(0);
        id.anteraja.maa.agent.b.bc bcVar2 = this.f13530b;
        if (bcVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout tabLayout = bcVar2.j;
        kotlin.jvm.internal.j.a((Object) tabLayout, "binding.tlInfo");
        tabLayout.setTabGravity(0);
        if (fVarA == null) {
            kotlin.jvm.internal.j.a();
        }
        fVarA.f();
    }
}
