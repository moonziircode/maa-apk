package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.nw;
import id.anteraja.maa.agent.model.MaaRemarks;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ai, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0019\u001aB%\u0012\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u000e\u001a\u00020\rH\u0016J\u001c\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\rH\u0016J\u001c\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0016J\u001e\u0010\u0017\u001a\u00020\u00102\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaRemarksListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaRemarksListAdapter$ItemHolder;", "listRemarks", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaRemarks;", "Lkotlin/collections/ArrayList;", "listener", "Lid/anteraja/maa/agent/view/adapter/MaaRemarksListAdapter$RemarksListener;", "(Ljava/util/ArrayList;Lid/anteraja/maa/agent/view/adapter/MaaRemarksListAdapter$RemarksListener;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/MaaRemarksListAdapter$RemarksListener;", "selectedRemarks", BuildConfig.FLAVOR, "getItemCount", "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateRemarks", "list", "ItemHolder", "RemarksListener", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaRemarksListAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f12806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<MaaRemarks> f12807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f12808c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ai$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaRemarksListAdapter$RemarksListener;", BuildConfig.FLAVOR, "onRemarkSelected", BuildConfig.FLAVOR, "remark", "Lid/anteraja/maa/agent/model/MaaRemarks;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(MaaRemarks maaRemarks);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getF12808c() {
        return this.f12808c;
    }

    public MaaRemarksListAdapter(ArrayList<MaaRemarks> arrayList, b bVar) {
        j.c(arrayList, "listRemarks");
        j.c(bVar, "listener");
        this.f12807b = arrayList;
        this.f12808c = bVar;
        this.f12806a = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        nw nwVarA = nw.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) nwVarA, "MaaRemarksItemBinding.in…tInflater, parent, false)");
        return new a(this, nwVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f12807b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        MaaRemarks maaRemarks = this.f12807b.get(i);
        j.a((Object) maaRemarks, "listRemarks[position]");
        MaaRemarks maaRemarks2 = maaRemarks;
        aVar.getF12810b().f11953c.setOnClickListener(new c(aVar, maaRemarks2, i));
        if (i == this.f12806a) {
            aVar.getF12810b().f11953c.setBackgroundColor(androidx.core.content.a.c(CommonLib.f16471b.a(), b.c.g));
        } else {
            aVar.getF12810b().f11953c.setBackgroundColor(-1);
        }
        FontTextView fontTextView = aVar.getF12810b().f;
        j.a((Object) fontTextView, "holder.binding.tvRemarksNo");
        fontTextView.setText(String.valueOf(maaRemarks2.getRemarkCode()));
        FontTextView fontTextView2 = aVar.getF12810b().e;
        j.a((Object) fontTextView2, "holder.binding.tvRemarksDesc");
        fontTextView2.setText(maaRemarks2.getRemarkMessage());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ai$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaRemarksListAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f12812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MaaRemarks f12813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f12814d;

        c(a aVar, MaaRemarks maaRemarks, int i) {
            this.f12812b = aVar;
            this.f12813c = maaRemarks;
            this.f12814d = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRemarksListAdapter.this.getF12808c().a(this.f12813c);
            int i = MaaRemarksListAdapter.this.f12806a;
            int i2 = this.f12814d;
            if (i != i2) {
                MaaRemarksListAdapter.this.f12806a = i2;
                MaaRemarksListAdapter.this.notifyDataSetChanged();
            }
        }
    }

    public final void a(ArrayList<MaaRemarks> arrayList) {
        j.c(arrayList, "list");
        this.f12807b.clear();
        this.f12806a = -1;
        this.f12807b.addAll(arrayList);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ai$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaRemarksListAdapter$ItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/MaaRemarksItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/MaaRemarksListAdapter;Lid/anteraja/maa/agent/databinding/MaaRemarksItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/MaaRemarksItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaRemarksListAdapter f12809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final nw f12810b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MaaRemarksListAdapter maaRemarksListAdapter, nw nwVar) {
            super(nwVar.d());
            j.c(nwVar, "binding");
            this.f12809a = maaRemarksListAdapter;
            this.f12810b = nwVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final nw getF12810b() {
            return this.f12810b;
        }
    }
}
