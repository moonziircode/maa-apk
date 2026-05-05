package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.DeliveryTask;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.f, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005$%&'(B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J.\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0011J\b\u0010\u0018\u001a\u00020\u0013H\u0016J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013H\u0016J\u0018\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0013H\u0016J\u0018\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0013H\u0016J\u001e\u0010!\u001a\u00020\u00112\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tJ\u0006\u0010#\u001a\u00020\u0011R.\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006)"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter$ViewHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter$DeliveryTaskListener;", "(Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter$DeliveryTaskListener;)V", "list", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/DeliveryTask;", "Lkotlin/collections/ArrayList;", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter$DeliveryTaskListener;", "add", BuildConfig.FLAVOR, "lastSize", BuildConfig.FLAVOR, "listSerah", "isUpdate", BuildConfig.FLAVOR, "addLoading", "getItemCount", "getItemViewType", "position", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "listTask", "removeLoading", "Companion", "DeliveryTaskListener", "MaaListSerahItemHolder", "ViewHolder", "ViewHolderLoading", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DeliveryTaskAdapter extends RecyclerView.a<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13032a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<DeliveryTask> f13033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f13034c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.f$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter$DeliveryTaskListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "task", "Lid/anteraja/maa/agent/model/DeliveryTask;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(DeliveryTask deliveryTask);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getF13034c() {
        return this.f13034c;
    }

    public DeliveryTaskAdapter(b bVar) {
        j.c(bVar, "listener");
        this.f13034c = bVar;
        this.f13033b = kotlin.collections.j.d(new DeliveryTask("AACA-XXXXX", "100000234567890", "Esa Amelia", "Jl. Kemayoran Gempol, RT.4/RW.1, Utan Panjang,", "2 Kg", "Biskuit", "1"), new DeliveryTask("AACA-XXXXX", "100000234567890", "Esa Amelia", "Jl. Kemayoran Gempol, RT.4/RW.1, Utan Panjang,", "2 Kg", "Biskuit", "1"), new DeliveryTask("AACA-XXXXX", "100000234567890", "Esa Amelia", "Jl. Kemayoran Gempol, RT.4/RW.1, Utan Panjang,", "2 Kg", "Biskuit", "1"));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.f$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter$Companion;", BuildConfig.FLAVOR, "()V", "VIEW_LOADING", BuildConfig.FLAVOR, "VIEW_SERAH", "agent_release"}, k = 1, mv = {1, 1, 15})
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
            View viewInflate = layoutInflaterFrom.inflate(b.g.ba, viewGroup, false);
            j.a((Object) viewInflate, "layoutInflater.inflate(\n…lse\n                    )");
            return new c(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(b.g.di, viewGroup, false);
        j.a((Object) viewInflate2, "layoutInflater.inflate(\n…lse\n                    )");
        return new e(this, viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f13033b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemViewType(int position) {
        return this.f13033b.get(position) != null ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(d dVar, int i) {
        j.c(dVar, "holder");
        if (dVar instanceof c) {
            DeliveryTask deliveryTask = this.f13033b.get(i);
            j.a((Object) dVar.itemView, "holder.itemView");
            View view = dVar.itemView;
            j.a((Object) view, "holder.itemView");
            FontTextView fontTextView = (FontTextView) view.findViewById(b.f.tx);
            j.a((Object) fontTextView, "holder.itemView.tvValue1");
            fontTextView.setText(deliveryTask != null ? deliveryTask.getBookedCode() : null);
            View view2 = dVar.itemView;
            j.a((Object) view2, "holder.itemView");
            FontTextView fontTextView2 = (FontTextView) view2.findViewById(b.f.ty);
            j.a((Object) fontTextView2, "holder.itemView.tvValue2");
            fontTextView2.setText(deliveryTask != null ? deliveryTask.getWaybill() : null);
            View view3 = dVar.itemView;
            j.a((Object) view3, "holder.itemView");
            FontTextView fontTextView3 = (FontTextView) view3.findViewById(b.f.tz);
            j.a((Object) fontTextView3, "holder.itemView.tvValue3");
            fontTextView3.setText(deliveryTask != null ? deliveryTask.getReceiver() : null);
            View view4 = dVar.itemView;
            j.a((Object) view4, "holder.itemView");
            FontTextView fontTextView4 = (FontTextView) view4.findViewById(b.f.tA);
            j.a((Object) fontTextView4, "holder.itemView.tvValue4");
            fontTextView4.setText(deliveryTask != null ? deliveryTask.getAddress() : null);
            View view5 = dVar.itemView;
            j.a((Object) view5, "holder.itemView");
            ((CardView) view5.findViewById(b.f.eX)).setOnClickListener(new f(dVar, deliveryTask));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.f$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f13038b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeliveryTask f13039c;

        f(d dVar, DeliveryTask deliveryTask) {
            this.f13038b = dVar;
            this.f13039c = deliveryTask;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.f13039c != null) {
                DeliveryTaskAdapter.this.getF13034c().a(this.f13039c);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.f$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static class d extends RecyclerView.x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            j.c(view, "itemView");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.f$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter$ViewHolderLoading;", "Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeliveryTaskAdapter f13036a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(DeliveryTaskAdapter deliveryTaskAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f13036a = deliveryTaskAdapter;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.f$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter$MaaListSerahItemHolder;", "Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeliveryTaskAdapter f13035a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(DeliveryTaskAdapter deliveryTaskAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f13035a = deliveryTaskAdapter;
        }
    }
}
