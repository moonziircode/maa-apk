package id.anteraja.maa.agent.view.ui.rsadelivery;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.d;
import androidx.core.g.v;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.fragment.app.n;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.hd;
import id.anteraja.maa.agent.view.adapter.MaaViewPagerAdapter;
import id.anteraja.maa.common.utils.UiHelper;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0010J\u0012\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\b\u0010\u0016\u001a\u00020\u0010H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lid/anteraja/maa/agent/view/ui/rsadelivery/DeliveryTaskActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "adapterViewPager", "Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "getAdapterViewPager", "()Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "setAdapterViewPager", "(Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;)V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentDeliveryTaskBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentDeliveryTaskBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentDeliveryTaskBinding;)V", "initView", BuildConfig.FLAVOR, "initViewPager", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "selectTab", "setupTabLayout", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DeliveryTaskActivity extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public hd f16175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaViewPagerAdapter f16176b;

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingA = e.a(this, b.g.bz);
        j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…t_delivery_task\n        )");
        this.f16175a = (hd) viewDataBindingA;
        n supportFragmentManager = getSupportFragmentManager();
        j.a((Object) supportFragmentManager, "supportFragmentManager");
        this.f16176b = new MaaViewPagerAdapter(supportFragmentManager);
        a();
        b();
    }

    public final void a() {
        if (getIntent().getBooleanExtra("submitTask", false)) {
            UiHelper uiHelper = UiHelper.f16652a;
            hd hdVar = this.f16175a;
            if (hdVar == null) {
                j.b("binding");
            }
            View viewD = hdVar.d();
            j.a((Object) viewD, "binding.root");
            uiHelper.b(viewD, "Paket Berhasil Dikirimkan");
        }
    }

    public final void b() {
        DeliverySerahTerimaFragment deliverySerahTerimaFragment = new DeliverySerahTerimaFragment();
        DeliveryTertundaFragment deliveryTertundaFragment = new DeliveryTertundaFragment();
        DeliveryAbnormalFragment deliveryAbnormalFragment = new DeliveryAbnormalFragment();
        MaaViewPagerAdapter maaViewPagerAdapter = this.f16176b;
        if (maaViewPagerAdapter == null) {
            j.b("adapterViewPager");
        }
        maaViewPagerAdapter.a(deliverySerahTerimaFragment, "Serah Terima");
        MaaViewPagerAdapter maaViewPagerAdapter2 = this.f16176b;
        if (maaViewPagerAdapter2 == null) {
            j.b("adapterViewPager");
        }
        maaViewPagerAdapter2.a(deliveryTertundaFragment, "Tertunda");
        MaaViewPagerAdapter maaViewPagerAdapter3 = this.f16176b;
        if (maaViewPagerAdapter3 == null) {
            j.b("adapterViewPager");
        }
        maaViewPagerAdapter3.a(deliveryAbnormalFragment, "Abnormal");
        hd hdVar = this.f16175a;
        if (hdVar == null) {
            j.b("binding");
        }
        ViewPager viewPager = hdVar.i;
        viewPager.setOffscreenPageLimit(3);
        MaaViewPagerAdapter maaViewPagerAdapter4 = this.f16176b;
        if (maaViewPagerAdapter4 == null) {
            j.b("adapterViewPager");
        }
        viewPager.setAdapter(maaViewPagerAdapter4);
        hd hdVar2 = this.f16175a;
        if (hdVar2 == null) {
            j.b("binding");
        }
        TabLayout tabLayout = hdVar2.f;
        hd hdVar3 = this.f16175a;
        if (hdVar3 == null) {
            j.b("binding");
        }
        tabLayout.setupWithViewPager(hdVar3.i);
        c();
        d();
    }

    private final void c() {
        hd hdVar = this.f16175a;
        if (hdVar == null) {
            j.b("binding");
        }
        View childAt = hdVar.f.getChildAt(0);
        if (childAt instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) childAt;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = viewGroup.getChildAt(i);
                j.a((Object) childAt2, "tabStrip.getChildAt(i)");
                if ((childAt2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && viewGroup.getChildCount() > 1) {
                    ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                    if (layoutParams == null) {
                        throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = 5;
                    ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
                    if (layoutParams2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = 5;
                }
                v.a(childAt2, androidx.appcompat.a.a.a.b(this, b.e.K));
            }
        }
    }

    private final void d() {
        hd hdVar = this.f16175a;
        if (hdVar == null) {
            j.b("binding");
        }
        TabLayout.f fVarA = hdVar.f.a(1);
        hd hdVar2 = this.f16175a;
        if (hdVar2 == null) {
            j.b("binding");
        }
        TabLayout tabLayout = hdVar2.f;
        j.a((Object) tabLayout, "binding.tlInfo");
        tabLayout.setTabGravity(0);
        if (fVarA == null) {
            j.a();
        }
        fVarA.f();
    }
}
