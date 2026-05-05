package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ni;
import id.anteraja.maa.agent.model.MaaTariff;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aa, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001e\u001fB/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u0014\u001a\u00020\u0013H\u0016J\u001c\u0010\u0015\u001a\u00020\u00162\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0013H\u0016J\u001c\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0013H\u0016J\u001e\u0010\u001d\u001a\u00020\u00162\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR*\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaOngkirListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaOngkirListAdapter$DurationViewHolder;", "context", "Landroid/content/Context;", "durationList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTariff;", "Lkotlin/collections/ArrayList;", "listener", "Lid/anteraja/maa/agent/view/adapter/MaaOngkirListAdapter$DurationListener;", "(Landroid/content/Context;Ljava/util/ArrayList;Lid/anteraja/maa/agent/view/adapter/MaaOngkirListAdapter$DurationListener;)V", "getContext", "()Landroid/content/Context;", "getDurationList", "()Ljava/util/ArrayList;", "setDurationList", "(Ljava/util/ArrayList;)V", "selectedPosition", BuildConfig.FLAVOR, "getItemCount", "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateListDuration", "DurationListener", "DurationViewHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaOngkirListAdapter extends RecyclerView.a<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f12739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f12740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<MaaTariff> f12741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f12742d;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aa$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaOngkirListAdapter$DurationListener;", BuildConfig.FLAVOR, "onSelectDuration", BuildConfig.FLAVOR, "tariff", "Lid/anteraja/maa/agent/model/MaaTariff;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
    }

    public MaaOngkirListAdapter(Context context, ArrayList<MaaTariff> arrayList, a aVar) {
        j.c(context, "context");
        j.c(arrayList, "durationList");
        this.f12740b = context;
        this.f12741c = arrayList;
        this.f12742d = aVar;
        this.f12739a = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        ViewDataBinding viewDataBindingA = e.a(LayoutInflater.from(viewGroup.getContext()), b.g.dD, viewGroup, false);
        j.a((Object) viewDataBindingA, "DataBindingUtil.inflate(…      false\n            )");
        return new b(this, (ni) viewDataBindingA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount */
    public int getE() {
        return this.f12741c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0151  */
    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(id.anteraja.maa.agent.view.adapter.MaaOngkirListAdapter.b r10, int r11) {
        /*
            Method dump skipped, instruction units count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.adapter.MaaOngkirListAdapter.onBindViewHolder(id.anteraja.maa.agent.view.a.aa$b, int):void");
    }

    public final void a(ArrayList<MaaTariff> arrayList) {
        j.c(arrayList, "durationList");
        this.f12741c.clear();
        this.f12741c.addAll(arrayList);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aa$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaOngkirListAdapter$DurationViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/MaaOngkirListItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/MaaOngkirListAdapter;Lid/anteraja/maa/agent/databinding/MaaOngkirListItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/MaaOngkirListItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class b extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaOngkirListAdapter f12743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ni f12744b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MaaOngkirListAdapter maaOngkirListAdapter, ni niVar) {
            super(niVar.d());
            j.c(niVar, "binding");
            this.f12743a = maaOngkirListAdapter;
            this.f12744b = niVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ni getF12744b() {
            return this.f12744b;
        }
    }
}
