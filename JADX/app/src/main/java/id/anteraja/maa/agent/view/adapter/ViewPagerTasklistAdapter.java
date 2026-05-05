package id.anteraja.maa.agent.view.adapter;

import androidx.fragment.app.e;
import androidx.fragment.app.n;
import androidx.lifecycle.i;
import androidx.viewpager2.adapter.a;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.bg, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/ViewPagerTasklistAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fManager", "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "tabs", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "Lkotlin/collections/ArrayList;", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;Ljava/util/ArrayList;)V", "NUM_TABS", BuildConfig.FLAVOR, "getTabs", "()Ljava/util/ArrayList;", "createFragment", "position", "getItemCount", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ViewPagerTasklistAdapter extends a {
    private final int e;
    private final ArrayList<e> f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPagerTasklistAdapter(n nVar, i iVar, ArrayList<e> arrayList) {
        super(nVar, iVar);
        j.c(nVar, "fManager");
        j.c(iVar, "lifecycle");
        j.c(arrayList, "tabs");
        this.f = arrayList;
        this.e = arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount, reason: from getter */
    public int getE() {
        return this.e;
    }

    @Override // androidx.viewpager2.adapter.a
    public e a(int i) {
        e eVar = this.f.get(i);
        j.a((Object) eVar, "tabs.get(position)");
        return eVar;
    }
}
