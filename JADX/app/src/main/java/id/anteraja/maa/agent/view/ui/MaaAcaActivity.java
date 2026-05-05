package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaAcaActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaAcaBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaAcaBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaAcaBinding;)V", "bindViewEvent", BuildConfig.FLAVOR, "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaAcaActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.p f13308a;

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.k);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte….layout.activity_maa_aca)");
        this.f13308a = (id.anteraja.maa.agent.b.p) viewDataBindingA;
        a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaAcaActivity.this.onBackPressed();
        }
    }

    private final void a() {
        id.anteraja.maa.agent.b.p pVar = this.f13308a;
        if (pVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        pVar.f11995c.setOnClickListener(new a());
    }
}
