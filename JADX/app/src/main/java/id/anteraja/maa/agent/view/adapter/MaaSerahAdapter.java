package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.SenderRecipient;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.al, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005#$%&'B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J.\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0011J\b\u0010\u0018\u001a\u00020\u0013H\u0016J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013H\u0016J\u0018\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0013H\u0016J\u0018\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0013H\u0016J\u001e\u0010!\u001a\u00020\u00112\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tJ\u0006\u0010\"\u001a\u00020\u0011R.\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006("}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter$ViewHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter$SerahListener;", "(Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter$SerahListener;)V", "list", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter$SerahListener;", "add", BuildConfig.FLAVOR, "lastSize", BuildConfig.FLAVOR, "listSerah", "isUpdate", BuildConfig.FLAVOR, "addLoading", "getItemCount", "getItemViewType", "position", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "removeLoading", "Companion", "MaaListSerahItemHolder", "SerahListener", "ViewHolder", "ViewHolderLoading", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSerahAdapter extends RecyclerView.a<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12833a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<MaaTask> f12834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f12835c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.al$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter$SerahListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "serah", "Lid/anteraja/maa/agent/model/MaaTask;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface c {
        void a(MaaTask maaTask);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final c getF12835c() {
        return this.f12835c;
    }

    public MaaSerahAdapter(c cVar) {
        j.c(cVar, "listener");
        this.f12835c = cVar;
        this.f12834b = new ArrayList<>();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.al$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter$Companion;", BuildConfig.FLAVOR, "()V", "VIEW_LOADING", BuildConfig.FLAVOR, "VIEW_SERAH", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 0) {
            View viewInflate = layoutInflaterFrom.inflate(b.g.dw, viewGroup, false);
            j.a((Object) viewInflate, "layoutInflater.inflate(\n…lse\n                    )");
            return new b(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(b.g.di, viewGroup, false);
        j.a((Object) viewInflate2, "layoutInflater.inflate(\n…lse\n                    )");
        return new e(this, viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f12834b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemViewType(int position) {
        return this.f12834b.get(position) != null ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(d dVar, int i) {
        SenderRecipient recipientInfo;
        SenderRecipient recipientInfo2;
        j.c(dVar, "holder");
        if (dVar instanceof b) {
            MaaTask maaTask = this.f12834b.get(i);
            j.a((Object) dVar.itemView, "holder.itemView");
            View view = dVar.itemView;
            j.a((Object) view, "holder.itemView");
            FontTextView fontTextView = (FontTextView) view.findViewById(b.f.sF);
            j.a((Object) fontTextView, "holder.itemView.tvStatus");
            fontTextView.setText("Menunggu Anteraja");
            View view2 = dVar.itemView;
            j.a((Object) view2, "holder.itemView");
            FontTextView fontTextView2 = (FontTextView) view2.findViewById(b.f.of);
            j.a((Object) fontTextView2, "holder.itemView.tvAwb");
            Context contextA = CommonLib.f16471b.a();
            int i2 = b.l.aq;
            Object[] objArr = new Object[1];
            String address = null;
            objArr[0] = maaTask != null ? maaTask.getWaybillNo() : null;
            fontTextView2.setText(contextA.getString(i2, objArr));
            View view3 = dVar.itemView;
            j.a((Object) view3, "holder.itemView");
            FontTextView fontTextView3 = (FontTextView) view3.findViewById(b.f.rX);
            j.a((Object) fontTextView3, "holder.itemView.tvRecipient");
            Context contextA2 = CommonLib.f16471b.a();
            int i3 = b.l.bh;
            Object[] objArr2 = new Object[1];
            objArr2[0] = (maaTask == null || (recipientInfo2 = maaTask.getRecipientInfo()) == null) ? null : recipientInfo2.getName();
            fontTextView3.setText(contextA2.getString(i3, objArr2));
            View view4 = dVar.itemView;
            j.a((Object) view4, "holder.itemView");
            FontTextView fontTextView4 = (FontTextView) view4.findViewById(b.f.rY);
            j.a((Object) fontTextView4, "holder.itemView.tvRecipientPhone");
            if (maaTask != null && (recipientInfo = maaTask.getRecipientInfo()) != null) {
                address = recipientInfo.getAddress();
            }
            fontTextView4.setText(address);
            View view5 = dVar.itemView;
            j.a((Object) view5, "holder.itemView");
            ((ConstraintLayout) view5.findViewById(b.f.dq)).setOnClickListener(new f(dVar, maaTask));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.al$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaSerahAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f12839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MaaTask f12840c;

        f(d dVar, MaaTask maaTask) {
            this.f12839b = dVar;
            this.f12840c = maaTask;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.f12840c != null) {
                MaaSerahAdapter.this.getF12835c().a(this.f12840c);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.al$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static class d extends RecyclerView.x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            j.c(view, "itemView");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.al$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter$ViewHolderLoading;", "Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaSerahAdapter f12837a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(MaaSerahAdapter maaSerahAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f12837a = maaSerahAdapter;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.al$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter$MaaListSerahItemHolder;", "Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MaaSerahAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaSerahAdapter f12836a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MaaSerahAdapter maaSerahAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f12836a = maaSerahAdapter;
        }
    }

    public final void a(int i, ArrayList<MaaTask> arrayList, boolean z) {
        j.c(arrayList, "listSerah");
        if (!z) {
            i = 0;
        }
        int size = arrayList.size();
        while (i < size) {
            this.f12834b.add(arrayList.get(i));
            notifyItemInserted(kotlin.collections.j.a((List) this.f12834b));
            i++;
        }
    }

    public final void a() {
        this.f12834b.add(null);
        notifyItemInserted(kotlin.collections.j.a((List) this.f12834b));
    }

    public final void b() {
        try {
            if (this.f12834b.size() > 0) {
                ArrayList<MaaTask> arrayList = this.f12834b;
                if (arrayList.get(kotlin.collections.j.a((List) arrayList)) == null) {
                    this.f12834b.remove((Object) null);
                    notifyItemRemoved(kotlin.collections.j.a((List) this.f12834b));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(ArrayList<MaaTask> arrayList) {
        j.c(arrayList, "listSerah");
        this.f12834b.clear();
        this.f12834b.addAll(arrayList);
        notifyDataSetChanged();
    }
}
