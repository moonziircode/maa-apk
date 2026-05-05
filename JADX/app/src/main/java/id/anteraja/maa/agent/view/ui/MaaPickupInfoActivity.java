package id.anteraja.maa.agent.view.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.cd;
import id.anteraja.maa.agent.model.MaaPaket;
import id.anteraja.maa.agent.view.adapter.MaaPickupInfoAdapter;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u001bH\u0002J\u0012\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\b\u0010!\u001a\u00020\u001bH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR*\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\""}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaPickupInfoActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaPickupInfoBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaPickupInfoBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaPickupInfoBinding;)V", "dialogListener", "id/anteraja/maa/agent/view/ui/MaaPickupInfoActivity$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/MaaPickupInfoActivity$dialogListener$1;", "paket", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaPaket;", "Lkotlin/collections/ArrayList;", "getPaket", "()Ljava/util/ArrayList;", "setPaket", "(Ljava/util/ArrayList;)V", "pickupAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaPickupInfoAdapter;", "getPickupAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaPickupInfoAdapter;", "setPickupAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaPickupInfoAdapter;)V", "bindViewEvent", BuildConfig.FLAVOR, "createDialog", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "populateData", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPickupInfoActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public cd f13704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<MaaPaket> f13705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaPickupInfoAdapter f13706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f13707d = new e();

    public final ArrayList<MaaPaket> a() {
        ArrayList<MaaPaket> arrayList = this.f13705b;
        if (arrayList == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        return arrayList;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.V);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…activity_maa_pickup_info)");
        this.f13704a = (cd) viewDataBindingA;
        b();
        c();
    }

    private final void b() {
        d();
        cd cdVar = this.f13704a;
        if (cdVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView = cdVar.u;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvStatus");
        ArrayList<MaaPaket> arrayList = this.f13705b;
        if (arrayList == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        fontTextView.setText(arrayList.get(0).getStatus());
        cd cdVar2 = this.f13704a;
        if (cdVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView2 = cdVar2.t;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvName");
        ArrayList<MaaPaket> arrayList2 = this.f13705b;
        if (arrayList2 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        fontTextView2.setText(arrayList2.get(0).getSender());
        cd cdVar3 = this.f13704a;
        if (cdVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView3 = cdVar3.q;
        kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.tvAddress");
        ArrayList<MaaPaket> arrayList3 = this.f13705b;
        if (arrayList3 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        fontTextView3.setText(arrayList3.get(0).getRecipientAddress());
        MaaPickupInfoActivity maaPickupInfoActivity = this;
        ArrayList<MaaPaket> arrayList4 = this.f13705b;
        if (arrayList4 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        this.f13706c = new MaaPickupInfoAdapter(maaPickupInfoActivity, arrayList4);
        cd cdVar4 = this.f13704a;
        if (cdVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = cdVar4.o;
        recyclerView.setLayoutManager(new LinearLayoutManager(maaPickupInfoActivity, 1, false));
        MaaPickupInfoAdapter maaPickupInfoAdapter = this.f13706c;
        if (maaPickupInfoAdapter == null) {
            kotlin.jvm.internal.j.b("pickupAdapter");
        }
        recyclerView.setAdapter(maaPickupInfoAdapter);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPickupInfoActivity.this.onBackPressed();
        }
    }

    private final void c() {
        cd cdVar = this.f13704a;
        if (cdVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cdVar.f11297c.setOnClickListener(new a());
        cd cdVar2 = this.f13704a;
        if (cdVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cdVar2.f11298d.setOnClickListener(new b());
        cd cdVar3 = this.f13704a;
        if (cdVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cdVar3.m.setOnClickListener(new c());
        cd cdVar4 = this.f13704a;
        if (cdVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cdVar4.n.setOnClickListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPickupInfoActivity.this.e();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPickupInfoActivity.this.startActivity(new Intent("android.intent.action.DIAL", Uri.parse("tel:" + MaaPickupInfoActivity.this.a().get(0).getSenderPhone())));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPickupInfoActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(("https://www.google.com/maps/dir/?api=1&destination=-6.1349289,106.8115147") + "&travelmode=driving")));
        }
    }

    private final void d() {
        this.f13705b = kotlin.collections.j.d(new MaaPaket("Sisa Waktu: 2 Jam 14 Menit 11 Detik", "1000000223344", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 10000.0d), new MaaPaket("Sisa Waktu: 2 Jam 14 Menit 11 Detik", "1000000223345", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 10000.0d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        Integer numValueOf = Integer.valueOf(b.e.A);
        String string = getString(b.l.bz);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_msg_confirm_pickup)");
        String string2 = getString(b.l.C);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_btn_yes)");
        String string3 = getString(b.l.z);
        kotlin.jvm.internal.j.a((Object) string3, "getString(R.string.maa_btn_no)");
        id.anteraja.maa.common.utils.m.b(this, true, numValueOf, string, string2, string3, false, this.f13707d);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPickupInfoActivity$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class e implements CustomDialogListener {
        e() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (ad.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            MaaPickupInfoActivity.this.startActivity(id.anteraja.maa.common.utils.w.b(MaaPickupInfoActivity.this, MaaPickupProcessActivity.class));
        }
    }
}
