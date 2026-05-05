package id.anteraja.maa.agent.view.ui.rsadelivery;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.d;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ha;
import id.anteraja.maa.common.utils.w;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\f\u001a\u00020\rH\u0002J\u0012\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lid/anteraja/maa/agent/view/ui/rsadelivery/DetailPaketActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentDeliveryDetailPaketBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentDeliveryDetailPaketBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentDeliveryDetailPaketBinding;)V", "checkCameraPermission", BuildConfig.FLAVOR, "initViewEvent", "isCameraPermissionGranted", BuildConfig.FLAVOR, "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DetailPaketActivity extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ha f16177a;

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingA = e.a(this, b.g.bx);
        j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ry_detail_paket\n        )");
        this.f16177a = (ha) viewDataBindingA;
        a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DetailPaketActivity.this.b();
        }
    }

    private final void a() {
        ha haVar = this.f16177a;
        if (haVar == null) {
            j.b("binding");
        }
        haVar.g.setOnClickListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        if (c()) {
            startActivity(w.b(this, DeliveryPodPicActivity.class));
        } else {
            androidx.core.app.a.a(this, new String[]{"android.permission.CAMERA"}, 1011);
        }
    }

    private final boolean c() {
        return androidx.core.content.a.b(getBaseContext(), "android.permission.CAMERA") == 0;
    }
}
