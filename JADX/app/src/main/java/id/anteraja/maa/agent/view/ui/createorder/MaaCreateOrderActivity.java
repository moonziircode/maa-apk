package id.anteraja.maa.agent.view.ui.createorder;

import android.os.Bundle;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.p;
import androidx.navigation.s;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createorder/MaaCreateOrderActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "initGraph", BuildConfig.FLAVOR, "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaCreateOrderActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MaaCreateOrderViewModel f15041a;

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ae aeVarA = new ah(this).a(MaaCreateOrderViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…derViewModel::class.java)");
        MaaCreateOrderViewModel maaCreateOrderViewModel = (MaaCreateOrderViewModel) aeVarA;
        this.f15041a = maaCreateOrderViewModel;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel.b(com.d.a.a.a.a("addressBookEnabled", false));
        setContentView(b.g.t);
        b();
    }

    private final void b() {
        a();
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15041a;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel.aW();
        MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.f15041a;
        if (maaCreateOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel2.bG();
    }

    public final void a() {
        androidx.fragment.app.e eVarC = getSupportFragmentManager().c(b.f.li);
        if (eVarC == null) {
            throw new TypeCastException("null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        }
        NavHostFragment navHostFragment = (NavHostFragment) eVarC;
        androidx.navigation.j jVarA = navHostFragment.a();
        kotlin.jvm.internal.j.a((Object) jVarA, "navHostFragment.navController");
        s sVarE = jVarA.e();
        kotlin.jvm.internal.j.a((Object) sVarE, "navHostFragment.navController.navInflater");
        p pVarA = sVarE.a(b.j.f11213a);
        kotlin.jvm.internal.j.a((Object) pVarA, "graphInflater.inflate(R.…_create_order_navigation)");
        androidx.navigation.j jVarA2 = navHostFragment.a();
        kotlin.jvm.internal.j.a((Object) jVarA2, "navHostFragment.navController");
        pVarA.d(getIntent().getBooleanExtra("MAA_MAA", false) ? b.f.le : b.f.ld);
        jVarA2.a(pVarA);
    }
}
