package id.anteraja.maa.agent.view.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaPaket;
import id.anteraja.maa.common.utils.ui.FontTextView;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\u0018\u0000 &2\u00020\u0001:\u0001&B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\"\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\u0012\u0010\u001a\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J-\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\u000e\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\"H\u0016¢\u0006\u0002\u0010#J\b\u0010$\u001a\u00020\u0010H\u0002J\b\u0010%\u001a\u00020\u0010H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006'"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDeliveryProcessActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaDeliveryProcessBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaDeliveryProcessBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaDeliveryProcessBinding;)V", "paket", "Lid/anteraja/maa/agent/model/MaaPaket;", "getPaket", "()Lid/anteraja/maa/agent/model/MaaPaket;", "setPaket", "(Lid/anteraja/maa/agent/model/MaaPaket;)V", "bindViewEvent", BuildConfig.FLAVOR, "checkPermissionCamera", BuildConfig.FLAVOR, "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onRequestPermissionsResult", "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "populateData", "takeImageFromCamera", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDeliveryProcessActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f13430c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.ai f13431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaPaket f13432b;

    public final MaaPaket a() {
        MaaPaket maaPaket = this.f13432b;
        if (maaPaket == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        return maaPaket;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDeliveryProcessActivity$Companion;", BuildConfig.FLAVOR, "()V", "CAMERA_REQUEST_CODE", BuildConfig.FLAVOR, "PERMISSION_CAMERA", "REMARKS_REQUEST_CODE", "agent_release"}, k = 1, mv = {1, 1, 15})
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
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.w);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ity_maa_delivery_process)");
        this.f13431a = (id.anteraja.maa.agent.b.ai) viewDataBindingA;
        b();
        c();
    }

    private final void b() {
        f();
        id.anteraja.maa.agent.b.ai aiVar = this.f13431a;
        if (aiVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView = aiVar.A;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvStatus");
        MaaPaket maaPaket = this.f13432b;
        if (maaPaket == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        fontTextView.setText(maaPaket.getStatus());
        id.anteraja.maa.agent.b.ai aiVar2 = this.f13431a;
        if (aiVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView2 = aiVar2.y;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvName");
        MaaPaket maaPaket2 = this.f13432b;
        if (maaPaket2 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        fontTextView2.setText(maaPaket2.getRecipient());
        id.anteraja.maa.agent.b.ai aiVar3 = this.f13431a;
        if (aiVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView3 = aiVar3.s;
        kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.tvAddress");
        MaaPaket maaPaket3 = this.f13432b;
        if (maaPaket3 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        fontTextView3.setText(maaPaket3.getRecipientAddress());
        id.anteraja.maa.agent.b.ai aiVar4 = this.f13431a;
        if (aiVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView4 = aiVar4.t;
        kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.tvAwb");
        int i = b.l.aq;
        Object[] objArr = new Object[1];
        MaaPaket maaPaket4 = this.f13432b;
        if (maaPaket4 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        objArr[0] = maaPaket4.getAwb();
        fontTextView4.setText(getString(i, objArr));
        id.anteraja.maa.agent.b.ai aiVar5 = this.f13431a;
        if (aiVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView5 = aiVar5.w;
        kotlin.jvm.internal.j.a((Object) fontTextView5, "binding.tvItem");
        int i2 = b.l.aO;
        Object[] objArr2 = new Object[1];
        MaaPaket maaPaket5 = this.f13432b;
        if (maaPaket5 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        objArr2[0] = maaPaket5.getItem();
        fontTextView5.setText(getString(i2, objArr2));
        id.anteraja.maa.agent.b.ai aiVar6 = this.f13431a;
        if (aiVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView6 = aiVar6.z;
        kotlin.jvm.internal.j.a((Object) fontTextView6, "binding.tvService");
        int i3 = b.l.ba;
        Object[] objArr3 = new Object[1];
        MaaPaket maaPaket6 = this.f13432b;
        if (maaPaket6 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        objArr3[0] = maaPaket6.getType();
        fontTextView6.setText(getString(i3, objArr3));
        id.anteraja.maa.agent.b.ai aiVar7 = this.f13431a;
        if (aiVar7 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView7 = aiVar7.v;
        kotlin.jvm.internal.j.a((Object) fontTextView7, "binding.tvDimensi");
        int i4 = b.l.aF;
        Object[] objArr4 = new Object[4];
        objArr4[0] = "2";
        objArr4[1] = "2";
        objArr4[2] = "2";
        MaaPaket maaPaket7 = this.f13432b;
        if (maaPaket7 == null) {
            kotlin.jvm.internal.j.b("paket");
        }
        objArr4[3] = String.valueOf(maaPaket7.getWeight());
        fontTextView7.setText(getString(i4, objArr4));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDeliveryProcessActivity.this.onBackPressed();
        }
    }

    private final void c() {
        id.anteraja.maa.agent.b.ai aiVar = this.f13431a;
        if (aiVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        aiVar.f11239c.setOnClickListener(new b());
        id.anteraja.maa.agent.b.ai aiVar2 = this.f13431a;
        if (aiVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        aiVar2.e.setOnClickListener(new c());
        id.anteraja.maa.agent.b.ai aiVar3 = this.f13431a;
        if (aiVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        aiVar3.f11240d.setOnClickListener(new d());
        id.anteraja.maa.agent.b.ai aiVar4 = this.f13431a;
        if (aiVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        aiVar4.p.setOnClickListener(new e());
        id.anteraja.maa.agent.b.ai aiVar5 = this.f13431a;
        if (aiVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        aiVar5.q.setOnClickListener(new f());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaDeliveryProcessActivity.this.d()) {
                MaaDeliveryProcessActivity.this.e();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDeliveryProcessActivity.this.startActivityForResult(id.anteraja.maa.common.utils.w.c(MaaDeliveryProcessActivity.this, MaaRemarksActivity.class), 12);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDeliveryProcessActivity.this.startActivity(new Intent("android.intent.action.DIAL", Uri.parse("tel:" + MaaDeliveryProcessActivity.this.a().getRecipientPhone())));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDeliveryProcessActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(("https://www.google.com/maps/dir/?api=1&destination=-6.1349289,106.8115147") + "&travelmode=driving")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d() {
        if (androidx.core.content.a.b(this, "android.permission.CAMERA") == 0) {
            return true;
        }
        androidx.core.app.a.a(this, new String[]{"android.permission.CAMERA"}, R.styleable.AppCompatTheme_textAppearanceListItem);
        return false;
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.c(permissions, "permissions");
        kotlin.jvm.internal.j.c(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 101 && grantResults[0] == 0) {
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        startActivityForResult(new Intent("android.media.action.IMAGE_CAPTURE"), 11);
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 11 && resultCode == -1) {
            Intent intent = new Intent(this, (Class<?>) MaaPodPhotoActivity.class);
            Object obj = (data == null || (extras = data.getExtras()) == null) ? null : extras.get("data");
            if (obj == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
            }
            intent.putExtra("data", (Bitmap) obj);
            startActivity(intent);
        }
        if (requestCode == 12 && resultCode == -1) {
            MaaRescheduleDeliveryBsdFragment maaRescheduleDeliveryBsdFragment = new MaaRescheduleDeliveryBsdFragment();
            maaRescheduleDeliveryBsdFragment.a(false);
            maaRescheduleDeliveryBsdFragment.a(getSupportFragmentManager(), getString(b.l.bT));
        }
    }

    private final void f() {
        this.f13432b = new MaaPaket("Sisa Waktu: 2 Jam 14 Menit 11 Detik", "1000000223344", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 0.0d, 4096, null);
    }
}
