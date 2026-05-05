package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.common.app.CommonLib;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.x, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005)*+,-B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0011J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\bJ\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J\u0018\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0013H\u0016J\u0014\u0010%\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0015J\u0010\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u0013H\u0002J\u0006\u0010(\u001a\u00020\u0011R.\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006."}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter$ViewHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter$HistoryListener;", "(Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter$HistoryListener;)V", "listPaket", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "getListPaket", "()Ljava/util/ArrayList;", "setListPaket", "(Ljava/util/ArrayList;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter$HistoryListener;", "add", BuildConfig.FLAVOR, "lastSize", BuildConfig.FLAVOR, "newList", BuildConfig.FLAVOR, "isUpdate", BuildConfig.FLAVOR, "addLoading", "getItemCount", "getItemViewType", "position", "getOrderNo", BuildConfig.FLAVOR, "paket", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "remove", "size", "removeLoading", "Companion", "HistoryListener", "LoadingViewHolder", "MaaListItemHolder", "ViewHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaHistoryAdapter extends RecyclerView.a<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13201a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<MaaTask> f13202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f13203c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.x$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter$HistoryListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "paket", "Lid/anteraja/maa/agent/model/MaaTask;", "onTrackingClickedListener", "awb", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(MaaTask maaTask);

        void a(String str);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final b getF13203c() {
        return this.f13203c;
    }

    public MaaHistoryAdapter(b bVar) {
        j.c(bVar, "listener");
        this.f13203c = bVar;
        this.f13202b = new ArrayList<>();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.x$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter$Companion;", BuildConfig.FLAVOR, "()V", "VIEW_LOADING", BuildConfig.FLAVOR, "VIEW_TASKLIST", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 0) {
            View viewInflate = layoutInflaterFrom.inflate(b.g.dw, viewGroup, false);
            j.a((Object) viewInflate, "layoutInflater.inflate(\n…lse\n                    )");
            return new d(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(b.g.di, viewGroup, false);
        j.a((Object) viewInflate2, "layoutInflater.inflate(\n…lse\n                    )");
        return new c(this, viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f13202b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemViewType(int position) {
        return this.f13202b.get(position) != null ? 0 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(id.anteraja.maa.agent.view.adapter.MaaHistoryAdapter.e r8, int r9) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.adapter.MaaHistoryAdapter.onBindViewHolder(id.anteraja.maa.agent.view.a.x$e, int):void");
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.x$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaHistoryAdapter$onBindViewHolder$1$1$1", "id/anteraja/maa/agent/view/adapter/MaaHistoryAdapter$$special$$inlined$let$lambda$1"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaTask f13207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f13208c;

        f(MaaTask maaTask, e eVar) {
            this.f13207b = maaTask;
            this.f13208c = eVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaHistoryAdapter.this.getF13203c().a(this.f13207b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.x$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaHistoryAdapter$onBindViewHolder$1$1$2", "id/anteraja/maa/agent/view/adapter/MaaHistoryAdapter$$special$$inlined$let$lambda$2"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaTask f13210b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f13211c;

        g(MaaTask maaTask, e eVar) {
            this.f13210b = maaTask;
            this.f13211c = eVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b f13203c = MaaHistoryAdapter.this.getF13203c();
            String waybillNo = this.f13210b.getWaybillNo();
            if (waybillNo == null) {
                j.a();
            }
            f13203c.a(waybillNo);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.x$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Landroid/view/View;", "(Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static class e extends RecyclerView.x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(View view) {
            super(view);
            j.c(view, "binding");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.x$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter$MaaListItemHolder;", "Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaHistoryAdapter f13205a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(MaaHistoryAdapter maaHistoryAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f13205a = maaHistoryAdapter;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.x$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter$LoadingViewHolder;", "Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MaaHistoryAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class c extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaHistoryAdapter f13204a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MaaHistoryAdapter maaHistoryAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f13204a = maaHistoryAdapter;
        }
    }

    public final void a() {
        this.f13202b.add(null);
        notifyItemInserted(kotlin.collections.j.a((List) this.f13202b));
    }

    public final void a(int i, List<MaaTask> list, boolean z) {
        j.c(list, "newList");
        if (!z) {
            i = 0;
        }
        int size = list.size();
        while (i < size) {
            this.f13202b.add(list.get(i));
            notifyItemInserted(kotlin.collections.j.a((List) this.f13202b));
            i++;
        }
    }

    public final void b() {
        if (this.f13202b.size() > 0) {
            ArrayList<MaaTask> arrayList = this.f13202b;
            if (arrayList.get(kotlin.collections.j.a((List) arrayList)) == null) {
                this.f13202b.remove((Object) null);
                notifyItemRemoved(kotlin.collections.j.a((List) this.f13202b));
            }
        }
    }

    public final void a(List<MaaTask> list) {
        j.c(list, "newList");
        this.f13202b.clear();
        this.f13202b.addAll(list);
        notifyDataSetChanged();
    }

    public final String a(MaaTask maaTask) {
        j.c(maaTask, "paket");
        String waybillNo = maaTask.getWaybillNo();
        if (!(waybillNo == null || waybillNo.length() == 0)) {
            String string = CommonLib.f16471b.a().getString(b.l.aq, maaTask.getWaybillNo());
            j.a((Object) string, "CommonLib.mContext.getSt…t.waybillNo\n            )");
            return string;
        }
        String sourceOrderNo = maaTask.getSourceOrderNo();
        if (!(sourceOrderNo == null || sourceOrderNo.length() == 0)) {
            String string2 = CommonLib.f16471b.a().getString(b.l.au, maaTask.getSourceOrderNo());
            j.a((Object) string2, "CommonLib.mContext.getSt…urceOrderNo\n            )");
            return string2;
        }
        String string3 = CommonLib.f16471b.a().getString(b.l.au, maaTask.getTaskCode());
        j.a((Object) string3, "CommonLib.mContext.getSt…et.taskCode\n            )");
        return string3;
    }
}
