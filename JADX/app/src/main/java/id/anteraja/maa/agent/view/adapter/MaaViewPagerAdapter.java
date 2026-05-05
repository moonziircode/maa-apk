package id.anteraja.maa.agent.view.adapter;

import androidx.fragment.app.e;
import androidx.fragment.app.n;
import androidx.fragment.app.x;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aq, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\nJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u0010H\u0017R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0006j\b\u0012\u0004\u0012\u00020\n`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "fm", "Landroidx/fragment/app/FragmentManager;", "(Landroidx/fragment/app/FragmentManager;)V", "mFragmentList", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "Lkotlin/collections/ArrayList;", "mFragmentTitleList", BuildConfig.FLAVOR, "addFragment", BuildConfig.FLAVOR, "fragment", "title", "getCount", BuildConfig.FLAVOR, "getItem", "position", "getPageTitle", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaViewPagerAdapter extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<e> f12868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<String> f12869b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaaViewPagerAdapter(n nVar) {
        super(nVar);
        j.c(nVar, "fm");
        this.f12868a = new ArrayList<>();
        this.f12869b = new ArrayList<>();
    }

    @Override // androidx.fragment.app.x
    public e a(int i) {
        e eVar = this.f12868a.get(i);
        j.a((Object) eVar, "mFragmentList[position]");
        return eVar;
    }

    public final void a(e eVar, String str) {
        j.c(eVar, "fragment");
        j.c(str, "title");
        this.f12868a.add(eVar);
        this.f12869b.add(str);
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence b(int i) {
        return this.f12869b.get(i);
    }

    @Override // androidx.viewpager.widget.a
    public int b() {
        return this.f12868a.size();
    }
}
