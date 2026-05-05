package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.view.adapter.MaaViewPagerAdapter;
import id.anteraja.maa.agent.viewmodel.MaaAddressBookViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\"\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\u0012\u0010\u001f\u001a\u00020\u00162\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\b\u0010\"\u001a\u00020\u0016H\u0014J\b\u0010#\u001a\u00020\u0016H\u0002J\u0012\u0010$\u001a\u00020\u00162\b\b\u0002\u0010%\u001a\u00020\u001bH\u0002J\b\u0010&\u001a\u00020\u0016H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006'"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaAddressBookActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaAddressBookBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaAddressBookBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaAddressBookBinding;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaAddressBookViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaAddressBookViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaAddressBookViewModel;)V", "viewPagerAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "getViewPagerAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "setViewPagerAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "populateViewPager", "selectTab", "position", "showDialogEditSuccess", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaAddressBookActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.r f13310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaViewPagerAdapter f13311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaAddressBookViewModel f13312c;

    public final id.anteraja.maa.agent.b.r a() {
        id.anteraja.maa.agent.b.r rVar = this.f13310a;
        if (rVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return rVar;
    }

    public final MaaAddressBookViewModel b() {
        MaaAddressBookViewModel maaAddressBookViewModel = this.f13312c;
        if (maaAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaAddressBookViewModel;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaAddressBookViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ookViewModel::class.java)");
        this.f13312c = (MaaAddressBookViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.m);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ctivity_maa_address_book)");
        id.anteraja.maa.agent.b.r rVar = (id.anteraja.maa.agent.b.r) viewDataBindingA;
        this.f13310a = rVar;
        if (rVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        rVar.a((androidx.lifecycle.p) this);
        id.anteraja.maa.agent.b.r rVar2 = this.f13310a;
        if (rVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaAddressBookViewModel maaAddressBookViewModel = this.f13312c;
        if (maaAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        rVar2.a(maaAddressBookViewModel);
        c();
        f();
        e();
    }

    private final void c() {
        d();
    }

    private final void d() {
        MaaShipperAddressBookFragment maaShipperAddressBookFragment = new MaaShipperAddressBookFragment();
        MaaConsigneeAddressBookFragment maaConsigneeAddressBookFragment = new MaaConsigneeAddressBookFragment();
        androidx.fragment.app.n supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.a((Object) supportFragmentManager, "supportFragmentManager");
        MaaViewPagerAdapter maaViewPagerAdapter = new MaaViewPagerAdapter(supportFragmentManager);
        this.f13311b = maaViewPagerAdapter;
        if (maaViewPagerAdapter == null) {
            kotlin.jvm.internal.j.b("viewPagerAdapter");
        }
        String string = getString(b.l.bS);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_shipper)");
        maaViewPagerAdapter.a(maaShipperAddressBookFragment, string);
        MaaViewPagerAdapter maaViewPagerAdapter2 = this.f13311b;
        if (maaViewPagerAdapter2 == null) {
            kotlin.jvm.internal.j.b("viewPagerAdapter");
        }
        String string2 = getString(b.l.F);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_consignee)");
        maaViewPagerAdapter2.a(maaConsigneeAddressBookFragment, string2);
        id.anteraja.maa.agent.b.r rVar = this.f13310a;
        if (rVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ViewPager viewPager = rVar.k;
        MaaViewPagerAdapter maaViewPagerAdapter3 = this.f13311b;
        if (maaViewPagerAdapter3 == null) {
            kotlin.jvm.internal.j.b("viewPagerAdapter");
        }
        viewPager.setAdapter(maaViewPagerAdapter3);
        id.anteraja.maa.agent.b.r rVar2 = this.f13310a;
        if (rVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout tabLayout = rVar2.i;
        id.anteraja.maa.agent.b.r rVar3 = this.f13310a;
        if (rVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        tabLayout.setupWithViewPager(rVar3.k);
        a(this, 0, 1, null);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaAddressBookActivity.this.onBackPressed();
            UiHelper.f16652a.a((Activity) MaaAddressBookActivity.this);
        }
    }

    private final void e() {
        id.anteraja.maa.agent.b.r rVar = this.f13310a;
        if (rVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        rVar.f12007c.setOnClickListener(new a());
        id.anteraja.maa.agent.b.r rVar2 = this.f13310a;
        if (rVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        rVar2.h.setOnClickListener(new b());
        id.anteraja.maa.agent.b.r rVar3 = this.f13310a;
        if (rVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        rVar3.k.a(new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String e = MaaAddressBookActivity.this.b().getE();
            int iHashCode = e.hashCode();
            if (iHashCode == -1515427519) {
                if (e.equals("SHIPPER")) {
                    Intent intentC = id.anteraja.maa.common.utils.w.c(MaaAddressBookActivity.this, MaaShipperAddressFormActivity.class);
                    intentC.putExtra("labelTitle", "Detail Pengirim");
                    MaaAddressBookActivity.this.startActivityForResult(intentC, 1018);
                    return;
                }
                return;
            }
            if (iHashCode == -26093073 && e.equals("RECEIVER")) {
                Intent intentC2 = id.anteraja.maa.common.utils.w.c(MaaAddressBookActivity.this, MaaConsigneeAddressFormActivity.class);
                intentC2.putExtra("labelTitle", "Detail Penerima");
                MaaAddressBookActivity.this.startActivityForResult(intentC2, 1019);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaAddressBookActivity$bindViewEvent$3", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", BuildConfig.FLAVOR, "state", BuildConfig.FLAVOR, "onPageScrolled", "position", "positionOffset", BuildConfig.FLAVOR, "positionOffsetPixels", "onPageSelected", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class c implements ViewPager.f {
        @Override // androidx.viewpager.widget.ViewPager.f
        public void b(int i) {
        }

        c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.f
        public void a(int i, float f, int i2) {
            if (i == 0) {
                MaaAddressBookActivity.this.b().c("SHIPPER");
            } else {
                if (i != 1) {
                    return;
                }
                MaaAddressBookActivity.this.b().c("RECEIVER");
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.f
        public void a(int i) {
            if (i == 0) {
                MaaAddressBookActivity.this.b().c("SHIPPER");
            } else {
                if (i != 1) {
                    return;
                }
                MaaAddressBookActivity.this.b().c("RECEIVER");
            }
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
            View viewD = MaaAddressBookActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaAddressBookActivity.this.b().k().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void f() {
        MaaAddressBookViewModel maaAddressBookViewModel = this.f13312c;
        if (maaAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddressBookViewModel.k().a(this, new d());
    }

    static /* synthetic */ void a(MaaAddressBookActivity maaAddressBookActivity, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        maaAddressBookActivity.a(i);
    }

    private final void a(int i) {
        id.anteraja.maa.agent.b.r rVar = this.f13310a;
        if (rVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout.f fVarA = rVar.i.a(i);
        id.anteraja.maa.agent.b.r rVar2 = this.f13310a;
        if (rVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout tabLayout = rVar2.i;
        kotlin.jvm.internal.j.a((Object) tabLayout, "binding.tlHistory");
        tabLayout.setTabGravity(0);
        if (fVarA == null) {
            kotlin.jvm.internal.j.a();
        }
        fVarA.f();
    }

    private final void g() {
        id.anteraja.maa.common.utils.m.a((Activity) this, Integer.valueOf(b.e.v), (CharSequence) "Alamat telah terupdate", true);
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 1018) {
            a(0);
            return;
        }
        if (resultCode == -1 && requestCode == 1019) {
            a(1);
            return;
        }
        if (resultCode == -1 && requestCode == 1020) {
            MaaAddressBookViewModel maaAddressBookViewModel = this.f13312c;
            if (maaAddressBookViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaAddressBookViewModel.F();
            g();
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
