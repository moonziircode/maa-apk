package id.anteraja.maa.common.utils.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.common.a;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.b.i;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.db.service.model.MaaPackaging;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.maa.common.utils.ui.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001f B%\u0012\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u0014\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0013H\u0016J\u001c\u0010\u0018\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J\u0014\u0010\u001c\u001a\u00020\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR*\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R!\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006!"}, d2 = {"Lid/anteraja/maa/common/utils/ui/MaaPackagingAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/common/utils/ui/MaaPackagingAdapter$MaaListItemHolder;", "packagingList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/db/service/model/MaaPackaging;", "Lkotlin/collections/ArrayList;", "listener", "Lid/anteraja/maa/common/utils/ui/MaaPackagingAdapter$ItemListListener;", "(Ljava/util/ArrayList;Lid/anteraja/maa/common/utils/ui/MaaPackagingAdapter$ItemListListener;)V", "getListener", "()Lid/anteraja/maa/common/utils/ui/MaaPackagingAdapter$ItemListListener;", "mPackagingList", "getMPackagingList", "()Ljava/util/ArrayList;", "setMPackagingList", "(Ljava/util/ArrayList;)V", "getPackagingList", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateListOrder", "newPackagings", BuildConfig.FLAVOR, "ItemListListener", "MaaListItemHolder", "common_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPackagingAdapter extends RecyclerView.a<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<MaaPackaging> f16642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<MaaPackaging> f16643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f16644c;

    /* JADX INFO: renamed from: id.anteraja.maa.common.utils.ui.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/common/utils/ui/MaaPackagingAdapter$ItemListListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "packaging", "Lid/anteraja/maa/db/service/model/MaaPackaging;", "common_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
        void a(MaaPackaging maaPackaging);
    }

    public MaaPackagingAdapter(ArrayList<MaaPackaging> arrayList, a aVar) {
        j.c(arrayList, "packagingList");
        j.c(aVar, "listener");
        this.f16643b = arrayList;
        this.f16644c = aVar;
        this.f16642a = new ArrayList<>();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getF16644c() {
        return this.f16644c;
    }

    public final void a(List<MaaPackaging> list) {
        j.c(list, "newPackagings");
        this.f16642a.clear();
        this.f16642a.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        i iVarA = i.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) iVarA, "PackagingListItemBinding…tInflater, parent, false)");
        this.f16642a.addAll(this.f16643b);
        return new b(this, iVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount */
    public int getE() {
        return this.f16642a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        j.c(bVar, "holder");
        MaaPackaging maaPackaging = this.f16642a.get(i);
        j.a((Object) maaPackaging, "mPackagingList[position]");
        MaaPackaging maaPackaging2 = maaPackaging;
        FontTextView fontTextView = bVar.getF16646b().h;
        j.a((Object) fontTextView, "holder.binding.tvType");
        String label = maaPackaging2.getLabel();
        Objects.requireNonNull(label, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = label.toLowerCase();
        j.b(lowerCase, "(this as java.lang.String).toLowerCase()");
        fontTextView.setText(n.e(lowerCase));
        FontTextView fontTextView2 = bVar.getF16646b().f;
        j.a((Object) fontTextView2, "holder.binding.tvDimension");
        fontTextView2.setText(maaPackaging2.getDescription());
        FontTextView fontTextView3 = bVar.getF16646b().g;
        j.a((Object) fontTextView3, "holder.binding.tvPrice");
        fontTextView3.setText(CommonLib.f16471b.a().getString(a.d.f16463c, StringUtils.f16651a.d(maaPackaging2.getPrice())));
        if (i == kotlin.collections.j.a((List) this.f16642a)) {
            View view = bVar.getF16646b().e;
            j.a((Object) view, "holder.binding.line");
            view.setVisibility(8);
        } else {
            View view2 = bVar.getF16646b().e;
            j.a((Object) view2, "holder.binding.line");
            view2.setVisibility(0);
        }
        bVar.getF16646b().f16503d.setOnClickListener(new c(bVar, maaPackaging2, i));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.common.utils.ui.a$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/common/utils/ui/MaaPackagingAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f16648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MaaPackaging f16649c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f16650d;

        c(b bVar, MaaPackaging maaPackaging, int i) {
            this.f16648b = bVar;
            this.f16649c = maaPackaging;
            this.f16650d = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPackagingAdapter.this.getF16644c().a(this.f16649c);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.common.utils.ui.a$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/common/utils/ui/MaaPackagingAdapter$MaaListItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/common/databinding/PackagingListItemBinding;", "(Lid/anteraja/maa/common/utils/ui/MaaPackagingAdapter;Lid/anteraja/maa/common/databinding/PackagingListItemBinding;)V", "getBinding", "()Lid/anteraja/maa/common/databinding/PackagingListItemBinding;", "common_release"}, k = 1, mv = {1, 1, 15})
    public final class b extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaPackagingAdapter f16645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i f16646b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MaaPackagingAdapter maaPackagingAdapter, i iVar) {
            super(iVar.d());
            j.c(iVar, "binding");
            this.f16645a = maaPackagingAdapter;
            this.f16646b = iVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final i getF16646b() {
            return this.f16646b;
        }
    }
}
