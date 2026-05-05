package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.chip.Chip;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.view.adapter.MaaViewPagerAdapter;
import id.anteraja.maa.agent.viewmodel.MaaHistoryViewModel;
import id.anteraja.maa.common.model.MaaPaymentMethod;
import id.anteraja.maa.common.model.MaaService;
import id.anteraja.maa.common.utils.FilterHistoryDialogListener;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0019H\u0002J\u0012\u0010\u001d\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\u0016\u0010 \u001a\u00020\u00192\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002J\b\u0010$\u001a\u00020\u0019H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaHistoryActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaHistoryBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaHistoryBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaHistoryBinding;)V", "dialogFilterListener", "id/anteraja/maa/agent/view/ui/MaaHistoryActivity$dialogFilterListener$1", "Lid/anteraja/maa/agent/view/ui/MaaHistoryActivity$dialogFilterListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaHistoryViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaHistoryViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaHistoryViewModel;)V", "viewPagerAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "getViewPagerAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "setViewPagerAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "clearLastFilter", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "populateTagList", "tags", "Ljava/util/ArrayList;", BuildConfig.FLAVOR, "populateViewPager", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaHistoryActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.bl f13596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaViewPagerAdapter f13597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaHistoryViewModel f13598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h f13599d = new h();

    public final id.anteraja.maa.agent.b.bl a() {
        id.anteraja.maa.agent.b.bl blVar = this.f13596a;
        if (blVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return blVar;
    }

    public final MaaHistoryViewModel b() {
        MaaHistoryViewModel maaHistoryViewModel = this.f13598c;
        if (maaHistoryViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaHistoryViewModel;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaHistoryViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…oryViewModel::class.java)");
        this.f13598c = (MaaHistoryViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.M);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…out.activity_maa_history)");
        id.anteraja.maa.agent.b.bl blVar = (id.anteraja.maa.agent.b.bl) viewDataBindingA;
        this.f13596a = blVar;
        if (blVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        blVar.a((androidx.lifecycle.p) this);
        id.anteraja.maa.agent.b.bl blVar2 = this.f13596a;
        if (blVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaHistoryViewModel maaHistoryViewModel = this.f13598c;
        if (maaHistoryViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        blVar2.a(maaHistoryViewModel);
        MaaHistoryViewModel maaHistoryViewModel2 = this.f13598c;
        if (maaHistoryViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHistoryViewModel2.C();
        c();
        f();
        e();
    }

    private final void c() {
        d();
        a(new ArrayList<>());
    }

    private final void d() {
        MaaHistoryPickupFragment maaHistoryPickupFragment = new MaaHistoryPickupFragment();
        Bundle bundle = new Bundle();
        MaaHistoryViewModel maaHistoryViewModel = this.f13598c;
        if (maaHistoryViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putSerializable("paket", maaHistoryViewModel.h().a());
        maaHistoryPickupFragment.setArguments(bundle);
        MaaHistoryDeliveryFragment maaHistoryDeliveryFragment = new MaaHistoryDeliveryFragment();
        Bundle bundle2 = new Bundle();
        MaaHistoryViewModel maaHistoryViewModel2 = this.f13598c;
        if (maaHistoryViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle2.putSerializable("paket", maaHistoryViewModel2.g().a());
        maaHistoryDeliveryFragment.setArguments(bundle2);
        MaaHistoryDropoffFragment maaHistoryDropoffFragment = new MaaHistoryDropoffFragment();
        maaHistoryDropoffFragment.setArguments(new Bundle());
        boolean zA = com.d.a.a.a.a("IS_PICKUP_ENABLED", false);
        boolean zA2 = com.d.a.a.a.a("IS_DELIVERY_ENABLED", false);
        androidx.fragment.app.n supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.a((Object) supportFragmentManager, "supportFragmentManager");
        MaaViewPagerAdapter maaViewPagerAdapter = new MaaViewPagerAdapter(supportFragmentManager);
        this.f13597b = maaViewPagerAdapter;
        if (zA) {
            if (maaViewPagerAdapter == null) {
                kotlin.jvm.internal.j.b("viewPagerAdapter");
            }
            String string = getString(b.l.bc);
            kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_label_pick_up)");
            maaViewPagerAdapter.a(maaHistoryPickupFragment, string);
        }
        if (zA2) {
            MaaViewPagerAdapter maaViewPagerAdapter2 = this.f13597b;
            if (maaViewPagerAdapter2 == null) {
                kotlin.jvm.internal.j.b("viewPagerAdapter");
            }
            String string2 = getString(b.l.aD);
            kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_label_delivery)");
            maaViewPagerAdapter2.a(maaHistoryDeliveryFragment, string2);
        }
        MaaViewPagerAdapter maaViewPagerAdapter3 = this.f13597b;
        if (maaViewPagerAdapter3 == null) {
            kotlin.jvm.internal.j.b("viewPagerAdapter");
        }
        String string3 = getString(b.l.aJ);
        kotlin.jvm.internal.j.a((Object) string3, "getString(R.string.maa_label_drop_off)");
        maaViewPagerAdapter3.a(maaHistoryDropoffFragment, string3);
        id.anteraja.maa.agent.b.bl blVar = this.f13596a;
        if (blVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ViewPager viewPager = blVar.z;
        viewPager.setOffscreenPageLimit(2);
        MaaViewPagerAdapter maaViewPagerAdapter4 = this.f13597b;
        if (maaViewPagerAdapter4 == null) {
            kotlin.jvm.internal.j.b("viewPagerAdapter");
        }
        viewPager.setAdapter(maaViewPagerAdapter4);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaHistoryActivity.this.onBackPressed();
        }
    }

    private final void e() {
        id.anteraja.maa.agent.b.bl blVar = this.f13596a;
        if (blVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        blVar.f11276c.setOnClickListener(new a());
        id.anteraja.maa.agent.b.bl blVar2 = this.f13596a;
        if (blVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        blVar2.p.setOnClickListener(new b());
        id.anteraja.maa.agent.b.bl blVar3 = this.f13596a;
        if (blVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        blVar3.o.setOnClickListener(new c());
        id.anteraja.maa.agent.b.bl blVar4 = this.f13596a;
        if (blVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        blVar4.m.setOnQueryTextListener(new d());
        id.anteraja.maa.agent.b.bl blVar5 = this.f13596a;
        if (blVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        blVar5.f.setOnClickListener(new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Boolean boolA = MaaHistoryActivity.this.b().b().a();
            if (boolA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) boolA, "viewModel.onSearch.value!!");
            if (boolA.booleanValue()) {
                androidx.lifecycle.w<Boolean> wVarB = MaaHistoryActivity.this.b().b();
                if (MaaHistoryActivity.this.b().b().a() == null) {
                    kotlin.jvm.internal.j.a();
                }
                wVarB.b(Boolean.valueOf(!r2.booleanValue()));
                AppCompatImageView appCompatImageView = MaaHistoryActivity.this.a().p;
                kotlin.jvm.internal.j.a((Object) appCompatImageView, "binding.icSearch");
                ((AppCompatImageView) appCompatImageView.findViewById(b.f.iM)).setImageResource(b.e.F);
                MaaHistoryActivity.this.b().i().b(BuildConfig.FLAVOR);
                MaaHistoryActivity.this.a().m.a((CharSequence) BuildConfig.FLAVOR, false);
                MaaHistoryActivity.this.b().c().b(8);
                MaaHistoryActivity.this.b().D();
                return;
            }
            androidx.lifecycle.w<Boolean> wVarB2 = MaaHistoryActivity.this.b().b();
            if (MaaHistoryActivity.this.b().b().a() == null) {
                kotlin.jvm.internal.j.a();
            }
            wVarB2.b(Boolean.valueOf(!r2.booleanValue()));
            AppCompatImageView appCompatImageView2 = MaaHistoryActivity.this.a().p;
            kotlin.jvm.internal.j.a((Object) appCompatImageView2, "binding.icSearch");
            ((AppCompatImageView) appCompatImageView2.findViewById(b.f.iM)).setImageResource(b.e.f);
            MaaHistoryActivity.this.b().c().b(0);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaHistoryActivity.this.b().c().b(8);
            MaaHistoryActivity.this.b().i().b(BuildConfig.FLAVOR);
            MaaHistoryActivity.this.a().m.a((CharSequence) BuildConfig.FLAVOR, false);
            MaaHistoryActivity.this.b().m().b(8);
            MaaHistoryActivity.this.b().l().b(0);
            MaaHistoryActivity.this.b().D();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaHistoryActivity$bindViewEvent$4", "Landroidx/appcompat/widget/SearchView$OnQueryTextListener;", "onQueryTextChange", BuildConfig.FLAVOR, "newText", BuildConfig.FLAVOR, "onQueryTextSubmit", "query", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class d implements SearchView.b {
        @Override // androidx.appcompat.widget.SearchView.b
        public boolean b(String str) {
            return false;
        }

        d() {
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean a(String str) {
            androidx.lifecycle.w<String> wVarI = MaaHistoryActivity.this.b().i();
            SearchView searchView = MaaHistoryActivity.this.a().m;
            kotlin.jvm.internal.j.a((Object) searchView, "binding.etSearch");
            wVarI.b(searchView.getQuery().toString());
            String strA = MaaHistoryActivity.this.b().i().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.etSearch.value!!");
            if (!kotlin.text.n.a((CharSequence) strA)) {
                MaaHistoryViewModel maaHistoryViewModelB = MaaHistoryActivity.this.b();
                String strA2 = MaaHistoryActivity.this.b().i().a();
                if (strA2 == null) {
                    kotlin.jvm.internal.j.a();
                }
                kotlin.jvm.internal.j.a((Object) strA2, "viewModel.etSearch.value!!");
                maaHistoryViewModelB.a(strA2);
            } else {
                UiHelper uiHelper = UiHelper.f16652a;
                ConstraintLayout constraintLayout = MaaHistoryActivity.this.a().x;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.toolbar");
                uiHelper.a(constraintLayout, "Input masih kosong");
            }
            return true;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaHistoryActivity maaHistoryActivity = MaaHistoryActivity.this;
            MaaHistoryActivity maaHistoryActivity2 = maaHistoryActivity;
            h hVar = maaHistoryActivity.f13599d;
            ArrayList<MaaService> arrayListA = MaaHistoryActivity.this.b().t().a();
            if (arrayListA == null) {
                arrayListA = new ArrayList<>();
            }
            ArrayList<MaaPaymentMethod> arrayListA2 = MaaHistoryActivity.this.b().u().a();
            if (arrayListA2 == null) {
                arrayListA2 = new ArrayList<>();
            }
            id.anteraja.maa.common.utils.m.a((Activity) maaHistoryActivity2, true, arrayListA, arrayListA2, (FilterHistoryDialogListener) hVar);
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
            View viewD = MaaHistoryActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaHistoryActivity.this.b().j().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void f() {
        MaaHistoryViewModel maaHistoryViewModel = this.f13598c;
        if (maaHistoryViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaHistoryActivity maaHistoryActivity = this;
        maaHistoryViewModel.j().a(maaHistoryActivity, new f());
        MaaHistoryViewModel maaHistoryViewModel2 = this.f13598c;
        if (maaHistoryViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHistoryViewModel2.t().a(maaHistoryActivity, new g());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/common/model/MaaService;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<ArrayList<MaaService>> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaService> arrayList) {
            if (arrayList.isEmpty()) {
                return;
            }
            MaaHistoryActivity.this.b().n().b(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        MaaHistoryViewModel maaHistoryViewModel = this.f13598c;
        if (maaHistoryViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHistoryViewModel.o().b((String) null);
        MaaHistoryViewModel maaHistoryViewModel2 = this.f13598c;
        if (maaHistoryViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHistoryViewModel2.p().b((String) null);
        MaaHistoryViewModel maaHistoryViewModel3 = this.f13598c;
        if (maaHistoryViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHistoryViewModel3.q().b((String) null);
        MaaHistoryViewModel maaHistoryViewModel4 = this.f13598c;
        if (maaHistoryViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHistoryViewModel4.r().b((String) null);
        MaaHistoryViewModel maaHistoryViewModel5 = this.f13598c;
        if (maaHistoryViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHistoryViewModel5.s().b((String) null);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaHistoryActivity$dialogFilterListener$1", "Lid/anteraja/maa/common/utils/FilterHistoryDialogListener;", "onButtonFilterHistoryClicked", BuildConfig.FLAVOR, "startDate", "Ljava/util/Date;", "endDate", "monthFilter", BuildConfig.FLAVOR, "serviceFilter", "paymentFilter", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h implements FilterHistoryDialogListener {
        h() {
        }

        @Override // id.anteraja.maa.common.utils.FilterHistoryDialogListener
        public void a(Date date, Date date2, String str, String str2, String str3) {
            kotlin.jvm.internal.j.c(date, "startDate");
            kotlin.jvm.internal.j.c(date2, "endDate");
            kotlin.jvm.internal.j.c(str, "monthFilter");
            kotlin.jvm.internal.j.c(str2, "serviceFilter");
            kotlin.jvm.internal.j.c(str3, "paymentFilter");
            String strA = StringUtils.f16651a.a(date, "yyyy-MM-dd", (Locale) null);
            String strA2 = StringUtils.f16651a.a(date2, "yyyy-MM-dd", (Locale) null);
            MaaHistoryActivity.this.g();
            ArrayList arrayList = new ArrayList();
            MaaHistoryActivity.this.b().p().b(strA);
            MaaHistoryActivity.this.b().q().b(strA2);
            if (!(str.length() == 0)) {
                MaaHistoryActivity.this.b().o().b(str);
                arrayList.add(str);
            }
            if (!(str2.length() == 0)) {
                MaaHistoryActivity.this.b().r().b(str2);
                arrayList.add(str2);
            }
            if (!(str3.length() == 0)) {
                MaaHistoryActivity.this.b().s().b(str3);
                arrayList.add(str3);
            }
            if (!arrayList.isEmpty()) {
                MaaHistoryActivity.this.a((ArrayList<String>) arrayList);
                MaaHistoryActivity.this.b().D();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ArrayList<String> arrayList) {
        id.anteraja.maa.agent.b.bl blVar = this.f13596a;
        if (blVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        blVar.g.removeAllViews();
        if (arrayList.isEmpty()) {
            Chip chip = new Chip(this);
            chip.setText("All");
            chip.setChipBackgroundColorResource(b.c.t);
            chip.setTextAppearanceResource(b.m.f11221c);
            id.anteraja.maa.agent.b.bl blVar2 = this.f13596a;
            if (blVar2 == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            blVar2.g.addView(chip);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Chip chip2 = new Chip(this);
            chip2.setText(String.valueOf(arrayList.get(i)));
            chip2.setChipBackgroundColorResource(b.c.t);
            chip2.setTextAppearanceResource(b.m.f11221c);
            id.anteraja.maa.agent.b.bl blVar3 = this.f13596a;
            if (blVar3 == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            blVar3.g.addView(chip2);
        }
    }
}
