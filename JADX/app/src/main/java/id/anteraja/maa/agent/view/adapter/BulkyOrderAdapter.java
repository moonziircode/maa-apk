package id.anteraja.maa.agent.view.adapter;

import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.fr;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.response.TaskBulkyDetail;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001f B%\u0012\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u0014\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0013H\u0016J\u001c\u0010\u0018\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J\u0014\u0010\u001c\u001a\u00020\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR*\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R!\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006!"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/BulkyOrderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/BulkyOrderAdapter$MaaListItemHolder;", "taskList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/TaskBulkyDetail;", "Lkotlin/collections/ArrayList;", "listener", "Lid/anteraja/maa/agent/view/adapter/BulkyOrderAdapter$ItemListListener;", "(Ljava/util/ArrayList;Lid/anteraja/maa/agent/view/adapter/BulkyOrderAdapter$ItemListListener;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/BulkyOrderAdapter$ItemListListener;", "mTaskList", "getMTaskList", "()Ljava/util/ArrayList;", "setMTaskList", "(Ljava/util/ArrayList;)V", "getTaskList", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateListOrder", "newTask", BuildConfig.FLAVOR, "ItemListListener", "MaaListItemHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class BulkyOrderAdapter extends RecyclerView.a<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<TaskBulkyDetail> f13011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<TaskBulkyDetail> f13012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f13013c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\t"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/BulkyOrderAdapter$ItemListListener;", BuildConfig.FLAVOR, "onDeleteListener", BuildConfig.FLAVOR, "task", "Lid/anteraja/maa/agent/model/response/TaskBulkyDetail;", "position", BuildConfig.FLAVOR, "onDetailClickedListener", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
        void a(TaskBulkyDetail taskBulkyDetail, int i);

        void b(TaskBulkyDetail taskBulkyDetail, int i);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getF13013c() {
        return this.f13013c;
    }

    public BulkyOrderAdapter(ArrayList<TaskBulkyDetail> arrayList, a aVar) {
        j.c(arrayList, "taskList");
        j.c(aVar, "listener");
        this.f13012b = arrayList;
        this.f13013c = aVar;
        this.f13011a = new ArrayList<>();
    }

    public final void a(List<TaskBulkyDetail> list) {
        j.c(list, "newTask");
        this.f13011a.clear();
        this.f13011a.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        fr frVarA = fr.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) frVarA, "BulkyListItemBinding.inf…tInflater, parent, false)");
        this.f13011a.addAll(this.f13012b);
        return new b(this, frVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount */
    public int getE() {
        return this.f13011a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        String str;
        j.c(bVar, "holder");
        TaskBulkyDetail taskBulkyDetail = this.f13011a.get(i);
        j.a((Object) taskBulkyDetail, "mTaskList[position]");
        TaskBulkyDetail taskBulkyDetail2 = taskBulkyDetail;
        String str2 = "Pengirim: " + taskBulkyDetail2.getShipperInfo().getName();
        String str3 = "Alamat Penerima: " + taskBulkyDetail2.getRecipientInfo().getAddress();
        String str4 = "Item Type: " + ((MaaDropoffItem) kotlin.collections.j.d((List) taskBulkyDetail2.getItems())).getItemName();
        Double length = ((MaaDropoffItem) kotlin.collections.j.d((List) taskBulkyDetail2.getItems())).getLength();
        if (length != null) {
            length.doubleValue();
            str = "Berat: " + taskBulkyDetail2.getTotWeight() + " kg / " + ((MaaDropoffItem) kotlin.collections.j.d((List) taskBulkyDetail2.getItems())).getLength() + 'x' + ((MaaDropoffItem) kotlin.collections.j.d((List) taskBulkyDetail2.getItems())).getWidth() + 'x' + ((MaaDropoffItem) kotlin.collections.j.d((List) taskBulkyDetail2.getItems())).getHeight() + " cm";
        } else {
            str = "Berat: " + taskBulkyDetail2.getTotWeight() + " kg / -";
        }
        String str5 = "Booking ID: " + taskBulkyDetail2.getSourceOrderNo();
        String claimMsg = taskBulkyDetail2.getClaimMsg();
        if (claimMsg == null || n.a((CharSequence) claimMsg)) {
            ConstraintLayout constraintLayout = bVar.getF13015b().h;
            j.a((Object) constraintLayout, "holder.binding.clNote");
            constraintLayout.setVisibility(8);
        } else {
            ConstraintLayout constraintLayout2 = bVar.getF13015b().h;
            j.a((Object) constraintLayout2, "holder.binding.clNote");
            constraintLayout2.setVisibility(0);
            FontTextView fontTextView = bVar.getF13015b().k;
            j.a((Object) fontTextView, "holder.binding.tvInfo");
            fontTextView.setText(taskBulkyDetail2.getClaimMsg());
        }
        FontTextView fontTextView2 = bVar.getF13015b().j;
        j.a((Object) fontTextView2, "holder.binding.tvBookingId");
        SpannableString spannableString = new SpannableString(str5);
        spannableString.setSpan(new StyleSpan(1), 0, 10, 33);
        fontTextView2.setText(spannableString);
        bVar.getF13015b().f11437d.setOnClickListener(new c(taskBulkyDetail2, bVar, i));
        bVar.getF13015b().f11436c.setOnClickListener(new d(taskBulkyDetail2, bVar, i));
        FontTextView fontTextView3 = bVar.getF13015b().n;
        j.a((Object) fontTextView3, "holder.binding.tvSenderName");
        SpannableString spannableString2 = new SpannableString(str2);
        spannableString2.setSpan(new StyleSpan(1), 0, 8, 33);
        fontTextView3.setText(spannableString2);
        FontTextView fontTextView4 = bVar.getF13015b().m;
        j.a((Object) fontTextView4, "holder.binding.tvRecAddress");
        SpannableString spannableString3 = new SpannableString(str3);
        spannableString3.setSpan(new StyleSpan(1), 0, 15, 33);
        fontTextView4.setText(spannableString3);
        FontTextView fontTextView5 = bVar.getF13015b().l;
        j.a((Object) fontTextView5, "holder.binding.tvItemType");
        SpannableString spannableString4 = new SpannableString(str4);
        spannableString4.setSpan(new StyleSpan(1), 0, 9, 33);
        fontTextView5.setText(spannableString4);
        FontTextView fontTextView6 = bVar.getF13015b().p;
        j.a((Object) fontTextView6, "holder.binding.tvWeight");
        SpannableString spannableString5 = new SpannableString(str);
        spannableString5.setSpan(new StyleSpan(1), 0, 5, 33);
        fontTextView6.setText(spannableString5);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.c$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/BulkyOrderAdapter$onBindViewHolder$1$4"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TaskBulkyDetail f13017b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f13018c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f13019d;

        c(TaskBulkyDetail taskBulkyDetail, b bVar, int i) {
            this.f13017b = taskBulkyDetail;
            this.f13018c = bVar;
            this.f13019d = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BulkyOrderAdapter.this.getF13013c().a(this.f13017b, this.f13019d);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.c$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/BulkyOrderAdapter$onBindViewHolder$1$5"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TaskBulkyDetail f13021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f13022c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f13023d;

        d(TaskBulkyDetail taskBulkyDetail, b bVar, int i) {
            this.f13021b = taskBulkyDetail;
            this.f13022c = bVar;
            this.f13023d = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BulkyOrderAdapter.this.getF13013c().b(this.f13021b, this.f13023d);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.c$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/BulkyOrderAdapter$MaaListItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/BulkyListItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/BulkyOrderAdapter;Lid/anteraja/maa/agent/databinding/BulkyListItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/BulkyListItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class b extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BulkyOrderAdapter f13014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final fr f13015b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(BulkyOrderAdapter bulkyOrderAdapter, fr frVar) {
            super(frVar.d());
            j.c(frVar, "binding");
            this.f13014a = bulkyOrderAdapter;
            this.f13015b = frVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final fr getF13015b() {
            return this.f13015b;
        }
    }
}
