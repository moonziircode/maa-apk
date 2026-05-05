package id.anteraja.maa.agent.view.adapter;

import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.oa;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.n, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001f B%\u0012\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u0014\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0013H\u0016J\u001c\u0010\u0018\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J\u0014\u0010\u001c\u001a\u00020\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR*\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R!\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006!"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaCariOrderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaCariOrderAdapter$MaaListItemHolder;", "taskList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "listener", "Lid/anteraja/maa/agent/view/adapter/MaaCariOrderAdapter$SearchListListener;", "(Ljava/util/ArrayList;Lid/anteraja/maa/agent/view/adapter/MaaCariOrderAdapter$SearchListListener;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/MaaCariOrderAdapter$SearchListListener;", "mTaskList", "getMTaskList", "()Ljava/util/ArrayList;", "setMTaskList", "(Ljava/util/ArrayList;)V", "getTaskList", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateListOrder", "newTask", BuildConfig.FLAVOR, "MaaListItemHolder", "SearchListListener", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaCariOrderAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<MaaTask> f13103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<MaaTask> f13104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f13105c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.n$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaCariOrderAdapter$SearchListListener;", BuildConfig.FLAVOR, "onClaimClickedListener", BuildConfig.FLAVOR, "task", "Lid/anteraja/maa/agent/model/MaaTask;", "onTaskListClickedListener", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a();

        void a(MaaTask maaTask);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getF13105c() {
        return this.f13105c;
    }

    public MaaCariOrderAdapter(ArrayList<MaaTask> arrayList, b bVar) {
        j.c(arrayList, "taskList");
        j.c(bVar, "listener");
        this.f13104b = arrayList;
        this.f13105c = bVar;
        this.f13103a = new ArrayList<>();
    }

    public final void a(List<MaaTask> list) {
        j.c(list, "newTask");
        this.f13103a.clear();
        this.f13103a.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        oa oaVarA = oa.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) oaVarA, "MaaSearchListItemBinding…tInflater, parent, false)");
        this.f13103a.addAll(this.f13104b);
        return new a(this, oaVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f13103a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        MaaTask maaTask = this.f13103a.get(i);
        j.a((Object) maaTask, "mTaskList[position]");
        MaaTask maaTask2 = maaTask;
        String str = "Pengirim: " + maaTask2.getShipperInfo().getName();
        String str2 = "Alamat Penerima: " + maaTask2.getRecipientInfo().getAddress();
        String str3 = "Item Type: " + ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask2.getItems())).getItemName();
        String str4 = "Berat: " + String.valueOf(maaTask2.getParcelTotalWeight()) + " kg";
        String str5 = "Booking ID: " + maaTask2.getSourceOrderNo();
        FontTextView fontTextView = aVar.getF13107b().h;
        j.a((Object) fontTextView, "holder.binding.service");
        fontTextView.setText(maaTask2.getProductCode());
        FontTextView fontTextView2 = aVar.getF13107b().i;
        j.a((Object) fontTextView2, "holder.binding.tvBookingId");
        SpannableString spannableString = new SpannableString(str5);
        spannableString.setSpan(new StyleSpan(1), 0, 10, 33);
        fontTextView2.setText(spannableString);
        String taskCode = maaTask2.getTaskCode();
        if (taskCode == null || taskCode.length() == 0) {
            FontTextView fontTextView3 = aVar.getF13107b().f11959c;
            j.a((Object) fontTextView3, "holder.binding.btnClaim");
            fontTextView3.setVisibility(0);
            FontTextView fontTextView4 = aVar.getF13107b().f11960d;
            j.a((Object) fontTextView4, "holder.binding.btnTaskList");
            fontTextView4.setVisibility(8);
        } else {
            FontTextView fontTextView5 = aVar.getF13107b().f11959c;
            j.a((Object) fontTextView5, "holder.binding.btnClaim");
            fontTextView5.setVisibility(8);
            FontTextView fontTextView6 = aVar.getF13107b().f11960d;
            j.a((Object) fontTextView6, "holder.binding.btnTaskList");
            fontTextView6.setVisibility(0);
        }
        aVar.getF13107b().f11959c.setOnClickListener(new c(maaTask2, aVar));
        aVar.getF13107b().f11960d.setOnClickListener(new d(maaTask2, aVar));
        FontTextView fontTextView7 = aVar.getF13107b().l;
        j.a((Object) fontTextView7, "holder.binding.tvSenderName");
        SpannableString spannableString2 = new SpannableString(str);
        spannableString2.setSpan(new StyleSpan(1), 0, 8, 33);
        fontTextView7.setText(spannableString2);
        FontTextView fontTextView8 = aVar.getF13107b().k;
        j.a((Object) fontTextView8, "holder.binding.tvRecAddress");
        SpannableString spannableString3 = new SpannableString(str2);
        spannableString3.setSpan(new StyleSpan(1), 0, 15, 33);
        fontTextView8.setText(spannableString3);
        FontTextView fontTextView9 = aVar.getF13107b().j;
        j.a((Object) fontTextView9, "holder.binding.tvItemType");
        SpannableString spannableString4 = new SpannableString(str3);
        spannableString4.setSpan(new StyleSpan(1), 0, 9, 33);
        fontTextView9.setText(spannableString4);
        FontTextView fontTextView10 = aVar.getF13107b().n;
        j.a((Object) fontTextView10, "holder.binding.tvWeight");
        SpannableString spannableString5 = new SpannableString(str4);
        spannableString5.setSpan(new StyleSpan(1), 0, 5, 33);
        fontTextView10.setText(spannableString5);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.n$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaCariOrderAdapter$onBindViewHolder$1$2"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaTask f13109b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f13110c;

        c(MaaTask maaTask, a aVar) {
            this.f13109b = maaTask;
            this.f13110c = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaCariOrderAdapter.this.getF13105c().a(this.f13109b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.n$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaCariOrderAdapter$onBindViewHolder$1$3"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaTask f13112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f13113c;

        d(MaaTask maaTask, a aVar) {
            this.f13112b = maaTask;
            this.f13113c = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaCariOrderAdapter.this.getF13105c().a();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.n$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaCariOrderAdapter$MaaListItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/MaaSearchListItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/MaaCariOrderAdapter;Lid/anteraja/maa/agent/databinding/MaaSearchListItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/MaaSearchListItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaCariOrderAdapter f13106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final oa f13107b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MaaCariOrderAdapter maaCariOrderAdapter, oa oaVar) {
            super(oaVar.d());
            j.c(oaVar, "binding");
            this.f13106a = maaCariOrderAdapter;
            this.f13107b = oaVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final oa getF13107b() {
            return this.f13107b;
        }
    }
}
