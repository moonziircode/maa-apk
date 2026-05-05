package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaCommision;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.q, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005\"#$%&B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u000fJ\b\u0010\u0017\u001a\u00020\u0011H\u0016J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0016J\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0011H\u0016J\u0018\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0011H\u0016J\u0014\u0010 \u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013J\u0006\u0010!\u001a\u00020\u000fR%\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006'"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter$ViewHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter$ItemListener;", "(Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter$ItemListener;)V", "listCommision", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaCommision;", "Lkotlin/collections/ArrayList;", "getListCommision", "()Ljava/util/ArrayList;", "getListener", "()Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter$ItemListener;", "add", BuildConfig.FLAVOR, "lastSize", BuildConfig.FLAVOR, "newList", BuildConfig.FLAVOR, "isUpdate", BuildConfig.FLAVOR, "addLoading", "getItemCount", "getItemViewType", "position", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "removeLoading", "Companion", "ItemListener", "ListItemViewHolder", "LoadingViewHolder", "ViewHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDetailCommisionAdapter extends RecyclerView.a<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13134a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<MaaCommision> f13135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f13136c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.q$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter$ItemListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "paket", "Lid/anteraja/maa/agent/model/MaaCommision;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(MaaCommision maaCommision);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final b getF13136c() {
        return this.f13136c;
    }

    public MaaDetailCommisionAdapter(b bVar) {
        j.c(bVar, "listener");
        this.f13136c = bVar;
        this.f13135b = new ArrayList<>();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.q$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter$Companion;", BuildConfig.FLAVOR, "()V", "VIEW_LIST", BuildConfig.FLAVOR, "VIEW_LOADING", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 0) {
            View viewInflate = layoutInflaterFrom.inflate(b.g.dq, viewGroup, false);
            j.a((Object) viewInflate, "layoutInflater.inflate(\n…lse\n                    )");
            return new c(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(b.g.di, viewGroup, false);
        j.a((Object) viewInflate2, "layoutInflater.inflate(R…a_loading, parent, false)");
        return new d(this, viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemViewType(int position) {
        return this.f13135b.get(position) != null ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f13135b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(e eVar, int i) {
        j.c(eVar, "holder");
        MaaCommision maaCommision = this.f13135b.get(i);
        if (maaCommision != null) {
            String awb = maaCommision.getAwb();
            if (awb == null) {
                awb = "-";
            }
            String type = maaCommision.getType();
            Object weight = maaCommision.getWeight();
            if (weight == null) {
                weight = "-";
            }
            String commissionType = maaCommision.getCommissionType();
            String str = commissionType != null ? commissionType : "-";
            View view = eVar.itemView;
            j.a((Object) view, "holder.itemView");
            FontTextView fontTextView = (FontTextView) view.findViewById(b.f.hl);
            j.a((Object) fontTextView, "holder.itemView.ftvDate");
            fontTextView.setText(maaCommision.getOrderDate());
            View view2 = eVar.itemView;
            j.a((Object) view2, "holder.itemView");
            FontTextView fontTextView2 = (FontTextView) view2.findViewById(b.f.hq);
            j.a((Object) fontTextView2, "holder.itemView.ftvKomisi");
            fontTextView2.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf((int) maaCommision.getValue()))));
            if (j.a((Object) type, (Object) "RENT_PLACE_COMMISSION")) {
                View view3 = eVar.itemView;
                j.a((Object) view3, "holder.itemView");
                FontTextView fontTextView3 = (FontTextView) view3.findViewById(b.f.hb);
                j.a((Object) fontTextView3, "holder.itemView.ftvActivity");
                fontTextView3.setText(CommonLib.f16471b.a().getString(b.l.bQ));
            } else if (j.a((Object) str, (Object) "PER_PARCEL_MARKETPLACE")) {
                View view4 = eVar.itemView;
                j.a((Object) view4, "holder.itemView");
                FontTextView fontTextView4 = (FontTextView) view4.findViewById(b.f.hb);
                j.a((Object) fontTextView4, "holder.itemView.ftvActivity");
                fontTextView4.setText(CommonLib.f16471b.a().getString(b.l.r) + "\nAWB: " + awb + " {" + weight + " kg}");
            } else {
                View view5 = eVar.itemView;
                j.a((Object) view5, "holder.itemView");
                FontTextView fontTextView5 = (FontTextView) view5.findViewById(b.f.hb);
                j.a((Object) fontTextView5, "holder.itemView.ftvActivity");
                fontTextView5.setText(maaCommision.getType() + "\nAWB: " + awb + " {" + weight + " kg}");
            }
            View view6 = eVar.itemView;
            j.a((Object) view6, "holder.itemView");
            ((ConstraintLayout) view6.findViewById(b.f.dd)).setOnClickListener(new f(eVar, maaCommision));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.q$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter$onBindViewHolder$1$1$1", "id/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f13140b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MaaCommision f13141c;

        f(e eVar, MaaCommision maaCommision) {
            this.f13140b = eVar;
            this.f13141c = maaCommision;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDetailCommisionAdapter.this.getF13136c().a(this.f13141c);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.q$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Landroid/view/View;", "(Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static class e extends RecyclerView.x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(View view) {
            super(view);
            j.c(view, "binding");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.q$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter$ListItemViewHolder;", "Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class c extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaDetailCommisionAdapter f13137a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MaaDetailCommisionAdapter maaDetailCommisionAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f13137a = maaDetailCommisionAdapter;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.q$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter$LoadingViewHolder;", "Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MaaDetailCommisionAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaDetailCommisionAdapter f13138a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(MaaDetailCommisionAdapter maaDetailCommisionAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f13138a = maaDetailCommisionAdapter;
        }
    }

    public final void a(int i, List<MaaCommision> list, boolean z) {
        j.c(list, "newList");
        if (!z) {
            i = 0;
        }
        int size = list.size();
        while (i < size) {
            this.f13135b.add(list.get(i));
            notifyItemInserted(kotlin.collections.j.a((List) this.f13135b));
            i++;
        }
    }

    public final void a(List<MaaCommision> list) {
        j.c(list, "newList");
        this.f13135b.clear();
        this.f13135b.addAll(list);
        notifyDataSetChanged();
    }

    public final void a() {
        this.f13135b.add(null);
        notifyItemInserted(kotlin.collections.j.a((List) this.f13135b));
    }

    public final void b() {
        if (this.f13135b.size() > 0) {
            ArrayList<MaaCommision> arrayList = this.f13135b;
            if (arrayList.get(kotlin.collections.j.a((List) arrayList)) == null) {
                this.f13135b.remove((Object) null);
                notifyItemRemoved(kotlin.collections.j.a((List) this.f13135b));
            }
        }
    }
}
