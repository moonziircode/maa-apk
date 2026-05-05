package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaPaket;
import id.anteraja.maa.agent.view.adapter.MaaHistoryDropoffAdapter;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\u0012\u0010\u001a\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u0018H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001e"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaHistoryDeliveryInfoActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaHistoryPickupInfoBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaHistoryPickupInfoBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaHistoryPickupInfoBinding;)V", "deliveryAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaHistoryDropoffAdapter;", "getDeliveryAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaHistoryDropoffAdapter;", "setDeliveryAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaHistoryDropoffAdapter;)V", "listPaket", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaPaket;", "Lkotlin/collections/ArrayList;", "getListPaket", "()Ljava/util/ArrayList;", "setListPaket", "(Ljava/util/ArrayList;)V", "bindViewEvent", BuildConfig.FLAVOR, "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "populateList", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaHistoryDeliveryInfoActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.bp f13608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaHistoryDropoffAdapter f13609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList<MaaPaket> f13610c;

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.O);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…_maa_history_pickup_info)");
        this.f13608a = (id.anteraja.maa.agent.b.bp) viewDataBindingA;
        a();
        b();
    }

    private final void a() {
        c();
        id.anteraja.maa.agent.b.bp bpVar = this.f13608a;
        if (bpVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ConstraintLayout constraintLayout = bpVar.f;
        kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clRemarks");
        constraintLayout.setVisibility(8);
        id.anteraja.maa.agent.b.bp bpVar2 = this.f13608a;
        if (bpVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView = bpVar2.s;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvStatus");
        ArrayList<MaaPaket> arrayList = this.f13610c;
        if (arrayList == null) {
            kotlin.jvm.internal.j.b("listPaket");
        }
        fontTextView.setText(arrayList.get(0).getStatus());
        id.anteraja.maa.agent.b.bp bpVar3 = this.f13608a;
        if (bpVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView2 = bpVar3.l;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvName");
        ArrayList<MaaPaket> arrayList2 = this.f13610c;
        if (arrayList2 == null) {
            kotlin.jvm.internal.j.b("listPaket");
        }
        fontTextView2.setText(arrayList2.get(0).getSender());
        id.anteraja.maa.agent.b.bp bpVar4 = this.f13608a;
        if (bpVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView3 = bpVar4.k;
        kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.tvAddress");
        ArrayList<MaaPaket> arrayList3 = this.f13610c;
        if (arrayList3 == null) {
            kotlin.jvm.internal.j.b("listPaket");
        }
        fontTextView3.setText(arrayList3.get(0).getSenderAddress());
        id.anteraja.maa.agent.b.bp bpVar5 = this.f13608a;
        if (bpVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView4 = bpVar5.o;
        kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.tvPhone");
        ArrayList<MaaPaket> arrayList4 = this.f13610c;
        if (arrayList4 == null) {
            kotlin.jvm.internal.j.b("listPaket");
        }
        fontTextView4.setText(arrayList4.get(0).getSenderPhone());
        MaaHistoryDeliveryInfoActivity maaHistoryDeliveryInfoActivity = this;
        ArrayList<MaaPaket> arrayList5 = this.f13610c;
        if (arrayList5 == null) {
            kotlin.jvm.internal.j.b("listPaket");
        }
        this.f13609b = new MaaHistoryDropoffAdapter(maaHistoryDeliveryInfoActivity, arrayList5);
        id.anteraja.maa.agent.b.bp bpVar6 = this.f13608a;
        if (bpVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = bpVar6.i;
        recyclerView.setLayoutManager(new LinearLayoutManager(maaHistoryDeliveryInfoActivity, 1, false));
        MaaHistoryDropoffAdapter maaHistoryDropoffAdapter = this.f13609b;
        if (maaHistoryDropoffAdapter == null) {
            kotlin.jvm.internal.j.b("deliveryAdapter");
        }
        recyclerView.setAdapter(maaHistoryDropoffAdapter);
        id.anteraja.maa.agent.b.bp bpVar7 = this.f13608a;
        if (bpVar7 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ConstraintLayout constraintLayout2 = bpVar7.f;
        kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clRemarks");
        constraintLayout2.setVisibility(0);
        id.anteraja.maa.agent.b.bp bpVar8 = this.f13608a;
        if (bpVar8 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView5 = bpVar8.r;
        kotlin.jvm.internal.j.a((Object) fontTextView5, "binding.tvRemarksNo");
        fontTextView5.setText("17");
        id.anteraja.maa.agent.b.bp bpVar9 = this.f13608a;
        if (bpVar9 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView6 = bpVar9.q;
        kotlin.jvm.internal.j.a((Object) fontTextView6, "binding.tvRemarksDesc");
        fontTextView6.setText("Alasan cuaca (penundaan penerimaan / pengiriman barang)");
        id.anteraja.maa.agent.b.bp bpVar10 = this.f13608a;
        if (bpVar10 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView7 = bpVar10.n;
        kotlin.jvm.internal.j.a((Object) fontTextView7, "binding.tvNotesValue");
        fontTextView7.setText("Hujan deras tiba”");
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaHistoryDeliveryInfoActivity.this.onBackPressed();
        }
    }

    private final void b() {
        id.anteraja.maa.agent.b.bp bpVar = this.f13608a;
        if (bpVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bpVar.f11280c.setOnClickListener(new a());
    }

    private final void c() {
        this.f13610c = kotlin.collections.j.d(new MaaPaket("Delivery Selesai", "1000000223344", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 0.0d, 4096, null), new MaaPaket("Delivery Selesai", "1000000223344", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 0.0d, 4096, null), new MaaPaket("Delivery Selesai", "1000000223344", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 0.0d, 4096, null));
    }
}
