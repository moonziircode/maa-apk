package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.widget.i;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ov;
import id.anteraja.maa.agent.model.MaaPromoCodeUi;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.av, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002()B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J$\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u0017H\u0016J\u001c\u0010\u001d\u001a\u00020\u00152\n\u0010\u001e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0017H\u0016J\u001c\u0010 \u001a\u00060\u0002R\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0017H\u0016J\"\u0010$\u001a\u00020\u00152\u001a\u0010%\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\rJ\u0010\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u0017H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR*\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006*"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/PromoCodeItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/PromoCodeItemAdapter$MaaListItemHolder;", "context", "Landroid/content/Context;", "listener", "Lid/anteraja/maa/agent/view/adapter/PromoCodeItemAdapter$ListListener;", "(Landroid/content/Context;Lid/anteraja/maa/agent/view/adapter/PromoCodeItemAdapter$ListListener;)V", "getContext", "()Landroid/content/Context;", "list", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaPromoCodeUi;", "Lkotlin/collections/ArrayList;", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/PromoCodeItemAdapter$ListListener;", "add", BuildConfig.FLAVOR, "lastSize", BuildConfig.FLAVOR, "newOrder", BuildConfig.FLAVOR, "isUpdate", BuildConfig.FLAVOR, "getItemCount", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "newPromoCode", "remove", "size", "ListListener", "MaaListItemHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PromoCodeItemAdapter extends RecyclerView.a<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<MaaPromoCodeUi> f12919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f12920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f12921c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.av$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/PromoCodeItemAdapter$ListListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "taskList", "Lid/anteraja/maa/agent/model/MaaPromoCodeUi;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
        void a(MaaPromoCodeUi maaPromoCodeUi);
    }

    public PromoCodeItemAdapter(Context context, a aVar) {
        j.c(context, "context");
        j.c(aVar, "listener");
        this.f12920b = context;
        this.f12921c = aVar;
        this.f12919a = new ArrayList<>();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Context getF12920b() {
        return this.f12920b;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final a getF12921c() {
        return this.f12921c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        ov ovVarA = ov.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) ovVarA, "PromoItemNewBinding.infl…tInflater, parent, false)");
        return new b(this, ovVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f12919a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        j.c(bVar, "holder");
        MaaPromoCodeUi maaPromoCodeUi = this.f12919a.get(i);
        j.a((Object) maaPromoCodeUi, "list[position]");
        bVar.a(maaPromoCodeUi, bVar);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.av$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0000R\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/PromoCodeItemAdapter$MaaListItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/PromoItemNewBinding;", "(Lid/anteraja/maa/agent/view/adapter/PromoCodeItemAdapter;Lid/anteraja/maa/agent/databinding/PromoItemNewBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/PromoItemNewBinding;", "bind", BuildConfig.FLAVOR, "promoCode", "Lid/anteraja/maa/agent/model/MaaPromoCodeUi;", "holder", "Lid/anteraja/maa/agent/view/adapter/PromoCodeItemAdapter;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class b extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PromoCodeItemAdapter f12922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ov f12923b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(PromoCodeItemAdapter promoCodeItemAdapter, ov ovVar) {
            super(ovVar.a());
            j.c(ovVar, "binding");
            this.f12922a = promoCodeItemAdapter;
            this.f12923b = ovVar;
        }

        public final void a(MaaPromoCodeUi maaPromoCodeUi, b bVar) {
            j.c(maaPromoCodeUi, "promoCode");
            j.c(bVar, "holder");
            TextView textView = bVar.f12923b.h;
            j.a((Object) textView, "holder.binding.title");
            textView.setText(maaPromoCodeUi.getCode());
            TextView textView2 = bVar.f12923b.f11984b;
            j.a((Object) textView2, "holder.binding.desc1");
            textView2.setText(maaPromoCodeUi.getDescription());
            String strA = StringUtils.f16651a.a(StringUtils.f16651a.a(maaPromoCodeUi.getValidTo(), "yyyy-MM-dd'T'HH:mm:ss.SSSZ", (Locale) null).getTime(), "MMM dd, yyyy");
            TextView textView3 = bVar.f12923b.f11985c;
            j.a((Object) textView3, "holder.binding.desc2");
            textView3.setText(CommonLib.f16471b.a().getString(b.l.bg, strA));
            if (j.a((Object) maaPromoCodeUi.getIsActive(), (Object) true)) {
                bVar.f12923b.f11983a.setBackgroundResource(b.e.W);
                bVar.f12923b.h.setTextColor(androidx.core.content.a.c(this.f12922a.getF12920b(), b.c.h));
                i.a(this.f12923b.i, b.m.g);
                TextView textView4 = bVar.f12923b.i;
                j.a((Object) textView4, "holder.binding.tvChooseBtn");
                textView4.setText("Hapus Promo");
                AppCompatImageView appCompatImageView = bVar.f12923b.f11986d;
                j.a((Object) appCompatImageView, "holder.binding.icFlag");
                appCompatImageView.setVisibility(0);
                bVar.f12923b.f11985c.setTextColor(androidx.core.content.a.c(this.f12922a.getF12920b(), b.c.f11190a));
                bVar.f12923b.f11984b.setTextColor(androidx.core.content.a.c(this.f12922a.getF12920b(), b.c.f11190a));
                i.a(this.f12923b.f11984b, b.m.j);
                i.a(this.f12923b.f11985c, b.m.j);
            } else {
                bVar.f12923b.f11983a.setBackgroundResource(b.e.U);
                bVar.f12923b.h.setTextColor(androidx.core.content.a.c(this.f12922a.getF12920b(), b.c.l));
                i.a(this.f12923b.i, b.m.h);
                TextView textView5 = bVar.f12923b.i;
                j.a((Object) textView5, "holder.binding.tvChooseBtn");
                textView5.setText("Gunakan Promo");
                AppCompatImageView appCompatImageView2 = bVar.f12923b.f11986d;
                j.a((Object) appCompatImageView2, "holder.binding.icFlag");
                appCompatImageView2.setVisibility(4);
                bVar.f12923b.f11985c.setTextColor(androidx.core.content.a.c(this.f12922a.getF12920b(), b.c.m));
                bVar.f12923b.f11984b.setTextColor(androidx.core.content.a.c(this.f12922a.getF12920b(), b.c.m));
                i.a(this.f12923b.f11984b, b.m.i);
                i.a(this.f12923b.f11985c, b.m.i);
            }
            bVar.f12923b.i.setOnClickListener(new a(maaPromoCodeUi));
        }

        /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.av$b$a */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
        static final class a implements View.OnClickListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MaaPromoCodeUi f12925b;

            a(MaaPromoCodeUi maaPromoCodeUi) {
                this.f12925b = maaPromoCodeUi;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.this.f12922a.getF12921c().a(this.f12925b);
            }
        }
    }

    public final void a(ArrayList<MaaPromoCodeUi> arrayList) {
        this.f12919a.clear();
        if (arrayList != null) {
            this.f12919a.addAll(arrayList);
        }
        notifyDataSetChanged();
    }
}
