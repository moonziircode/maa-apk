package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ot;
import id.anteraja.maa.agent.model.MaaPromoCode;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ag, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002$%B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0013H\u0016J\u001c\u0010\u0019\u001a\u00020\u00112\n\u0010\u001a\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J\u001c\u0010\u001c\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0013H\u0016J\u0014\u0010 \u001a\u00020\u00112\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u0015J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0013H\u0002R*\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006&"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPromoCodeItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaPromoCodeItemAdapter$MaaListItemHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/MaaPromoCodeItemAdapter$ListListener;", "(Lid/anteraja/maa/agent/view/adapter/MaaPromoCodeItemAdapter$ListListener;)V", "list", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaPromoCode;", "Lkotlin/collections/ArrayList;", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/MaaPromoCodeItemAdapter$ListListener;", "add", BuildConfig.FLAVOR, "lastSize", BuildConfig.FLAVOR, "newOrder", BuildConfig.FLAVOR, "isUpdate", BuildConfig.FLAVOR, "getItemCount", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "newPromoCode", "remove", "size", "ListListener", "MaaListItemHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPromoCodeItemAdapter extends RecyclerView.a<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<MaaPromoCode> f12786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f12787b;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ag$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPromoCodeItemAdapter$ListListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "taskList", "Lid/anteraja/maa/agent/model/MaaPromoCode;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
        void a(MaaPromoCode maaPromoCode);
    }

    public MaaPromoCodeItemAdapter(a aVar) {
        j.c(aVar, "listener");
        this.f12787b = aVar;
        this.f12786a = new ArrayList<>();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getF12787b() {
        return this.f12787b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        ot otVarA = ot.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) otVarA, "PromoItemBinding.inflate…tInflater, parent, false)");
        return new b(this, otVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f12786a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        j.c(bVar, "holder");
        MaaPromoCode maaPromoCode = this.f12786a.get(i);
        j.a((Object) maaPromoCode, "list[position]");
        bVar.a(maaPromoCode, bVar);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ag$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0000R\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPromoCodeItemAdapter$MaaListItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/PromoItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/MaaPromoCodeItemAdapter;Lid/anteraja/maa/agent/databinding/PromoItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/PromoItemBinding;", "bind", BuildConfig.FLAVOR, "promoCode", "Lid/anteraja/maa/agent/model/MaaPromoCode;", "holder", "Lid/anteraja/maa/agent/view/adapter/MaaPromoCodeItemAdapter;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class b extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaPromoCodeItemAdapter f12788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ot f12789b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MaaPromoCodeItemAdapter maaPromoCodeItemAdapter, ot otVar) {
            super(otVar.d());
            j.c(otVar, "binding");
            this.f12788a = maaPromoCodeItemAdapter;
            this.f12789b = otVar;
        }

        public final void a(MaaPromoCode maaPromoCode, b bVar) {
            j.c(maaPromoCode, "promoCode");
            j.c(bVar, "holder");
            FontTextView fontTextView = bVar.f12789b.g;
            j.a((Object) fontTextView, "holder.binding.tvPromoCode");
            fontTextView.setText(maaPromoCode.getCode());
            FontTextView fontTextView2 = bVar.f12789b.h;
            j.a((Object) fontTextView2, "holder.binding.tvPromoInfo");
            fontTextView2.setText(maaPromoCode.getDescription());
            String strA = StringUtils.f16651a.a(StringUtils.f16651a.a(maaPromoCode.getValidTo(), "yyyy-MM-dd'T'HH:mm:ss.SSSZ", (Locale) null).getTime(), "MMM dd, yyyy");
            FontTextView fontTextView3 = bVar.f12789b.f;
            j.a((Object) fontTextView3, "holder.binding.tvPeriod");
            fontTextView3.setText(CommonLib.f16471b.a().getString(b.l.bg, strA));
            bVar.f12789b.f11981c.setOnClickListener(new a(maaPromoCode));
        }

        /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ag$b$a */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
        static final class a implements View.OnClickListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MaaPromoCode f12791b;

            a(MaaPromoCode maaPromoCode) {
                this.f12791b = maaPromoCode;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.this.f12788a.getF12787b().a(this.f12791b);
            }
        }
    }

    public final void a(List<MaaPromoCode> list) {
        j.c(list, "newPromoCode");
        this.f12786a.clear();
        this.f12786a.addAll(list);
        notifyDataSetChanged();
    }
}
