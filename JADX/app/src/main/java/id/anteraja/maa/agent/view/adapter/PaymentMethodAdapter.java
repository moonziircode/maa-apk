package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.PaymentMethod;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.at, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005#$%&'B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\b\u0010\u0018\u001a\u00020\u0015H\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0015H\u0016J\u0018\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0015H\u0016J\u001e\u0010!\u001a\u00020\u001a2\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006("}, d2 = {"Lid/anteraja/maa/agent/view/adapter/PaymentMethodAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/PaymentMethodAdapter$ViewHolder;", "context", "Landroid/content/Context;", "options", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/PaymentMethod;", "Lkotlin/collections/ArrayList;", "totalBill", BuildConfig.FLAVOR, "listener", "Lid/anteraja/maa/agent/view/adapter/PaymentMethodAdapter$ItemListener;", "(Landroid/content/Context;Ljava/util/ArrayList;DLid/anteraja/maa/agent/view/adapter/PaymentMethodAdapter$ItemListener;)V", "getContext", "()Landroid/content/Context;", "getOptions", "()Ljava/util/ArrayList;", "setOptions", "(Ljava/util/ArrayList;)V", "selectedPosition", BuildConfig.FLAVOR, "getTotalBill", "()D", "getItemCount", "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateList", "payments", "Companion", "ItemListener", "PaymentMethodItemHolder", "ViewHolder", "ViewHolderLoading", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PaymentMethodAdapter extends RecyclerView.a<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12892a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f12894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<PaymentMethod> f12895d;
    private final double e;
    private final b f;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.at$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/PaymentMethodAdapter$ItemListener;", BuildConfig.FLAVOR, "onSelectPayment", BuildConfig.FLAVOR, "code", "Lid/anteraja/maa/agent/model/PaymentMethod;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(PaymentMethod paymentMethod);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.at$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f12906a = new h();

        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    public PaymentMethodAdapter(Context context, ArrayList<PaymentMethod> arrayList, double d2, b bVar) {
        j.c(context, "context");
        j.c(arrayList, "options");
        this.f12894c = context;
        this.f12895d = arrayList;
        this.e = d2;
        this.f = bVar;
        this.f12893b = -1;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.at$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/PaymentMethodAdapter$Companion;", BuildConfig.FLAVOR, "()V", "VIEW_LOADING", BuildConfig.FLAVOR, "VIEW_PAYMENT", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 0) {
            View viewInflate = layoutInflaterFrom.inflate(b.g.dX, viewGroup, false);
            j.a((Object) viewInflate, "layoutInflater.inflate(R…thod_item, parent, false)");
            return new c(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(b.g.di, viewGroup, false);
        j.a((Object) viewInflate2, "layoutInflater.inflate(\n…lse\n                    )");
        return new e(this, viewInflate2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(d dVar, int i) {
        j.c(dVar, "holder");
        if (dVar instanceof c) {
            PaymentMethod paymentMethod = this.f12895d.get(i);
            j.a((Object) paymentMethod, "options[position]");
            PaymentMethod paymentMethod2 = paymentMethod;
            c cVar = (c) dVar;
            View view = dVar.itemView;
            j.a((Object) view, "holder.itemView");
            if (j.a((Object) paymentMethod2.getPaymentCode(), (Object) "004")) {
                FontTextView fontTextView = (FontTextView) view.findViewById(b.f.tu);
                j.a((Object) fontTextView, "binding.tvType");
                fontTextView.setText(paymentMethod2.getPaymentMethod() + " (Saldo " + this.f12894c.getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(paymentMethod2.getSaldo()))) + ')');
                if (this.e > paymentMethod2.getSaldo()) {
                    ((ConstraintLayout) view.findViewById(b.f.dr)).setOnClickListener(h.f12906a);
                    FontTextView fontTextView2 = (FontTextView) view.findViewById(b.f.qX);
                    j.a((Object) fontTextView2, "binding.tvNote");
                    fontTextView2.setVisibility(0);
                    FontTextView fontTextView3 = (FontTextView) view.findViewById(b.f.qX);
                    j.a((Object) fontTextView3, "binding.tvNote");
                    fontTextView3.setText(this.f12894c.getString(b.l.p));
                } else {
                    ((ConstraintLayout) view.findViewById(b.f.dr)).setOnClickListener(new f(cVar, this, dVar, paymentMethod2));
                    FontTextView fontTextView4 = (FontTextView) view.findViewById(b.f.qX);
                    j.a((Object) fontTextView4, "binding.tvNote");
                    fontTextView4.setVisibility(8);
                }
            } else {
                FontTextView fontTextView5 = (FontTextView) view.findViewById(b.f.tu);
                j.a((Object) fontTextView5, "binding.tvType");
                fontTextView5.setText(paymentMethod2.getPaymentMethod());
                ((ConstraintLayout) view.findViewById(b.f.dr)).setOnClickListener(new g(cVar, this, dVar, paymentMethod2));
            }
            if (this.f12893b == cVar.getAdapterPosition()) {
                ((FontTextView) view.findViewById(b.f.tu)).setTextColor(androidx.core.content.a.c(this.f12894c, b.c.p));
                ((ConstraintLayout) view.findViewById(b.f.dr)).setBackgroundResource(b.e.M);
            } else {
                ((FontTextView) view.findViewById(b.f.tu)).setTextColor(androidx.core.content.a.c(this.f12894c, b.c.f11191b));
                ((ConstraintLayout) view.findViewById(b.f.dr)).setBackgroundResource(b.e.L);
            }
            String paymentCode = paymentMethod2.getPaymentCode();
            switch (paymentCode.hashCode()) {
                case 47664:
                    if (paymentCode.equals("000")) {
                        com.bumptech.glide.b.b(this.f12894c).a(Integer.valueOf(b.e.f11198d)).a((com.bumptech.glide.f.a<?>) new com.bumptech.glide.f.f().a(100, 100)).a((ImageView) view.findViewById(b.f.iT));
                    }
                    break;
                case 47665:
                    if (paymentCode.equals("001")) {
                        com.bumptech.glide.b.b(this.f12894c).a(paymentMethod2.getPmPathImage()).a((com.bumptech.glide.f.a<?>) new com.bumptech.glide.f.f().a(100, 100)).a((ImageView) view.findViewById(b.f.iT));
                    }
                    break;
                case 47668:
                    if (paymentCode.equals("004")) {
                        com.bumptech.glide.b.b(this.f12894c).a(Integer.valueOf(b.e.f11198d)).a((com.bumptech.glide.f.a<?>) new com.bumptech.glide.f.f().a(100, 100)).a((ImageView) view.findViewById(b.f.iT));
                    }
                    break;
                case 47670:
                    if (paymentCode.equals("006")) {
                        com.bumptech.glide.b.b(this.f12894c).a(paymentMethod2.getPmPathImage()).a((com.bumptech.glide.f.a<?>) new com.bumptech.glide.f.f().a(100, 100)).a((ImageView) view.findViewById(b.f.iT));
                    }
                    break;
                case 47730:
                    if (paymentCode.equals("024")) {
                        com.bumptech.glide.b.b(this.f12894c).a(paymentMethod2.getPmPathImage()).a((com.bumptech.glide.f.a<?>) new com.bumptech.glide.f.f().a(100, 100)).a((ImageView) view.findViewById(b.f.iT));
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.at$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/PaymentMethodAdapter$onBindViewHolder$1$2"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f12898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PaymentMethodAdapter f12899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d f12900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ PaymentMethod f12901d;

        f(c cVar, PaymentMethodAdapter paymentMethodAdapter, d dVar, PaymentMethod paymentMethod) {
            this.f12898a = cVar;
            this.f12899b = paymentMethodAdapter;
            this.f12900c = dVar;
            this.f12901d = paymentMethod;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b bVar = this.f12899b.f;
            if (bVar != null) {
                bVar.a(this.f12901d);
            }
            PaymentMethodAdapter paymentMethodAdapter = this.f12899b;
            paymentMethodAdapter.notifyItemChanged(paymentMethodAdapter.f12893b);
            this.f12899b.f12893b = this.f12898a.getAdapterPosition();
            PaymentMethodAdapter paymentMethodAdapter2 = this.f12899b;
            paymentMethodAdapter2.notifyItemChanged(paymentMethodAdapter2.f12893b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.at$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/PaymentMethodAdapter$onBindViewHolder$1$3"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f12902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PaymentMethodAdapter f12903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d f12904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ PaymentMethod f12905d;

        g(c cVar, PaymentMethodAdapter paymentMethodAdapter, d dVar, PaymentMethod paymentMethod) {
            this.f12902a = cVar;
            this.f12903b = paymentMethodAdapter;
            this.f12904c = dVar;
            this.f12905d = paymentMethod;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b bVar = this.f12903b.f;
            if (bVar != null) {
                bVar.a(this.f12905d);
            }
            PaymentMethodAdapter paymentMethodAdapter = this.f12903b;
            paymentMethodAdapter.notifyItemChanged(paymentMethodAdapter.f12893b);
            this.f12903b.f12893b = this.f12902a.getAdapterPosition();
            PaymentMethodAdapter paymentMethodAdapter2 = this.f12903b;
            paymentMethodAdapter2.notifyItemChanged(paymentMethodAdapter2.f12893b);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount */
    public int getE() {
        return this.f12895d.size();
    }

    public final void a(ArrayList<PaymentMethod> arrayList) {
        j.c(arrayList, "payments");
        this.f12895d.clear();
        this.f12895d.addAll(arrayList);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.at$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/PaymentMethodAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static class d extends RecyclerView.x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            j.c(view, "itemView");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.at$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/PaymentMethodAdapter$ViewHolderLoading;", "Lid/anteraja/maa/agent/view/adapter/PaymentMethodAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/PaymentMethodAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PaymentMethodAdapter f12897a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(PaymentMethodAdapter paymentMethodAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f12897a = paymentMethodAdapter;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.at$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/PaymentMethodAdapter$PaymentMethodItemHolder;", "Lid/anteraja/maa/agent/view/adapter/PaymentMethodAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/PaymentMethodAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PaymentMethodAdapter f12896a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PaymentMethodAdapter paymentMethodAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f12896a = paymentMethodAdapter;
        }
    }
}
