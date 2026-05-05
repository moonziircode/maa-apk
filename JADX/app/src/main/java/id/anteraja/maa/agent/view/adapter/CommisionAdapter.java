package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.response.DailyCmsn;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.e, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u001e\u001f !B\u0005¢\u0006\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u000bJ\b\u0010\u0013\u001a\u00020\rH\u0016J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH\u0016J\u0018\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\rH\u0016J\u0018\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\rH\u0016J\u0014\u0010\u001c\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fJ\u0006\u0010\u001d\u001a\u00020\u000bR%\u0010\u0004\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\""}, d2 = {"Lid/anteraja/maa/agent/view/adapter/CommisionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/CommisionAdapter$ViewHolder;", "()V", "listCommision", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/DailyCmsn;", "Lkotlin/collections/ArrayList;", "getListCommision", "()Ljava/util/ArrayList;", "add", BuildConfig.FLAVOR, "lastSize", BuildConfig.FLAVOR, "newList", BuildConfig.FLAVOR, "isUpdate", BuildConfig.FLAVOR, "addLoading", "getItemCount", "getItemViewType", "position", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "removeLoading", "Companion", "ListItemViewHolder", "LoadingViewHolder", "ViewHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CommisionAdapter extends RecyclerView.a<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13028a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<DailyCmsn> f13029b = new ArrayList<>();

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.e$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/CommisionAdapter$Companion;", BuildConfig.FLAVOR, "()V", "VIEW_LIST", BuildConfig.FLAVOR, "VIEW_LOADING", "agent_release"}, k = 1, mv = {1, 1, 15})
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
            View viewInflate = layoutInflaterFrom.inflate(b.g.aX, viewGroup, false);
            j.a((Object) viewInflate, "layoutInflater.inflate(\n…lse\n                    )");
            return new b(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(b.g.di, viewGroup, false);
        j.a((Object) viewInflate2, "layoutInflater.inflate(R…a_loading, parent, false)");
        return new c(this, viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemViewType(int position) {
        return this.f13029b.get(position) != null ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f13029b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(d dVar, int i) {
        String trStartDt;
        j.c(dVar, "holder");
        DailyCmsn dailyCmsn = this.f13029b.get(i);
        View view = dVar.itemView;
        j.a((Object) view, "holder.itemView");
        TextView textView = (TextView) view.findViewById(b.f.oG);
        j.a((Object) textView, "holder.itemView.tvDate");
        StringUtils stringUtils = StringUtils.f16651a;
        String str = BuildConfig.FLAVOR;
        if (dailyCmsn == null || (trStartDt = dailyCmsn.getTrStartDt()) == null) {
            trStartDt = BuildConfig.FLAVOR;
        }
        textView.setText(stringUtils.a(trStartDt, "yyyy-MM-dd", "dd MMM yyyy"));
        if (dailyCmsn != null) {
            double ttWaybillNo = dailyCmsn.getTtWaybillNo();
            View view2 = dVar.itemView;
            j.a((Object) view2, "holder.itemView");
            TextView textView2 = (TextView) view2.findViewById(b.f.og);
            j.a((Object) textView2, "holder.itemView.tvAwbCount");
            textView2.setText(CommonLib.f16471b.a().getString(b.l.w, String.valueOf((int) ttWaybillNo)));
        }
        View view3 = dVar.itemView;
        j.a((Object) view3, "holder.itemView");
        TextView textView3 = (TextView) view3.findViewById(b.f.pk);
        j.a((Object) textView3, "holder.itemView.tvEarning");
        Context contextA = CommonLib.f16471b.a();
        int i2 = b.l.bd;
        Object[] objArr = new Object[1];
        StringUtils stringUtils2 = StringUtils.f16651a;
        String strValueOf = String.valueOf(dailyCmsn != null ? Double.valueOf(dailyCmsn.getTtCmsnFee()) : null);
        if (strValueOf != null) {
            str = strValueOf;
        }
        objArr[0] = stringUtils2.d(str);
        textView3.setText(contextA.getString(i2, objArr));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.e$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/CommisionAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Landroid/view/View;", "(Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static class d extends RecyclerView.x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            j.c(view, "binding");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.e$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/CommisionAdapter$ListItemViewHolder;", "Lid/anteraja/maa/agent/view/adapter/CommisionAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/CommisionAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CommisionAdapter f13030a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CommisionAdapter commisionAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f13030a = commisionAdapter;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.e$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/CommisionAdapter$LoadingViewHolder;", "Lid/anteraja/maa/agent/view/adapter/CommisionAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/CommisionAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CommisionAdapter f13031a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(CommisionAdapter commisionAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f13031a = commisionAdapter;
        }
    }

    public final void a(List<DailyCmsn> list) {
        j.c(list, "newList");
        this.f13029b.clear();
        this.f13029b.addAll(list);
        notifyDataSetChanged();
    }
}
