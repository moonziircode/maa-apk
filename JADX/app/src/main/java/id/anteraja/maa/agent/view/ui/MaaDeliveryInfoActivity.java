package id.anteraja.maa.agent.view.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaPaket;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.ui.FontTextView;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\u0012\u0010\u0016\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0013H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDeliveryInfoActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaDeliveryInfoBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaDeliveryInfoBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaDeliveryInfoBinding;)V", "dialogListener", "id/anteraja/maa/agent/view/ui/MaaDeliveryInfoActivity$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/MaaDeliveryInfoActivity$dialogListener$1;", "paket", "Lid/anteraja/maa/agent/model/MaaPaket;", "getPaket", "()Lid/anteraja/maa/agent/model/MaaPaket;", "setPaket", "(Lid/anteraja/maa/agent/model/MaaPaket;)V", "bindViewEvent", BuildConfig.FLAVOR, "createDialog", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "populateData", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDeliveryInfoActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.ae f13418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaPaket f13419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f13420c = new e();

    public final MaaPaket a() {
        MaaPaket maaPaket = this.f13419b;
        if (maaPaket == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        return maaPaket;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.u);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…tivity_maa_delivery_info)");
        this.f13418a = (id.anteraja.maa.agent.b.ae) viewDataBindingA;
        b();
        c();
    }

    private final void b() {
        d();
        id.anteraja.maa.agent.b.ae aeVar = this.f13418a;
        if (aeVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView = aeVar.z;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvStatus");
        MaaPaket maaPaket = this.f13419b;
        if (maaPaket == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        fontTextView.setText(maaPaket.getStatus());
        id.anteraja.maa.agent.b.ae aeVar2 = this.f13418a;
        if (aeVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView2 = aeVar2.x;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvName");
        MaaPaket maaPaket2 = this.f13419b;
        if (maaPaket2 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        fontTextView2.setText(maaPaket2.getRecipient());
        id.anteraja.maa.agent.b.ae aeVar3 = this.f13418a;
        if (aeVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView3 = aeVar3.r;
        kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.tvAddress");
        MaaPaket maaPaket3 = this.f13419b;
        if (maaPaket3 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        fontTextView3.setText(maaPaket3.getRecipientAddress());
        id.anteraja.maa.agent.b.ae aeVar4 = this.f13418a;
        if (aeVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView4 = aeVar4.s;
        kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.tvAwb");
        int i = b.l.aq;
        Object[] objArr = new Object[1];
        MaaPaket maaPaket4 = this.f13419b;
        if (maaPaket4 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        objArr[0] = maaPaket4.getAwb();
        fontTextView4.setText(getString(i, objArr));
        id.anteraja.maa.agent.b.ae aeVar5 = this.f13418a;
        if (aeVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView5 = aeVar5.v;
        kotlin.jvm.internal.j.a((Object) fontTextView5, "binding.tvItem");
        int i2 = b.l.aO;
        Object[] objArr2 = new Object[1];
        MaaPaket maaPaket5 = this.f13419b;
        if (maaPaket5 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        objArr2[0] = maaPaket5.getItem();
        fontTextView5.setText(getString(i2, objArr2));
        id.anteraja.maa.agent.b.ae aeVar6 = this.f13418a;
        if (aeVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView6 = aeVar6.y;
        kotlin.jvm.internal.j.a((Object) fontTextView6, "binding.tvService");
        int i3 = b.l.ba;
        Object[] objArr3 = new Object[1];
        MaaPaket maaPaket6 = this.f13419b;
        if (maaPaket6 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        objArr3[0] = maaPaket6.getType();
        fontTextView6.setText(getString(i3, objArr3));
        id.anteraja.maa.agent.b.ae aeVar7 = this.f13418a;
        if (aeVar7 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView7 = aeVar7.u;
        kotlin.jvm.internal.j.a((Object) fontTextView7, "binding.tvDimensi");
        int i4 = b.l.aF;
        Object[] objArr4 = new Object[4];
        objArr4[0] = "2";
        objArr4[1] = "2";
        objArr4[2] = "2";
        MaaPaket maaPaket7 = this.f13419b;
        if (maaPaket7 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        objArr4[3] = String.valueOf(maaPaket7.getWeight());
        fontTextView7.setText(getString(i4, objArr4));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDeliveryInfoActivity.this.onBackPressed();
        }
    }

    private final void c() {
        id.anteraja.maa.agent.b.ae aeVar = this.f13418a;
        if (aeVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        aeVar.f11235c.setOnClickListener(new a());
        id.anteraja.maa.agent.b.ae aeVar2 = this.f13418a;
        if (aeVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        aeVar2.f11236d.setOnClickListener(new b());
        id.anteraja.maa.agent.b.ae aeVar3 = this.f13418a;
        if (aeVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        aeVar3.o.setOnClickListener(new c());
        id.anteraja.maa.agent.b.ae aeVar4 = this.f13418a;
        if (aeVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        aeVar4.p.setOnClickListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDeliveryInfoActivity.this.e();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDeliveryInfoActivity.this.startActivity(new Intent("android.intent.action.DIAL", Uri.parse("tel:" + MaaDeliveryInfoActivity.this.a().getRecipientPhone())));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDeliveryInfoActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(("https://www.google.com/maps/dir/?api=1&destination=-6.1349289,106.8115147") + "&travelmode=driving")));
        }
    }

    private final void d() {
        this.f13419b = new MaaPaket("Sisa Waktu: 2 Jam 14 Menit 11 Detik", "1000000223344", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 0.0d, 4096, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        Integer numValueOf = Integer.valueOf(b.e.A);
        String string = getString(b.l.bx);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_msg_confirm_delivery)");
        String string2 = getString(b.l.C);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_btn_yes)");
        String string3 = getString(b.l.z);
        kotlin.jvm.internal.j.a((Object) string3, "getString(R.string.maa_btn_no)");
        id.anteraja.maa.common.utils.m.b(this, true, numValueOf, string, string2, string3, false, this.f13420c);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDeliveryInfoActivity$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class e implements CustomDialogListener {
        e() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (t.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            MaaDeliveryInfoActivity.this.startActivity(id.anteraja.maa.common.utils.w.b(MaaDeliveryInfoActivity.this, MaaDeliveryProcessActivity.class));
        }
    }
}
