package id.anteraja.maa.agent.view.adapter;

import androidx.fragment.app.e;
import androidx.fragment.app.n;
import androidx.lifecycle.i;
import androidx.viewpager2.adapter.a;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.view.ui.pickuptitip.TitipTasksScannedFragment;
import id.anteraja.maa.agent.view.ui.pickuptitip.TitipTasksUnscannedFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.be, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/ViewPager2TitipPickupAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;)V", "NUM_TABS", BuildConfig.FLAVOR, "createFragment", "Landroidx/fragment/app/Fragment;", "position", "getItemCount", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ViewPager2TitipPickupAdapter extends a {
    private final int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPager2TitipPickupAdapter(n nVar, i iVar) {
        super(nVar, iVar);
        j.c(nVar, "fragmentManager");
        j.c(iVar, "lifecycle");
        this.e = 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount, reason: from getter */
    public int getE() {
        return this.e;
    }

    @Override // androidx.viewpager2.adapter.a
    public e a(int i) {
        if (i == 0) {
            return new TitipTasksUnscannedFragment();
        }
        if (i == 1) {
            return new TitipTasksScannedFragment();
        }
        return new TitipTasksUnscannedFragment();
    }
}
