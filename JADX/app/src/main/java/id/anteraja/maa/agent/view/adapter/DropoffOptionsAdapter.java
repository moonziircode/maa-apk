package id.anteraja.maa.agent.view.adapter;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.i;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.DropoffFeature;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.k, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005'()*+B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0011J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0016J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0013H\u0016J\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0013H\u0016J\u0018\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0013H\u0016J\u0014\u0010%\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0015J\u0006\u0010&\u001a\u00020\u0011R.\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006,"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter$ViewHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter$listListener;", "(Lid/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter$listListener;)V", "list", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/DropoffFeature;", "Lkotlin/collections/ArrayList;", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter$listListener;", "add", BuildConfig.FLAVOR, "lastSize", BuildConfig.FLAVOR, "newOrder", BuildConfig.FLAVOR, "isUpdate", BuildConfig.FLAVOR, "addLoading", "getImage", "name", BuildConfig.FLAVOR, "getItemCount", "getItemViewType", "position", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "removeLoading", "Companion", "ListItemHolder", "LoadingViewHolder", "ViewHolder", "listListener", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DropoffOptionsAdapter extends RecyclerView.a<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13067a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<DropoffFeature> f13068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f13069c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.k$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter$listListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "option", "Lid/anteraja/maa/agent/model/DropoffFeature;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface e {
        void a(DropoffFeature dropoffFeature);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final e getF13069c() {
        return this.f13069c;
    }

    public DropoffOptionsAdapter(e eVar) {
        j.c(eVar, "listener");
        this.f13069c = eVar;
        this.f13068b = new ArrayList<>();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.k$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter$Companion;", BuildConfig.FLAVOR, "()V", "VIEW_LIST", BuildConfig.FLAVOR, "VIEW_LOADING", "agent_release"}, k = 1, mv = {1, 1, 15})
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
            View viewInflate = layoutInflaterFrom.inflate(b.g.be, viewGroup, false);
            j.a((Object) viewInflate, "layoutInflater.inflate(\n…lse\n                    )");
            return new b(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(b.g.di, viewGroup, false);
        j.a((Object) viewInflate2, "layoutInflater.inflate(\n…lse\n                    )");
        return new c(this, viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount */
    public int getE() {
        return this.f13068b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemViewType(int position) {
        return this.f13068b.get(position) != null ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(d dVar, int i) {
        j.c(dVar, "holder");
        if (dVar instanceof b) {
            DropoffFeature dropoffFeature = this.f13068b.get(i);
            if (dropoffFeature != null) {
                if (dropoffFeature.getEnable()) {
                    View view = dVar.itemView;
                    j.a((Object) view, "holder.itemView");
                    ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(b.f.dW);
                    j.a((Object) constraintLayout, "holder.itemView.clParent");
                    constraintLayout.setVisibility(0);
                } else {
                    View view2 = dVar.itemView;
                    j.a((Object) view2, "holder.itemView");
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) view2.findViewById(b.f.dW);
                    j.a((Object) constraintLayout2, "holder.itemView.clParent");
                    constraintLayout2.setVisibility(8);
                }
                View view3 = dVar.itemView;
                j.a((Object) view3, "holder.itemView");
                ((ConstraintLayout) view3.findViewById(b.f.dq)).setOnClickListener(new f(dropoffFeature, dVar));
                View view4 = dVar.itemView;
                j.a((Object) view4, "holder.itemView");
                FontTextView fontTextView = (FontTextView) view4.findViewById(b.f.pQ);
                j.a((Object) fontTextView, "holder.itemView.tvLabel");
                fontTextView.setText(dropoffFeature.getLabel());
                i<Drawable> iVarA = com.bumptech.glide.b.b(new CommonLib().a()).a(Integer.valueOf(dropoffFeature.getIcon()));
                View view5 = dVar.itemView;
                j.a((Object) view5, "holder.itemView");
                iVarA.a((ImageView) view5.findViewById(b.f.jt));
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.k$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter$onBindViewHolder$1$1$1", "id/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter$$special$$inlined$let$lambda$1"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DropoffFeature f13073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d f13074c;

        f(DropoffFeature dropoffFeature, d dVar) {
            this.f13073b = dropoffFeature;
            this.f13074c = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DropoffOptionsAdapter.this.getF13069c().a(this.f13073b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.k$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Landroid/view/View;", "(Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static class d extends RecyclerView.x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            j.c(view, "binding");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.k$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter$ListItemHolder;", "Lid/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DropoffOptionsAdapter f13070a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(DropoffOptionsAdapter dropoffOptionsAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f13070a = dropoffOptionsAdapter;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.k$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter$LoadingViewHolder;", "Lid/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DropoffOptionsAdapter f13071a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(DropoffOptionsAdapter dropoffOptionsAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f13071a = dropoffOptionsAdapter;
        }
    }

    public final void a(List<DropoffFeature> list) {
        j.c(list, "newOrder");
        this.f13068b.clear();
        this.f13068b.addAll(list);
        notifyDataSetChanged();
    }
}
