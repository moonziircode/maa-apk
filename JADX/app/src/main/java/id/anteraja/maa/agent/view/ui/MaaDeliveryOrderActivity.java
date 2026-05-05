package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaPaket;
import id.anteraja.maa.agent.view.adapter.MaaViewPagerAdapter;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\u0012\u0010\u001a\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u0018H\u0002J\b\u0010\u001e\u001a\u00020\u0018H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001f"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDeliveryOrderActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "adapterDelivery", "Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "getAdapterDelivery", "()Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "setAdapterDelivery", "(Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;)V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaDeliveryOrderBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaDeliveryOrderBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaDeliveryOrderBinding;)V", "paket", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaPaket;", "Lkotlin/collections/ArrayList;", "getPaket", "()Ljava/util/ArrayList;", "setPaket", "(Ljava/util/ArrayList;)V", "bindViewEvent", BuildConfig.FLAVOR, "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "populateList", "selectTab", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDeliveryOrderActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaViewPagerAdapter f13426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public id.anteraja.maa.agent.b.ag f13427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList<MaaPaket> f13428c;

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.v);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ivity_maa_delivery_order)");
        this.f13427b = (id.anteraja.maa.agent.b.ag) viewDataBindingA;
        a();
        b();
    }

    private final void a() {
        d();
        Bundle bundle = new Bundle();
        ArrayList<MaaPaket> arrayList = this.f13428c;
        if (arrayList == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        bundle.putSerializable("paket", arrayList);
        MaaDeliveryOrderPendingFragment maaDeliveryOrderPendingFragment = new MaaDeliveryOrderPendingFragment();
        maaDeliveryOrderPendingFragment.setArguments(bundle);
        MaaDeliveryOrderAbnormalFragment maaDeliveryOrderAbnormalFragment = new MaaDeliveryOrderAbnormalFragment();
        maaDeliveryOrderAbnormalFragment.setArguments(bundle);
        androidx.fragment.app.n supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.a((Object) supportFragmentManager, "supportFragmentManager");
        MaaViewPagerAdapter maaViewPagerAdapter = new MaaViewPagerAdapter(supportFragmentManager);
        this.f13426a = maaViewPagerAdapter;
        if (maaViewPagerAdapter == null) {
            kotlin.jvm.internal.j.b("adapterDelivery");
        }
        String string = getString(b.l.j);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.do_label_pending)");
        maaViewPagerAdapter.a(maaDeliveryOrderPendingFragment, string);
        MaaViewPagerAdapter maaViewPagerAdapter2 = this.f13426a;
        if (maaViewPagerAdapter2 == null) {
            kotlin.jvm.internal.j.b("adapterDelivery");
        }
        String string2 = getString(b.l.i);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.do_label_abnormal)");
        maaViewPagerAdapter2.a(maaDeliveryOrderAbnormalFragment, string2);
        id.anteraja.maa.agent.b.ag agVar = this.f13427b;
        if (agVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ViewPager viewPager = agVar.i;
        kotlin.jvm.internal.j.a((Object) viewPager, "binding.vpDelivery");
        viewPager.setOffscreenPageLimit(2);
        id.anteraja.maa.agent.b.ag agVar2 = this.f13427b;
        if (agVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ViewPager viewPager2 = agVar2.i;
        kotlin.jvm.internal.j.a((Object) viewPager2, "binding.vpDelivery");
        MaaViewPagerAdapter maaViewPagerAdapter3 = this.f13426a;
        if (maaViewPagerAdapter3 == null) {
            kotlin.jvm.internal.j.b("adapterDelivery");
        }
        viewPager2.setAdapter(maaViewPagerAdapter3);
        id.anteraja.maa.agent.b.ag agVar3 = this.f13427b;
        if (agVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout tabLayout = agVar3.g;
        id.anteraja.maa.agent.b.ag agVar4 = this.f13427b;
        if (agVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        tabLayout.setupWithViewPager(agVar4.i);
        c();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDeliveryOrderActivity.this.onBackPressed();
        }
    }

    private final void b() {
        id.anteraja.maa.agent.b.ag agVar = this.f13427b;
        if (agVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        agVar.f11237c.setOnClickListener(new a());
    }

    private final void c() {
        id.anteraja.maa.agent.b.ag agVar = this.f13427b;
        if (agVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout tabLayout = agVar.g;
        if (tabLayout == null) {
            kotlin.jvm.internal.j.a();
        }
        TabLayout.f fVarA = tabLayout.a(0);
        id.anteraja.maa.agent.b.ag agVar2 = this.f13427b;
        if (agVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout tabLayout2 = agVar2.g;
        if (tabLayout2 == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) tabLayout2, "binding.tlDelivery!!");
        tabLayout2.setTabGravity(0);
        if (fVarA == null) {
            kotlin.jvm.internal.j.a();
        }
        fVarA.f();
    }

    private final void d() {
        this.f13428c = kotlin.collections.j.d(new MaaPaket("Sisa Waktu: 2 Jam 14 Menit 11 Detik", "1000000223344", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 0.0d, 4096, null), new MaaPaket("Sisa Waktu: 2 Jam 14 Menit 11 Detik", "1000000223344", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 0.0d, 4096, null), new MaaPaket("Sisa Waktu: 2 Jam 14 Menit 11 Detik", "1000000223344", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 0.0d, 4096, null));
    }
}
