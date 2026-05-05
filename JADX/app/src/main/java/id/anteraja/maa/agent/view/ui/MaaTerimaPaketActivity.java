package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.dx;
import id.anteraja.maa.agent.view.adapter.MaaDropoffInformasiOrderAdapter;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaTerimaPaketActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaTerimaPaketBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaTerimaPaketBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaTerimaPaketBinding;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaDropoffInformasiOrderAdapter;", "bindViewEvent", BuildConfig.FLAVOR, "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaTerimaPaketActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dx f14001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MaaDropoffInformasiOrderAdapter f14002b;

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.as);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ctivity_maa_terima_paket)");
        this.f14001a = (dx) viewDataBindingA;
        a();
        b();
    }

    private final void a() {
        dx dxVar = this.f14001a;
        if (dxVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = dxVar.h;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        MaaDropoffInformasiOrderAdapter maaDropoffInformasiOrderAdapter = this.f14002b;
        if (maaDropoffInformasiOrderAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(maaDropoffInformasiOrderAdapter);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaTerimaPaketActivity.this.onBackPressed();
        }
    }

    private final void b() {
        dx dxVar = this.f14001a;
        if (dxVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dxVar.f11362c.setOnClickListener(new a());
    }
}
