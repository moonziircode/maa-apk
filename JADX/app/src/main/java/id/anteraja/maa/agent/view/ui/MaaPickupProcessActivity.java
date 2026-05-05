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
import id.anteraja.maa.agent.b.ch;
import id.anteraja.maa.agent.model.MaaPaket;
import id.anteraja.maa.agent.view.adapter.MaaPickupProcessAdapter;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0002\n\u001b\u0018\u0000 -2\u00020\u0001:\u0001-B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020\u001eH\u0002J\"\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010(H\u0014J\u0012\u0010)\u001a\u00020\u001e2\b\u0010*\u001a\u0004\u0018\u00010+H\u0014J\b\u0010,\u001a\u00020\u001eH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR*\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001c¨\u0006."}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaPickupProcessActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaPickupProcessBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaPickupProcessBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaPickupProcessBinding;)V", "dialogListener", "id/anteraja/maa/agent/view/ui/MaaPickupProcessActivity$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/MaaPickupProcessActivity$dialogListener$1;", "paket", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaPaket;", "Lkotlin/collections/ArrayList;", "getPaket", "()Ljava/util/ArrayList;", "setPaket", "(Ljava/util/ArrayList;)V", "pickupAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaPickupProcessAdapter;", "getPickupAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaPickupProcessAdapter;", "setPickupAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaPickupProcessAdapter;)V", "pickupListener", "id/anteraja/maa/agent/view/ui/MaaPickupProcessActivity$pickupListener$1", "Lid/anteraja/maa/agent/view/ui/MaaPickupProcessActivity$pickupListener$1;", "bindViewEvent", BuildConfig.FLAVOR, "createDialog", "noAwb", BuildConfig.FLAVOR, "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "populateData", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPickupProcessActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f13721d = new a(null);
    private static String g = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ch f13722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<MaaPaket> f13723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaPickupProcessAdapter f13724c;
    private final e e = new e();
    private final f f = new f();

    public final ArrayList<MaaPaket> a() {
        ArrayList<MaaPaket> arrayList = this.f13723b;
        if (arrayList == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        return arrayList;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaPickupProcessActivity$Companion;", BuildConfig.FLAVOR, "()V", "REMARKS_REQUEST_CODE", BuildConfig.FLAVOR, "awb", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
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
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.X);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ivity_maa_pickup_process)");
        this.f13722a = (ch) viewDataBindingA;
        c();
        d();
    }

    private final void c() {
        e();
        ch chVar = this.f13722a;
        if (chVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView = chVar.s;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvStatus");
        ArrayList<MaaPaket> arrayList = this.f13723b;
        if (arrayList == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        fontTextView.setText(arrayList.get(0).getStatus());
        ch chVar2 = this.f13722a;
        if (chVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView2 = chVar2.r;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvName");
        ArrayList<MaaPaket> arrayList2 = this.f13723b;
        if (arrayList2 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        fontTextView2.setText(arrayList2.get(0).getSender());
        ch chVar3 = this.f13722a;
        if (chVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView3 = chVar3.o;
        kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.tvAddress");
        ArrayList<MaaPaket> arrayList3 = this.f13723b;
        if (arrayList3 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        fontTextView3.setText(arrayList3.get(0).getRecipientAddress());
        MaaPickupProcessActivity maaPickupProcessActivity = this;
        ArrayList<MaaPaket> arrayList4 = this.f13723b;
        if (arrayList4 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        this.f13724c = new MaaPickupProcessAdapter(maaPickupProcessActivity, arrayList4, this.f);
        ch chVar4 = this.f13722a;
        if (chVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = chVar4.m;
        recyclerView.setLayoutManager(new LinearLayoutManager(maaPickupProcessActivity, 1, false));
        MaaPickupProcessAdapter maaPickupProcessAdapter = this.f13724c;
        if (maaPickupProcessAdapter == null) {
            kotlin.jvm.internal.j.b("pickupAdapter");
        }
        recyclerView.setAdapter(maaPickupProcessAdapter);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPickupProcessActivity.this.onBackPressed();
        }
    }

    private final void d() {
        ch chVar = this.f13722a;
        if (chVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        chVar.f11301c.setOnClickListener(new b());
        ch chVar2 = this.f13722a;
        if (chVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        chVar2.k.setOnClickListener(new c());
        ch chVar3 = this.f13722a;
        if (chVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        chVar3.l.setOnClickListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPickupProcessActivity.this.startActivity(new Intent("android.intent.action.DIAL", Uri.parse("tel:" + MaaPickupProcessActivity.this.a().get(0).getSenderPhone())));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPickupProcessActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(("https://www.google.com/maps/dir/?api=1&destination=-6.1349289,106.8115147") + "&travelmode=driving")));
        }
    }

    private final void e() {
        this.f13723b = kotlin.collections.j.d(new MaaPaket("Sisa Waktu: 2 Jam 14 Menit 11 Detik", "1000000223344", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 10000.0d), new MaaPaket("Sisa Waktu: 2 Jam 14 Menit 11 Detik", "1000000223345", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 10000.0d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        Integer numValueOf = Integer.valueOf(b.e.E);
        String string = getString(b.l.bA, new Object[]{str});
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_m…confirm_print_awb, noAwb)");
        String string2 = getString(b.l.C);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_btn_yes)");
        String string3 = getString(b.l.z);
        kotlin.jvm.internal.j.a((Object) string3, "getString(R.string.maa_btn_no)");
        id.anteraja.maa.common.utils.m.b(this, true, numValueOf, string, string2, string3, false, this.e);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPickupProcessActivity$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class e implements CustomDialogListener {
        e() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (ag.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            MaaPickupProcessActivity.this.startActivity(new Intent(MaaPickupProcessActivity.this, (Class<?>) MaaPickupScanActivity.class).putExtra("awb", MaaPickupProcessActivity.g));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPickupProcessActivity$pickupListener$1", "Lid/anteraja/maa/agent/view/adapter/MaaPickupProcessAdapter$PickupProcessListener;", "onPrintAwbClickListener", BuildConfig.FLAVOR, "paket", "Lid/anteraja/maa/agent/model/MaaPaket;", "onRemarksClickListener", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f implements MaaPickupProcessAdapter.b {
        f() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaPickupProcessAdapter.b
        public void a(MaaPaket maaPaket) {
            kotlin.jvm.internal.j.c(maaPaket, "paket");
            MaaPickupProcessActivity.this.startActivityForResult(id.anteraja.maa.common.utils.w.c(MaaPickupProcessActivity.this, MaaRemarksActivity.class), 11);
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaPickupProcessAdapter.b
        public void b(MaaPaket maaPaket) {
            kotlin.jvm.internal.j.c(maaPaket, "paket");
            MaaPickupProcessActivity.g = maaPaket.getAwb();
            MaaPickupProcessActivity.this.b(maaPaket.getAwb());
        }
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 11 && resultCode == -1) {
            MaaRescheduleDeliveryBsdFragment maaRescheduleDeliveryBsdFragment = new MaaRescheduleDeliveryBsdFragment();
            maaRescheduleDeliveryBsdFragment.a(false);
            maaRescheduleDeliveryBsdFragment.a(getSupportFragmentManager(), getString(b.l.bT));
        }
    }
}
