package id.anteraja.maa.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.lz;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.model.HomeFeature;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.view.a.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0015\u0016B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\fH\u0016J\u001c\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\fH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Lid/anteraja/maa/view/adapter/HomeFeatureAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/view/adapter/HomeFeatureAdapter$ViewHolder;", "items", BuildConfig.FLAVOR, "Lid/anteraja/maa/model/HomeFeature;", "listener", "Lid/anteraja/maa/view/adapter/HomeFeatureAdapter$HomeFeatureAdapterListener;", "(Ljava/util/List;Lid/anteraja/maa/view/adapter/HomeFeatureAdapter$HomeFeatureAdapterListener;)V", "getListener", "()Lid/anteraja/maa/view/adapter/HomeFeatureAdapter$HomeFeatureAdapterListener;", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "HomeFeatureAdapterListener", "ViewHolder", "app_release"}, k = 1, mv = {1, 1, 15})
public final class HomeFeatureAdapter extends RecyclerView.a<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<HomeFeature> f16873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f16874b;

    /* JADX INFO: renamed from: id.anteraja.maa.view.a.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/view/adapter/HomeFeatureAdapter$HomeFeatureAdapterListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "item", "Lid/anteraja/maa/model/HomeFeature;", "app_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
        void a(HomeFeature homeFeature);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getF16874b() {
        return this.f16874b;
    }

    public HomeFeatureAdapter(List<HomeFeature> list, a aVar) {
        j.c(list, "items");
        j.c(aVar, "listener");
        this.f16873a = list;
        this.f16874b = aVar;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.a.a$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/view/adapter/HomeFeatureAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/HomeFeatureItemBinding;", "(Lid/anteraja/maa/view/adapter/HomeFeatureAdapter;Lid/anteraja/maa/agent/databinding/HomeFeatureItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/HomeFeatureItemBinding;", "app_release"}, k = 1, mv = {1, 1, 15})
    public final class b extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HomeFeatureAdapter f16875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final lz f16876b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(HomeFeatureAdapter homeFeatureAdapter, lz lzVar) {
            super(lzVar.a());
            j.c(lzVar, "binding");
            this.f16875a = homeFeatureAdapter;
            this.f16876b = lzVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final lz getF16876b() {
            return this.f16876b;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        lz lzVarA = lz.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) lzVarA, "HomeFeatureItemBinding.i…          false\n        )");
        return new b(this, lzVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        j.c(bVar, "holder");
        HomeFeature homeFeature = this.f16873a.get(i);
        lz f16876b = bVar.getF16876b();
        com.bumptech.glide.b.b(new CommonLib().a()).a(homeFeature.getIcon()).a((ImageView) f16876b.f11898b);
        AppCompatTextView appCompatTextView = f16876b.f11899c;
        j.a((Object) appCompatTextView, "labelTracking");
        appCompatTextView.setText(homeFeature.getInfo());
        LinearLayout linearLayoutA = f16876b.a();
        j.a((Object) linearLayoutA, "root");
        ViewGroup.LayoutParams layoutParams = linearLayoutA.getLayoutParams();
        if (layoutParams == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.google.android.flexbox.FlexboxLayoutManager.LayoutParams");
        }
        FlexboxLayoutManager.b bVar2 = (FlexboxLayoutManager.b) layoutParams;
        bVar2.a(0.0f);
        LinearLayout linearLayoutA2 = f16876b.a();
        j.a((Object) linearLayoutA2, "root");
        linearLayoutA2.setLayoutParams(bVar2);
        bVar.getF16876b().f11897a.setOnClickListener(new c(homeFeature, bVar));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.a.a$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/view/adapter/HomeFeatureAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HomeFeature f16878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f16879c;

        c(HomeFeature homeFeature, b bVar) {
            this.f16878b = homeFeature;
            this.f16879c = bVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            HomeFeatureAdapter.this.getF16874b().a(this.f16878b);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount */
    public int getE() {
        return this.f16873a.size();
    }
}
