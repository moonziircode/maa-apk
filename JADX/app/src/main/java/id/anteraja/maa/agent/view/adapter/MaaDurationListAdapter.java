package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.mw;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.w, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001c\u001dB/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u001c\u0010\u0013\u001a\u00020\u00142\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0011H\u0016J\u001c\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0011H\u0016J\u001e\u0010\u001b\u001a\u00020\u00142\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR!\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDurationListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaDurationListAdapter$DurationViewHolder;", "context", "Landroid/content/Context;", "durationList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTariff;", "Lkotlin/collections/ArrayList;", "listener", "Lid/anteraja/maa/agent/view/adapter/MaaDurationListAdapter$DurationListener;", "(Landroid/content/Context;Ljava/util/ArrayList;Lid/anteraja/maa/agent/view/adapter/MaaDurationListAdapter$DurationListener;)V", "getContext", "()Landroid/content/Context;", "getDurationList", "()Ljava/util/ArrayList;", "selectedPosition", BuildConfig.FLAVOR, "getItemCount", "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateListDuration", "DurationListener", "DurationViewHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDurationListAdapter extends RecyclerView.a<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f13186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<MaaTariff> f13187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f13188d;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.w$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDurationListAdapter$DurationListener;", BuildConfig.FLAVOR, "onSelectDisableDuration", BuildConfig.FLAVOR, "onSelectDuration", "tariff", "Lid/anteraja/maa/agent/model/MaaTariff;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
        void a();

        void a(MaaTariff maaTariff);
    }

    public MaaDurationListAdapter(Context context, ArrayList<MaaTariff> arrayList, a aVar) {
        j.c(context, "context");
        j.c(arrayList, "durationList");
        this.f13186b = context;
        this.f13187c = arrayList;
        this.f13188d = aVar;
        this.f13185a = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(LayoutInflater.from(viewGroup.getContext()), b.g.dx, viewGroup, false);
        j.a((Object) viewDataBindingA, "DataBindingUtil.inflate(…      false\n            )");
        return new b(this, (mw) viewDataBindingA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount */
    public int getE() {
        return this.f13187c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        j.c(bVar, "holder");
        MaaTariff maaTariff = this.f13187c.get(i);
        j.a((Object) maaTariff, "durationList[position]");
        MaaTariff maaTariff2 = maaTariff;
        FontTextView fontTextView = bVar.getF13190b().i;
        j.a((Object) fontTextView, "holder.binding.tvType");
        fontTextView.setText(maaTariff2.getProductName());
        FontTextView fontTextView2 = bVar.getF13190b().f;
        j.a((Object) fontTextView2, "holder.binding.tvDuration");
        fontTextView2.setText(maaTariff2.getDuration());
        FontTextView fontTextView3 = bVar.getF13190b().g;
        j.a((Object) fontTextView3, "holder.binding.tvNotes");
        fontTextView3.setText(maaTariff2.getNotes());
        FontTextView fontTextView4 = bVar.getF13190b().h;
        j.a((Object) fontTextView4, "holder.binding.tvPrice");
        boolean z = true;
        fontTextView4.setText(this.f13186b.getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(maaTariff2.getDeliveryPrice()))));
        if (this.f13185a == bVar.getAdapterPosition()) {
            bVar.getF13190b().i.setTextColor(androidx.core.content.a.c(this.f13186b, b.c.p));
            bVar.getF13190b().h.setTextColor(androidx.core.content.a.c(this.f13186b, b.c.p));
            bVar.getF13190b().e.setImageResource(b.e.y);
        } else {
            bVar.getF13190b().i.setTextColor(androidx.core.content.a.c(this.f13186b, b.c.f11191b));
            bVar.getF13190b().h.setTextColor(androidx.core.content.a.c(this.f13186b, b.c.f11191b));
            bVar.getF13190b().e.setImageResource(b.e.x);
        }
        if (j.a((Object) maaTariff2.getStatus(), (Object) "INACTIVE")) {
            bVar.getF13190b().h.setTextColor(androidx.core.content.a.c(this.f13186b, b.c.g));
            bVar.getF13190b().i.setTextColor(androidx.core.content.a.c(this.f13186b, b.c.g));
            bVar.getF13190b().f11925c.setOnClickListener(new c(i, bVar));
            return;
        }
        String pickupEnd = maaTariff2.getPickupEnd();
        if (pickupEnd != null && pickupEnd.length() != 0) {
            z = false;
        }
        if (!z) {
            StringUtils stringUtils = StringUtils.f16651a;
            String pickupEnd2 = maaTariff2.getPickupEnd();
            if (pickupEnd2 == null) {
                j.a();
            }
            if (stringUtils.b(pickupEnd2, "HH:mm:ss")) {
                bVar.getF13190b().h.setTextColor(androidx.core.content.a.c(this.f13186b, b.c.g));
                bVar.getF13190b().i.setTextColor(androidx.core.content.a.c(this.f13186b, b.c.g));
                bVar.getF13190b().f11925c.setOnClickListener(new d(i, bVar));
                return;
            }
        }
        bVar.getF13190b().h.setTextColor(androidx.core.content.a.c(this.f13186b, b.c.f11191b));
        bVar.getF13190b().f11925c.setOnClickListener(new e(bVar, maaTariff2, this, i, bVar));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.w$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaDurationListAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f13192b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f13193c;

        c(int i, b bVar) {
            this.f13192b = i;
            this.f13193c = bVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a aVar = MaaDurationListAdapter.this.f13188d;
            if (aVar != null) {
                aVar.a();
            }
            MaaDurationListAdapter maaDurationListAdapter = MaaDurationListAdapter.this;
            maaDurationListAdapter.notifyItemChanged(maaDurationListAdapter.f13185a);
            MaaDurationListAdapter maaDurationListAdapter2 = MaaDurationListAdapter.this;
            maaDurationListAdapter2.notifyItemChanged(maaDurationListAdapter2.f13185a);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.w$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaDurationListAdapter$onBindViewHolder$1$2"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f13195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f13196c;

        d(int i, b bVar) {
            this.f13195b = i;
            this.f13196c = bVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a aVar = MaaDurationListAdapter.this.f13188d;
            if (aVar != null) {
                aVar.a();
            }
            MaaDurationListAdapter maaDurationListAdapter = MaaDurationListAdapter.this;
            maaDurationListAdapter.notifyItemChanged(maaDurationListAdapter.f13185a);
            MaaDurationListAdapter maaDurationListAdapter2 = MaaDurationListAdapter.this;
            maaDurationListAdapter2.notifyItemChanged(maaDurationListAdapter2.f13185a);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.w$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaDurationListAdapter$onBindViewHolder$1$3"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f13197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaTariff f13198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MaaDurationListAdapter f13199c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f13200d;
        final /* synthetic */ b e;

        e(b bVar, MaaTariff maaTariff, MaaDurationListAdapter maaDurationListAdapter, int i, b bVar2) {
            this.f13197a = bVar;
            this.f13198b = maaTariff;
            this.f13199c = maaDurationListAdapter;
            this.f13200d = i;
            this.e = bVar2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a aVar = this.f13199c.f13188d;
            if (aVar != null) {
                aVar.a(this.f13198b);
            }
            MaaDurationListAdapter maaDurationListAdapter = this.f13199c;
            maaDurationListAdapter.notifyItemChanged(maaDurationListAdapter.f13185a);
            this.f13199c.f13185a = this.f13197a.getAdapterPosition();
            MaaDurationListAdapter maaDurationListAdapter2 = this.f13199c;
            maaDurationListAdapter2.notifyItemChanged(maaDurationListAdapter2.f13185a);
        }
    }

    public final void a(ArrayList<MaaTariff> arrayList) {
        j.c(arrayList, "durationList");
        this.f13187c.clear();
        this.f13187c.addAll(arrayList);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.w$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDurationListAdapter$DurationViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/MaaDurationListItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/MaaDurationListAdapter;Lid/anteraja/maa/agent/databinding/MaaDurationListItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/MaaDurationListItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class b extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaDurationListAdapter f13189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final mw f13190b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MaaDurationListAdapter maaDurationListAdapter, mw mwVar) {
            super(mwVar.d());
            j.c(mwVar, "binding");
            this.f13189a = maaDurationListAdapter;
            this.f13190b = mwVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final mw getF13190b() {
            return this.f13190b;
        }
    }
}
