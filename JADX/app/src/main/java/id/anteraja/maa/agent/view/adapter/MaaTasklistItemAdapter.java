package id.anteraja.maa.agent.view.adapter;

import android.content.res.Resources;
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
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.MaaTaskList;
import id.anteraja.maa.agent.model.SenderRecipient;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.Constants;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ab;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.an, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005+,-./B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0011J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0016J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0013H\u0016J\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0013H\u0016J\u0018\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0013H\u0016J\u0014\u0010%\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0015J\u0006\u0010&\u001a\u00020\u0011J\u001e\u0010'\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00022\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020*R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R.\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\n0\tj\n\u0012\u0006\u0012\u0004\u0018\u00010\n`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u00060"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter$ViewHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter$taskListListener;", "(Lid/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter$taskListListener;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter$taskListListener;", "orderList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTaskList;", "Lkotlin/collections/ArrayList;", "getOrderList", "()Ljava/util/ArrayList;", "setOrderList", "(Ljava/util/ArrayList;)V", "add", BuildConfig.FLAVOR, "lastSize", BuildConfig.FLAVOR, "newOrder", BuildConfig.FLAVOR, "isUpdate", BuildConfig.FLAVOR, "addLoading", "getImage", "name", BuildConfig.FLAVOR, "getItemCount", "getItemViewType", "position", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "removeLoading", "setupMode", "taskList", "shipper", "Lid/anteraja/maa/agent/model/SenderRecipient;", "Companion", "ListItemHolder", "LoadingViewHolder", "ViewHolder", "taskListListener", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaTasklistItemAdapter extends RecyclerView.a<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12851a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<MaaTaskList> f12852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f12853c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.an$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter$taskListListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "taskList", "Lid/anteraja/maa/agent/model/MaaTaskList;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface f {
        void a(MaaTaskList maaTaskList);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final f getF12853c() {
        return this.f12853c;
    }

    public MaaTasklistItemAdapter(f fVar) {
        j.c(fVar, "listener");
        this.f12853c = fVar;
        this.f12852b = new ArrayList<>();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.an$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter$Companion;", BuildConfig.FLAVOR, "()V", "VIEW_LOADING", BuildConfig.FLAVOR, "VIEW_TASKLIST", "agent_release"}, k = 1, mv = {1, 1, 15})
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
            View viewInflate = layoutInflaterFrom.inflate(b.g.dT, viewGroup, false);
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
        return this.f12852b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemViewType(int position) {
        return this.f12852b.get(position) != null ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(d dVar, int i) {
        j.c(dVar, "holder");
        if (dVar instanceof b) {
            MaaTaskList maaTaskList = this.f12852b.get(i);
            if (maaTaskList != null) {
                a(dVar, maaTaskList, maaTaskList.getTasks().get(0).getShipperInfo());
                View view = dVar.itemView;
                j.a((Object) view, "holder.itemView");
                ((ConstraintLayout) view.findViewById(b.f.dW)).setOnClickListener(new e(maaTaskList, dVar));
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.an$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter$onBindViewHolder$1$1$1", "id/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter$$special$$inlined$let$lambda$1"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaTaskList f12857b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d f12858c;

        e(MaaTaskList maaTaskList, d dVar) {
            this.f12857b = maaTaskList;
            this.f12858c = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaTasklistItemAdapter.this.getF12853c().a(this.f12857b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.an$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Landroid/view/View;", "(Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static class d extends RecyclerView.x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            j.c(view, "binding");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.an$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter$ListItemHolder;", "Lid/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaTasklistItemAdapter f12854a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MaaTasklistItemAdapter maaTasklistItemAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f12854a = maaTasklistItemAdapter;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.an$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter$LoadingViewHolder;", "Lid/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MaaTasklistItemAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaTasklistItemAdapter f12855a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MaaTasklistItemAdapter maaTasklistItemAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f12855a = maaTasklistItemAdapter;
        }
    }

    public final void a(d dVar, MaaTaskList maaTaskList, SenderRecipient senderRecipient) {
        j.c(dVar, "holder");
        j.c(maaTaskList, "taskList");
        j.c(senderRecipient, "shipper");
        String orderSource = maaTaskList.getOrderSource();
        int iHashCode = orderSource.hashCode();
        if (iHashCode != 76077) {
            if (iHashCode != 2074527) {
                if (iHashCode == 1542136603 && orderSource.equals("MAA_MAA")) {
                    View view = dVar.itemView;
                    j.a((Object) view, "holder.itemView");
                    FontTextView fontTextView = (FontTextView) view.findViewById(b.f.sw);
                    j.a((Object) fontTextView, "holder.itemView.tvShipper");
                    fontTextView.setText(CommonLib.f16471b.a().getString(b.l.bk, maaTaskList.getOwnerName()));
                    View view2 = dVar.itemView;
                    j.a((Object) view2, "holder.itemView");
                    FontTextView fontTextView2 = (FontTextView) view2.findViewById(b.f.sz);
                    j.a((Object) fontTextView2, "holder.itemView.tvShipperPhone");
                    fontTextView2.setText(StringUtils.f16651a.e(maaTaskList.getOwnerPhone()));
                    int size = maaTaskList.getTasks().size();
                    View view3 = dVar.itemView;
                    j.a((Object) view3, "holder.itemView");
                    FontTextView fontTextView3 = (FontTextView) view3.findViewById(b.f.pH);
                    j.a((Object) fontTextView3, "holder.itemView.tvItemCount");
                    fontTextView3.setText(CommonLib.f16471b.a().getString(b.l.bq, Integer.valueOf(size)));
                    i<Drawable> iVarA = com.bumptech.glide.b.b(new CommonLib().a()).a(Integer.valueOf(a((String) ab.b(Constants.f16514a.b(), maaTaskList.getOrderSource()))));
                    View view4 = dVar.itemView;
                    j.a((Object) view4, "holder.itemView");
                    iVarA.a((ImageView) view4.findViewById(b.f.jB));
                    return;
                }
            } else if (orderSource.equals("CORE")) {
                View view5 = dVar.itemView;
                j.a((Object) view5, "holder.itemView");
                FontTextView fontTextView4 = (FontTextView) view5.findViewById(b.f.sw);
                j.a((Object) fontTextView4, "holder.itemView.tvShipper");
                fontTextView4.setText(CommonLib.f16471b.a().getString(b.l.bk, senderRecipient.getName()));
                View view6 = dVar.itemView;
                j.a((Object) view6, "holder.itemView");
                FontTextView fontTextView5 = (FontTextView) view6.findViewById(b.f.sz);
                j.a((Object) fontTextView5, "holder.itemView.tvShipperPhone");
                fontTextView5.setText(StringUtils.f16651a.e(senderRecipient.getPhone()));
                View view7 = dVar.itemView;
                j.a((Object) view7, "holder.itemView");
                FontTextView fontTextView6 = (FontTextView) view7.findViewById(b.f.pH);
                j.a((Object) fontTextView6, "holder.itemView.tvItemCount");
                fontTextView6.setText(CommonLib.f16471b.a().getString(b.l.aq, ((MaaTask) kotlin.collections.j.d((List) maaTaskList.getTasks())).getWaybillNo()));
                i<Drawable> iVarA2 = com.bumptech.glide.b.b(new CommonLib().a()).a(Integer.valueOf(a((String) ab.b(Constants.f16514a.b(), maaTaskList.getClient()))));
                View view8 = dVar.itemView;
                j.a((Object) view8, "holder.itemView");
                iVarA2.a((ImageView) view8.findViewById(b.f.jB));
                return;
            }
        } else if (orderSource.equals("MAA")) {
            View view9 = dVar.itemView;
            j.a((Object) view9, "holder.itemView");
            FontTextView fontTextView7 = (FontTextView) view9.findViewById(b.f.sw);
            j.a((Object) fontTextView7, "holder.itemView.tvShipper");
            fontTextView7.setText(CommonLib.f16471b.a().getString(b.l.bk, senderRecipient.getName()));
            View view10 = dVar.itemView;
            j.a((Object) view10, "holder.itemView");
            FontTextView fontTextView8 = (FontTextView) view10.findViewById(b.f.sz);
            j.a((Object) fontTextView8, "holder.itemView.tvShipperPhone");
            fontTextView8.setText(StringUtils.f16651a.e(senderRecipient.getPhone()));
            int size2 = maaTaskList.getTasks().size();
            View view11 = dVar.itemView;
            j.a((Object) view11, "holder.itemView");
            FontTextView fontTextView9 = (FontTextView) view11.findViewById(b.f.pH);
            j.a((Object) fontTextView9, "holder.itemView.tvItemCount");
            fontTextView9.setText(CommonLib.f16471b.a().getString(b.l.bq, Integer.valueOf(size2)));
            i<Drawable> iVarA3 = com.bumptech.glide.b.b(new CommonLib().a()).a(Integer.valueOf(a((String) ab.b(Constants.f16514a.b(), maaTaskList.getClient()))));
            View view12 = dVar.itemView;
            j.a((Object) view12, "holder.itemView");
            iVarA3.a((ImageView) view12.findViewById(b.f.jB));
            return;
        }
        View view13 = dVar.itemView;
        j.a((Object) view13, "holder.itemView");
        FontTextView fontTextView10 = (FontTextView) view13.findViewById(b.f.sw);
        j.a((Object) fontTextView10, "holder.itemView.tvShipper");
        fontTextView10.setText(CommonLib.f16471b.a().getString(b.l.bk, maaTaskList.getOwnerName()));
        View view14 = dVar.itemView;
        j.a((Object) view14, "holder.itemView");
        FontTextView fontTextView11 = (FontTextView) view14.findViewById(b.f.sz);
        j.a((Object) fontTextView11, "holder.itemView.tvShipperPhone");
        fontTextView11.setText(StringUtils.f16651a.e(maaTaskList.getOwnerPhone()));
        int size3 = maaTaskList.getTasks().size();
        View view15 = dVar.itemView;
        j.a((Object) view15, "holder.itemView");
        FontTextView fontTextView12 = (FontTextView) view15.findViewById(b.f.pH);
        j.a((Object) fontTextView12, "holder.itemView.tvItemCount");
        fontTextView12.setText(CommonLib.f16471b.a().getString(b.l.bq, Integer.valueOf(size3)));
        i<Drawable> iVarA4 = com.bumptech.glide.b.b(new CommonLib().a()).a(Integer.valueOf(a((String) ab.b(Constants.f16514a.b(), maaTaskList.getClient()))));
        View view16 = dVar.itemView;
        j.a((Object) view16, "holder.itemView");
        iVarA4.a((ImageView) view16.findViewById(b.f.jB));
    }

    private final int a(String str) {
        Resources resources = CommonLib.f16471b.a().getResources();
        j.a((Object) resources, "CommonLib.mContext.resources");
        return resources.getIdentifier(str, "drawable", CommonLib.f16471b.a().getPackageName());
    }

    public final void a(int i, List<MaaTaskList> list, boolean z) {
        j.c(list, "newOrder");
        if (!z) {
            i = 0;
        }
        int size = list.size();
        while (i < size) {
            this.f12852b.add(list.get(i));
            notifyItemInserted(kotlin.collections.j.a((List) this.f12852b));
            i++;
        }
    }

    public final void a() {
        this.f12852b.add(null);
        notifyItemInserted(kotlin.collections.j.a((List) this.f12852b));
    }

    public final void b() {
        if (this.f12852b.size() > 0) {
            ArrayList<MaaTaskList> arrayList = this.f12852b;
            if (arrayList.get(kotlin.collections.j.a((List) arrayList)) == null) {
                this.f12852b.remove((Object) null);
                notifyItemRemoved(kotlin.collections.j.a((List) this.f12852b));
            }
        }
    }

    public final void a(List<MaaTaskList> list) {
        j.c(list, "newOrder");
        this.f12852b.clear();
        this.f12852b.addAll(list);
        notifyDataSetChanged();
    }
}
