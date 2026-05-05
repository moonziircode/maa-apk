package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.DropoffTask;
import id.anteraja.maa.agent.model.DropoffTasklist;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.l, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003*+,B+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0018\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001e\u001a\u00020\u001aH\u0016J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010!\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010$\u001a\u00020\u00022\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001aH\u0016J\u0014\u0010(\u001a\u00020\u00182\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006-"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/ExpandableListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "mContext", "Landroid/content/Context;", "list", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/DropoffTasklist;", "viewOptions", BuildConfig.FLAVOR, "listener", "Lid/anteraja/maa/agent/view/adapter/ExpandableListAdapter$ItemListListener;", "(Landroid/content/Context;Ljava/util/List;ZLid/anteraja/maa/agent/view/adapter/ExpandableListAdapter$ItemListListener;)V", "getList", "()Ljava/util/List;", "getListener", "()Lid/anteraja/maa/agent/view/adapter/ExpandableListAdapter$ItemListListener;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "getViewOptions", "()Z", "collapseParentRow", BuildConfig.FLAVOR, "position", BuildConfig.FLAVOR, "expandOrCollapseParentItem", "singleBoarding", "expandParentRow", "getItemCount", "getItemId", BuildConfig.FLAVOR, "getItemViewType", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "tasks", "ChildViewHolder", "GroupViewHolder", "ItemListListener", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ExpandableListAdapter extends RecyclerView.a<RecyclerView.x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f13075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<DropoffTasklist> f13076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f13077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f13078d;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.l$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/ExpandableListAdapter$ItemListListener;", BuildConfig.FLAVOR, "onOptionClickListener", BuildConfig.FLAVOR, "task", "Lid/anteraja/maa/agent/model/DropoffTask;", "position", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface c {
        void a(DropoffTask dropoffTask, int i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public long getItemId(int position) {
        return position;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final c getF13078d() {
        return this.f13078d;
    }

    public ExpandableListAdapter(Context context, List<DropoffTasklist> list, boolean z, c cVar) {
        j.c(context, "mContext");
        j.c(list, "list");
        j.c(cVar, "listener");
        this.f13075a = context;
        this.f13076b = list;
        this.f13077c = z;
        this.f13078d = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public RecyclerView.x onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        if (i == 0) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(b.g.bi, viewGroup, false);
            j.a((Object) viewInflate, "LayoutInflater.from(pare…arent_item, parent,false)");
            return new b(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(b.g.bg, viewGroup, false);
        j.a((Object) viewInflate2, "LayoutInflater.from(pare…child_item, parent,false)");
        return new a(viewInflate2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02ef  */
    @Override // androidx.recyclerview.widget.RecyclerView.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.x r14, int r15) {
        /*
            Method dump skipped, instruction units count: 996
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.adapter.ExpandableListAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$x, int):void");
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.l$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/ExpandableListAdapter$onBindViewHolder$1$2"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DropoffTasklist f13080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f13081c;

        d(DropoffTasklist dropoffTasklist, int i) {
            this.f13080b = dropoffTasklist;
            this.f13081c = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ExpandableListAdapter.this.a(this.f13080b, this.f13081c);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.l$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/ExpandableListAdapter$onBindViewHolder$1$3"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DropoffTasklist f13083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f13084c;

        e(DropoffTasklist dropoffTasklist, int i) {
            this.f13083b = dropoffTasklist;
            this.f13084c = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ExpandableListAdapter.this.a(this.f13083b, this.f13084c);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.l$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/ExpandableListAdapter$onBindViewHolder$2$3"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DropoffTask f13085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ExpandableListAdapter f13086b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DropoffTasklist f13087c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f13088d;

        f(DropoffTask dropoffTask, ExpandableListAdapter expandableListAdapter, DropoffTasklist dropoffTasklist, int i) {
            this.f13085a = dropoffTask;
            this.f13086b = expandableListAdapter;
            this.f13087c = dropoffTasklist;
            this.f13088d = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f13086b.getF13078d().a(this.f13085a, this.f13088d);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f13076b.size();
    }

    public final void a(List<DropoffTasklist> list) {
        j.c(list, "tasks");
        this.f13076b.clear();
        this.f13076b.addAll(list);
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(DropoffTasklist dropoffTasklist, int i) {
        if (dropoffTasklist.isExpanded()) {
            b(i);
        } else {
            a(i);
        }
    }

    private final void a(int i) {
        DropoffTasklist dropoffTasklist = this.f13076b.get(i);
        ArrayList<DropoffTask> tasks = dropoffTasklist.getTasks();
        dropoffTasklist.setExpanded(true);
        if (dropoffTasklist.getType() == 0) {
            for (DropoffTask dropoffTask : tasks) {
                DropoffTasklist dropoffTasklist2 = new DropoffTasklist(null, 0, null, 0, false, 31, null);
                dropoffTasklist2.setType(1);
                ArrayList arrayList = new ArrayList();
                arrayList.add(dropoffTask);
                dropoffTasklist2.getTasks().addAll(arrayList);
                i++;
                this.f13076b.add(i, dropoffTasklist2);
            }
            notifyDataSetChanged();
        }
    }

    private final void b(int i) {
        ArrayList<DropoffTask> tasks = this.f13076b.get(i).getTasks();
        this.f13076b.get(i).setExpanded(false);
        if (this.f13076b.get(i).getType() == 0) {
            if (tasks != null) {
                for (DropoffTask dropoffTask : tasks) {
                    this.f13076b.remove(i + 1);
                }
            }
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemViewType(int position) {
        return this.f13076b.get(position).getType();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.l$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/ExpandableListAdapter$GroupViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "row", "Landroid/view/View;", "(Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class b extends RecyclerView.x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            j.c(view, "row");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.l$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/ExpandableListAdapter$ChildViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "row", "Landroid/view/View;", "(Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a extends RecyclerView.x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            j.c(view, "row");
        }
    }
}
