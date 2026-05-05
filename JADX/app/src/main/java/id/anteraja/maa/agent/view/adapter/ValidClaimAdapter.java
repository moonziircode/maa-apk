package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.pj;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.bc, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001b\u001cB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u001c\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000fH\u0016J\u001c\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000fH\u0016J\u0016\u0010\u0018\u001a\u00020\u00112\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001aR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R%\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\n0\tj\n\u0012\u0006\u0012\u0004\u0018\u00010\n`\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/ValidClaimAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/ValidClaimAdapter$ItemHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/ValidClaimAdapter$ItemListener;", "(Lid/anteraja/maa/agent/view/adapter/ValidClaimAdapter$ItemListener;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/ValidClaimAdapter$ItemListener;", "mTaskList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "getMTaskList", "()Ljava/util/ArrayList;", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateListOrder", "newTask", BuildConfig.FLAVOR, "ItemHolder", "ItemListener", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ValidClaimAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<MaaTask> f13003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f13004b;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.bc$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\t"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/ValidClaimAdapter$ItemListener;", BuildConfig.FLAVOR, "onEditItem", BuildConfig.FLAVOR, "itemList", "Lid/anteraja/maa/agent/model/MaaTask;", "position", BuildConfig.FLAVOR, "onOptionsClick", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(MaaTask maaTask, int i);

        void b(MaaTask maaTask, int i);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getF13004b() {
        return this.f13004b;
    }

    public ValidClaimAdapter(b bVar) {
        j.c(bVar, "listener");
        this.f13004b = bVar;
        this.f13003a = new ArrayList<>();
    }

    public final ArrayList<MaaTask> a() {
        return this.f13003a;
    }

    public final void a(List<MaaTask> list) {
        this.f13003a.clear();
        if (list != null) {
            this.f13003a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.bc$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/ValidClaimAdapter$ItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/ValidClaimItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/ValidClaimAdapter;Lid/anteraja/maa/agent/databinding/ValidClaimItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/ValidClaimItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ValidClaimAdapter f13005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final pj f13006b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ValidClaimAdapter validClaimAdapter, pj pjVar) {
            super(pjVar.d());
            j.c(pjVar, "binding");
            this.f13005a = validClaimAdapter;
            this.f13006b = pjVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final pj getF13006b() {
            return this.f13006b;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        ViewDataBinding viewDataBindingA = e.a(LayoutInflater.from(viewGroup.getContext()), b.g.el, viewGroup, false);
        j.a((Object) viewDataBindingA, "DataBindingUtil.inflate(…      false\n            )");
        return new a(this, (pj) viewDataBindingA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        Object length;
        Object width;
        Object height;
        ArrayList<MaaDropoffItem> items;
        MaaDropoffItem maaDropoffItem;
        ArrayList<MaaDropoffItem> items2;
        MaaDropoffItem maaDropoffItem2;
        ArrayList<MaaDropoffItem> items3;
        MaaDropoffItem maaDropoffItem3;
        j.c(aVar, "holder");
        FontTextView fontTextView = aVar.getF13006b().f12006d;
        j.a((Object) fontTextView, "binding.tvAwb");
        MaaTask maaTask = this.f13003a.get(i);
        fontTextView.setText(maaTask != null ? maaTask.getWaybillNo() : null);
        FontTextView fontTextView2 = aVar.getF13006b().f;
        j.a((Object) fontTextView2, "binding.tvBookingId");
        MaaTask maaTask2 = this.f13003a.get(i);
        fontTextView2.setText(maaTask2 != null ? maaTask2.getSourceOrderNo() : null);
        FontTextView fontTextView3 = aVar.getF13006b().h;
        j.a((Object) fontTextView3, "binding.tvDimens");
        StringBuilder sb = new StringBuilder();
        MaaTask maaTask3 = this.f13003a.get(i);
        if (maaTask3 == null || (items3 = maaTask3.getItems()) == null || (maaDropoffItem3 = (MaaDropoffItem) kotlin.collections.j.d((List) items3)) == null || (length = maaDropoffItem3.getLength()) == null) {
            length = 0;
        }
        sb.append(length);
        sb.append('x');
        MaaTask maaTask4 = this.f13003a.get(i);
        if (maaTask4 == null || (items2 = maaTask4.getItems()) == null || (maaDropoffItem2 = (MaaDropoffItem) kotlin.collections.j.d((List) items2)) == null || (width = maaDropoffItem2.getWidth()) == null) {
            width = 0;
        }
        sb.append(width);
        sb.append('x');
        MaaTask maaTask5 = this.f13003a.get(i);
        if (maaTask5 == null || (items = maaTask5.getItems()) == null || (maaDropoffItem = (MaaDropoffItem) kotlin.collections.j.d((List) items)) == null || (height = maaDropoffItem.getHeight()) == null) {
            height = 0;
        }
        sb.append(height);
        sb.append(" / ");
        MaaTask maaTask6 = this.f13003a.get(i);
        sb.append(maaTask6 != null ? Double.valueOf(maaTask6.getParcelTotalWeight()) : null);
        sb.append(" kg");
        fontTextView3.setText(sb.toString());
        aVar.getF13006b().f12005c.setOnClickListener(new c(i));
        aVar.getF13006b().j.setOnClickListener(new d(i));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.bc$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/ValidClaimAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f13008b;

        c(int i) {
            this.f13008b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ValidClaimAdapter.this.getF13004b().b(ValidClaimAdapter.this.a().get(this.f13008b), this.f13008b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.bc$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/ValidClaimAdapter$onBindViewHolder$1$2"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f13010b;

        d(int i) {
            this.f13010b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ValidClaimAdapter.this.getF13004b().a(ValidClaimAdapter.this.a().get(this.f13010b), this.f13010b);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f13003a.size();
    }
}
