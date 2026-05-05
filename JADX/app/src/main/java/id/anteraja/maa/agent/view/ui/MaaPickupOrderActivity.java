package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.cf;
import id.anteraja.maa.agent.view.adapter.MaaViewPagerAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\u0012\u0010\u001a\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u0018H\u0002J\b\u0010\u001e\u001a\u00020\u0018H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006 "}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaPickupOrderActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaPickupOrderBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaPickupOrderBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaPickupOrderBinding;)V", "deliveryAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "getDeliveryAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "setDeliveryAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;)V", "paket", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/view/ui/MaaPickupOrderActivity$MaaPaketCollection;", "Lkotlin/collections/ArrayList;", "getPaket", "()Ljava/util/ArrayList;", "setPaket", "(Ljava/util/ArrayList;)V", "bindViewEvent", BuildConfig.FLAVOR, "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "populateList", "selectTab", "MaaPaketCollection", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPickupOrderActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaViewPagerAdapter f13713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public cf f13714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList<MaaPaketCollection> f13715c;

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.W);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ctivity_maa_pickup_order)");
        this.f13714b = (cf) viewDataBindingA;
        a();
        b();
    }

    private final void a() {
        d();
        Bundle bundle = new Bundle();
        ArrayList<MaaPaketCollection> arrayList = this.f13715c;
        if (arrayList == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        bundle.putSerializable("paket", arrayList);
        MaaPickupOrderPendingFragment maaPickupOrderPendingFragment = new MaaPickupOrderPendingFragment();
        maaPickupOrderPendingFragment.setArguments(bundle);
        MaaPickupOrderAbnormalFragment maaPickupOrderAbnormalFragment = new MaaPickupOrderAbnormalFragment();
        maaPickupOrderAbnormalFragment.setArguments(bundle);
        androidx.fragment.app.n supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.a((Object) supportFragmentManager, "supportFragmentManager");
        MaaViewPagerAdapter maaViewPagerAdapter = new MaaViewPagerAdapter(supportFragmentManager);
        this.f13713a = maaViewPagerAdapter;
        if (maaViewPagerAdapter == null) {
            kotlin.jvm.internal.j.b("deliveryAdapter");
        }
        String string = getString(b.l.j);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.do_label_pending)");
        maaViewPagerAdapter.a(maaPickupOrderPendingFragment, string);
        MaaViewPagerAdapter maaViewPagerAdapter2 = this.f13713a;
        if (maaViewPagerAdapter2 == null) {
            kotlin.jvm.internal.j.b("deliveryAdapter");
        }
        String string2 = getString(b.l.i);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.do_label_abnormal)");
        maaViewPagerAdapter2.a(maaPickupOrderAbnormalFragment, string2);
        cf cfVar = this.f13714b;
        if (cfVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ViewPager viewPager = cfVar.i;
        viewPager.setOffscreenPageLimit(2);
        MaaViewPagerAdapter maaViewPagerAdapter3 = this.f13713a;
        if (maaViewPagerAdapter3 == null) {
            kotlin.jvm.internal.j.b("deliveryAdapter");
        }
        viewPager.setAdapter(maaViewPagerAdapter3);
        cf cfVar2 = this.f13714b;
        if (cfVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout tabLayout = cfVar2.g;
        cf cfVar3 = this.f13714b;
        if (cfVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        tabLayout.setupWithViewPager(cfVar3.i);
        c();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPickupOrderActivity.this.onBackPressed();
        }
    }

    private final void b() {
        cf cfVar = this.f13714b;
        if (cfVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cfVar.f11299c.setOnClickListener(new b());
    }

    private final void c() {
        cf cfVar = this.f13714b;
        if (cfVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout.f fVarA = cfVar.g.a(0);
        cf cfVar2 = this.f13714b;
        if (cfVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout tabLayout = cfVar2.g;
        kotlin.jvm.internal.j.a((Object) tabLayout, "binding.tlPickup");
        tabLayout.setTabGravity(0);
        if (fVarA == null) {
            kotlin.jvm.internal.j.a();
        }
        fVarA.f();
    }

    private final void d() {
        this.f13715c = kotlin.collections.j.d(new MaaPaketCollection("Sisa Waktu: 2 Jam 14 Menit 11 Detik", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", 2), new MaaPaketCollection("Sisa Waktu: 2 Jam 14 Menit 11 Detik", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", 1));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.MaaPickupOrderActivity$a, reason: from toString */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010¨\u0006 "}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaPickupOrderActivity$MaaPaketCollection;", "Ljava/io/Serializable;", "status", BuildConfig.FLAVOR, "sender", "senderAddress", "count", BuildConfig.FLAVOR, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getCount", "()I", "setCount", "(I)V", "getSender", "()Ljava/lang/String;", "setSender", "(Ljava/lang/String;)V", "getSenderAddress", "setSenderAddress", "getStatus", "setStatus", "component1", "component2", "component3", "component4", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final /* data */ class MaaPaketCollection implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from toString */
        private String status;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from toString */
        private String sender;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from toString */
        private String senderAddress;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from toString */
        private int count;

        public boolean equals(Object other) {
            if (this != other) {
                if (other instanceof MaaPaketCollection) {
                    MaaPaketCollection maaPaketCollection = (MaaPaketCollection) other;
                    if (kotlin.jvm.internal.j.a((Object) this.status, (Object) maaPaketCollection.status) && kotlin.jvm.internal.j.a((Object) this.sender, (Object) maaPaketCollection.sender) && kotlin.jvm.internal.j.a((Object) this.senderAddress, (Object) maaPaketCollection.senderAddress)) {
                        if (this.count == maaPaketCollection.count) {
                        }
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            String str = this.status;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.sender;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.senderAddress;
            return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.count;
        }

        public String toString() {
            return "MaaPaketCollection(status=" + this.status + ", sender=" + this.sender + ", senderAddress=" + this.senderAddress + ", count=" + this.count + ")";
        }

        public MaaPaketCollection(String str, String str2, String str3, int i) {
            kotlin.jvm.internal.j.c(str, "status");
            kotlin.jvm.internal.j.c(str2, "sender");
            kotlin.jvm.internal.j.c(str3, "senderAddress");
            this.status = str;
            this.sender = str2;
            this.senderAddress = str3;
            this.count = i;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSender() {
            return this.sender;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getSenderAddress() {
            return this.senderAddress;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getCount() {
            return this.count;
        }
    }
}
