package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.my;
import id.anteraja.maa.agent.model.MaaPaket;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.y, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0017B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u001c\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000eH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaHistoryDropoffAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaHistoryDropoffAdapter$MaaListItemHolder;", "context", "Landroid/content/Context;", "listPaket", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaPaket;", "(Landroid/content/Context;Ljava/util/List;)V", "getContext", "()Landroid/content/Context;", "getListPaket", "()Ljava/util/List;", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "MaaListItemHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaHistoryDropoffAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<MaaPaket> f13213b;

    public MaaHistoryDropoffAdapter(Context context, List<MaaPaket> list) {
        j.c(context, "context");
        j.c(list, "listPaket");
        this.f13212a = context;
        this.f13213b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        my myVarA = my.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) myVarA, "MaaHistoryDropoffItemBin…tInflater, parent, false)");
        return new a(this, myVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount */
    public int getE() {
        return this.f13213b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        MaaPaket maaPaket = this.f13213b.get(i);
        ConstraintLayout constraintLayout = aVar.getF13215b().f11927c;
        j.a((Object) constraintLayout, "binding.clDetail");
        constraintLayout.setVisibility(8);
        FontTextView fontTextView = aVar.getF13215b().h;
        j.a((Object) fontTextView, "binding.tvAwb");
        fontTextView.setText(this.f13212a.getString(b.l.aq, maaPaket.getAwb()));
        FontTextView fontTextView2 = aVar.getF13215b().r;
        j.a((Object) fontTextView2, "binding.tvServiceValue");
        fontTextView2.setText(maaPaket.getType());
        FontTextView fontTextView3 = aVar.getF13215b().n;
        j.a((Object) fontTextView3, "binding.tvItemValue");
        fontTextView3.setText(maaPaket.getItem());
        FontTextView fontTextView4 = aVar.getF13215b().j;
        j.a((Object) fontTextView4, "binding.tvCategoryValue");
        fontTextView4.setText("Pakaian");
        FontTextView fontTextView5 = aVar.getF13215b().t;
        j.a((Object) fontTextView5, "binding.tvWeightValue");
        fontTextView5.setText(this.f13212a.getString(b.l.bu, String.valueOf(maaPaket.getWeight())));
        FontTextView fontTextView6 = aVar.getF13215b().l;
        j.a((Object) fontTextView6, "binding.tvDimensionValue");
        fontTextView6.setText(maaPaket.getDimension());
        FontTextView fontTextView7 = aVar.getF13215b().p;
        j.a((Object) fontTextView7, "binding.tvPriceValue");
        fontTextView7.setText(this.f13212a.getString(b.l.bd, StringUtils.f16651a.d(String.valueOf((int) maaPaket.getPrice()))));
        aVar.getF13215b().f11928d.setOnClickListener(new b(aVar));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.y$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f13216a;

        b(a aVar) {
            this.f13216a = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ConstraintLayout constraintLayout = this.f13216a.getF13215b().f11927c;
            j.a((Object) constraintLayout, "binding.clDetail");
            if (constraintLayout.getVisibility() == 8) {
                ConstraintLayout constraintLayout2 = this.f13216a.getF13215b().f11927c;
                j.a((Object) constraintLayout2, "binding.clDetail");
                constraintLayout2.setVisibility(0);
                this.f13216a.getF13215b().f.setImageResource(b.e.q);
                return;
            }
            ConstraintLayout constraintLayout3 = this.f13216a.getF13215b().f11927c;
            j.a((Object) constraintLayout3, "binding.clDetail");
            constraintLayout3.setVisibility(8);
            this.f13216a.getF13215b().f.setImageResource(b.e.g);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.y$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaHistoryDropoffAdapter$MaaListItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/MaaHistoryDropoffItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/MaaHistoryDropoffAdapter;Lid/anteraja/maa/agent/databinding/MaaHistoryDropoffItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/MaaHistoryDropoffItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaHistoryDropoffAdapter f13214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final my f13215b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MaaHistoryDropoffAdapter maaHistoryDropoffAdapter, my myVar) {
            super(myVar.d());
            j.c(myVar, "binding");
            this.f13214a = maaHistoryDropoffAdapter;
            this.f13215b = myVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final my getF13215b() {
            return this.f13215b;
        }
    }
}
