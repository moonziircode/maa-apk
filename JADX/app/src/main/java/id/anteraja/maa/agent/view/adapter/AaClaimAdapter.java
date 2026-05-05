package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001f B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u0014\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0013H\u0016J\u001c\u0010\u0018\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J\u0016\u0010\u001c\u001a\u00020\u00152\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001eR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR!\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006!"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/AaClaimAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/AaClaimAdapter$ItemHolder;", "context", "Landroid/content/Context;", "listener", "Lid/anteraja/maa/agent/view/adapter/AaClaimAdapter$ItemListener;", "(Landroid/content/Context;Lid/anteraja/maa/agent/view/adapter/AaClaimAdapter$ItemListener;)V", "getContext", "()Landroid/content/Context;", "getListener", "()Lid/anteraja/maa/agent/view/adapter/AaClaimAdapter$ItemListener;", "mTaskList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "getMTaskList", "()Ljava/util/ArrayList;", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateListOrder", "newTask", BuildConfig.FLAVOR, "ItemHolder", "ItemListener", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class AaClaimAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<MaaTask> f12728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f12729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f12730c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.a$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\n"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/AaClaimAdapter$ItemListener;", BuildConfig.FLAVOR, "onEditClick", BuildConfig.FLAVOR, "itemList", "Lid/anteraja/maa/agent/model/MaaTask;", "position", BuildConfig.FLAVOR, "onOptionsClick", "onPayClick", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(MaaTask maaTask, int i);

        void b(MaaTask maaTask, int i);

        void c(MaaTask maaTask, int i);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getF12730c() {
        return this.f12730c;
    }

    public AaClaimAdapter(Context context, b bVar) {
        j.c(context, "context");
        j.c(bVar, "listener");
        this.f12729b = context;
        this.f12730c = bVar;
        this.f12728a = new ArrayList<>();
    }

    public final ArrayList<MaaTask> a() {
        return this.f12728a;
    }

    public final void a(List<MaaTask> list) {
        this.f12728a.clear();
        if (list != null) {
            this.f12728a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/AaClaimAdapter$ItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/AaClaimItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/AaClaimAdapter;Lid/anteraja/maa/agent/databinding/AaClaimItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/AaClaimItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AaClaimAdapter f12731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final id.anteraja.maa.agent.b.a f12732b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AaClaimAdapter aaClaimAdapter, id.anteraja.maa.agent.b.a aVar) {
            super(aVar.d());
            j.c(aVar, "binding");
            this.f12731a = aaClaimAdapter;
            this.f12732b = aVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final id.anteraja.maa.agent.b.a getF12732b() {
            return this.f12732b;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(LayoutInflater.from(viewGroup.getContext()), b.g.f11206a, viewGroup, false);
        j.a((Object) viewDataBindingA, "DataBindingUtil.inflate(…      false\n            )");
        return new a(this, (id.anteraja.maa.agent.b.a) viewDataBindingA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        Object length;
        Object width;
        Object height;
        Double insurancePrice;
        ArrayList<MaaDropoffItem> items;
        MaaDropoffItem maaDropoffItem;
        ArrayList<MaaDropoffItem> items2;
        MaaDropoffItem maaDropoffItem2;
        ArrayList<MaaDropoffItem> items3;
        MaaDropoffItem maaDropoffItem3;
        j.c(aVar, "holder");
        FontTextView fontTextView = aVar.getF12732b().e;
        j.a((Object) fontTextView, "binding.tvBookingId");
        MaaTask maaTask = this.f12728a.get(i);
        fontTextView.setText(maaTask != null ? maaTask.getSourceOrderNo() : null);
        FontTextView fontTextView2 = aVar.getF12732b().g;
        j.a((Object) fontTextView2, "binding.tvDimens");
        StringBuilder sb = new StringBuilder();
        MaaTask maaTask2 = this.f12728a.get(i);
        if (maaTask2 == null || (items3 = maaTask2.getItems()) == null || (maaDropoffItem3 = (MaaDropoffItem) kotlin.collections.j.d((List) items3)) == null || (length = maaDropoffItem3.getLength()) == null) {
            length = 0;
        }
        sb.append(length);
        sb.append('x');
        MaaTask maaTask3 = this.f12728a.get(i);
        if (maaTask3 == null || (items2 = maaTask3.getItems()) == null || (maaDropoffItem2 = (MaaDropoffItem) kotlin.collections.j.d((List) items2)) == null || (width = maaDropoffItem2.getWidth()) == null) {
            width = 0;
        }
        sb.append(width);
        sb.append('x');
        MaaTask maaTask4 = this.f12728a.get(i);
        if (maaTask4 == null || (items = maaTask4.getItems()) == null || (maaDropoffItem = (MaaDropoffItem) kotlin.collections.j.d((List) items)) == null || (height = maaDropoffItem.getHeight()) == null) {
            height = 0;
        }
        sb.append(height);
        sb.append(" / ");
        MaaTask maaTask5 = this.f12728a.get(i);
        sb.append((maaTask5 != null ? Double.valueOf(maaTask5.getParcelTotalWeight()) : null).doubleValue());
        sb.append(" kg");
        fontTextView2.setText(sb.toString());
        MaaTask maaTask6 = this.f12728a.get(i);
        double dDoubleValue = (maaTask6 != null ? Double.valueOf(maaTask6.getDeliveryPrice()) : null).doubleValue();
        MaaTask maaTask7 = this.f12728a.get(i);
        double dDoubleValue2 = dDoubleValue + ((maaTask7 == null || (insurancePrice = maaTask7.getInsurancePrice()) == null) ? 0.0d : insurancePrice.doubleValue());
        FontTextView fontTextView3 = aVar.getF12732b().k;
        j.a((Object) fontTextView3, "binding.tvTotal");
        fontTextView3.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(dDoubleValue2))));
        if (j.a((Object) this.f12728a.get(i).getPaymentStatus(), (Object) "PAID")) {
            FontTextView fontTextView4 = aVar.getF12732b().j;
            j.a((Object) fontTextView4, "binding.tvState");
            fontTextView4.setBackground(androidx.core.content.a.a(this.f12729b, b.e.N));
            aVar.getF12732b().j.setTextColor(androidx.core.content.a.c(this.f12729b, b.c.e));
            FontTextView fontTextView5 = aVar.getF12732b().j;
            j.a((Object) fontTextView5, "binding.tvState");
            fontTextView5.setText("Sudah Bayar");
            AppCompatImageView appCompatImageView = aVar.getF12732b().f11223c;
            j.a((Object) appCompatImageView, "binding.ivOption");
            appCompatImageView.setVisibility(8);
            FontTextView fontTextView6 = aVar.getF12732b().i;
            j.a((Object) fontTextView6, "binding.tvPaid");
            fontTextView6.setVisibility(8);
        } else {
            FontTextView fontTextView7 = aVar.getF12732b().j;
            j.a((Object) fontTextView7, "binding.tvState");
            fontTextView7.setBackground(androidx.core.content.a.a(this.f12729b, b.e.T));
            aVar.getF12732b().j.setTextColor(androidx.core.content.a.c(this.f12729b, b.c.f11193d));
            FontTextView fontTextView8 = aVar.getF12732b().j;
            j.a((Object) fontTextView8, "binding.tvState");
            fontTextView8.setText("Belum Bayar");
            AppCompatImageView appCompatImageView2 = aVar.getF12732b().f11223c;
            j.a((Object) appCompatImageView2, "binding.ivOption");
            appCompatImageView2.setVisibility(0);
            FontTextView fontTextView9 = aVar.getF12732b().i;
            j.a((Object) fontTextView9, "binding.tvPaid");
            fontTextView9.setVisibility(0);
        }
        aVar.getF12732b().f11223c.setOnClickListener(new c(i));
        aVar.getF12732b().h.setOnClickListener(new d(i));
        aVar.getF12732b().i.setOnClickListener(new e(i));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.a$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/AaClaimAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f12734b;

        c(int i) {
            this.f12734b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AaClaimAdapter.this.getF12730c().a(AaClaimAdapter.this.a().get(this.f12734b), this.f12734b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.a$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/AaClaimAdapter$onBindViewHolder$1$2"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f12736b;

        d(int i) {
            this.f12736b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AaClaimAdapter.this.getF12730c().b(AaClaimAdapter.this.a().get(this.f12736b), this.f12736b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.a$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/AaClaimAdapter$onBindViewHolder$1$3"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f12738b;

        e(int i) {
            this.f12738b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AaClaimAdapter.this.getF12730c().c(AaClaimAdapter.this.a().get(this.f12738b), this.f12738b);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount */
    public int getE() {
        return this.f12728a.size();
    }
}
