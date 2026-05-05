package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.response.CmsnValueDetails;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ak, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000bH\u0016J\u0016\u0010\u0014\u001a\u00020\r2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0016R%\u0010\u0004\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0018"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSearchCommisionListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaSearchCommisionListAdapter$MyViewHolder;", "()V", "items", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/CmsnValueDetails;", "Lkotlin/collections/ArrayList;", "getItems", "()Ljava/util/ArrayList;", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "newList", BuildConfig.FLAVOR, "MyViewHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSearchCommisionListAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<CmsnValueDetails> f12828a = new ArrayList<>();

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ak$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSearchCommisionListAdapter$MyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "awbLabelTextView", "Landroid/widget/TextView;", "getAwbLabelTextView", "()Landroid/widget/TextView;", "awbTextView", "getAwbTextView", "commissionTextView", "getCommissionTextView", "dateTextView", "getDateTextView", "separateTextView", "getSeparateTextView", "titleTextView", "getTitleTextView", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f12829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextView f12830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final TextView f12831c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final TextView f12832d;
        private final TextView e;
        private final TextView f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            j.c(view, "itemView");
            this.f12829a = (TextView) view.findViewById(b.f.rM);
            this.f12830b = (TextView) view.findViewById(b.f.oG);
            this.f12831c = (TextView) view.findViewById(b.f.of);
            this.f12832d = (TextView) view.findViewById(b.f.oA);
            this.e = (TextView) view.findViewById(b.f.sq);
            this.f = (TextView) view.findViewById(b.f.oh);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TextView getF12829a() {
            return this.f12829a;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextView getF12830b() {
            return this.f12830b;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextView getF12831c() {
            return this.f12831c;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final TextView getF12832d() {
            return this.f12832d;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final TextView getE() {
            return this.e;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final TextView getF() {
            return this.f;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(b.g.dm, viewGroup, false);
        j.a((Object) viewInflate, "view");
        return new a(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        String trTime;
        j.c(aVar, "holder");
        CmsnValueDetails cmsnValueDetails = this.f12828a.get(i);
        TextView f12829a = aVar.getF12829a();
        if (f12829a != null) {
            f12829a.setText(cmsnValueDetails != null ? cmsnValueDetails.getProductMitra() : null);
        }
        TextView f12830b = aVar.getF12830b();
        if (f12830b != null) {
            StringUtils stringUtils = StringUtils.f16651a;
            if (cmsnValueDetails == null || (trTime = cmsnValueDetails.getTrTime()) == null) {
                trTime = BuildConfig.FLAVOR;
            }
            f12830b.setText(stringUtils.a(trTime, "yyyy-MM-dd HH:mm:ss", "dd MMM yyyy"));
        }
        TextView f12831c = aVar.getF12831c();
        if (f12831c != null) {
            f12831c.setText(cmsnValueDetails != null ? cmsnValueDetails.getAwbNo() : null);
        }
        TextView f12832d = aVar.getF12832d();
        if (f12832d != null) {
            Context contextA = CommonLib.f16471b.a();
            int i2 = b.l.bd;
            Object[] objArr = new Object[1];
            objArr[0] = StringUtils.f16651a.d(String.valueOf(cmsnValueDetails != null ? Double.valueOf(cmsnValueDetails.getCmsnFee()) : null));
            f12832d.setText(contextA.getString(i2, objArr));
        }
        TextView e = aVar.getE();
        if (e != null) {
            String trTime2 = cmsnValueDetails != null ? cmsnValueDetails.getTrTime() : null;
            e.setText(trTime2 == null || n.a((CharSequence) trTime2) ? " • " : BuildConfig.FLAVOR);
        }
        TextView f = aVar.getF();
        if (f != null) {
            f.setText("AWB: ");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f12828a.size();
    }

    public final void a(List<CmsnValueDetails> list) {
        j.c(list, "newList");
        this.f12828a.clear();
        this.f12828a.addAll(list);
        notifyDataSetChanged();
    }
}
