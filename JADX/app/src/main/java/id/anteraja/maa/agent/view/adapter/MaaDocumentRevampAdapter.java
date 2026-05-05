package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.response.MaaDocument;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.j;
import kotlin.v;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.u, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B+\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\u0018\u0010\u0013\u001a\u00020\b2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0007R\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDocumentRevampAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaDocumentRevampAdapter$DocumentViewHolder;", "documents", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/response/MaaDocument;", "onClick", "Lkotlin/Function1;", BuildConfig.FLAVOR, "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateData", "newDocuments", "DocumentViewHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDocumentRevampAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<MaaDocument> f13160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1<MaaDocument, v> f13161b;

    /* JADX WARN: Multi-variable type inference failed */
    public MaaDocumentRevampAdapter(List<MaaDocument> list, Function1<? super MaaDocument, v> function1) {
        j.c(list, "documents");
        j.c(function1, "onClick");
        this.f13160a = list;
        this.f13161b = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(b.g.dk, viewGroup, false);
        j.a((Object) viewInflate, "view");
        return new a(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        aVar.a(this.f13160a.get(i), this.f13161b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f13160a.size();
    }

    public final void a(List<MaaDocument> list) {
        j.c(list, "newDocuments");
        this.f13160a = list;
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.u$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J&\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0014\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000b0\u000fJ\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDocumentRevampAdapter$DocumentViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "subtitleTextView", "Landroid/widget/TextView;", "thumbnailImageView", "Landroid/widget/ImageView;", "titleTextView", "bind", BuildConfig.FLAVOR, "document", "Lid/anteraja/maa/agent/model/response/MaaDocument;", "onClick", "Lkotlin/Function1;", "getThumbnailResId", BuildConfig.FLAVOR, "fileType", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f13162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextView f13163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ImageView f13164c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            j.c(view, "itemView");
            View viewFindViewById = view.findViewById(b.f.nG);
            j.a((Object) viewFindViewById, "itemView.findViewById(R.id.titleTextView)");
            this.f13162a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(b.f.mN);
            j.a((Object) viewFindViewById2, "itemView.findViewById(R.id.subtitleTextView)");
            this.f13163b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(b.f.mZ);
            j.a((Object) viewFindViewById3, "itemView.findViewById(R.id.thumbnailImageView)");
            this.f13164c = (ImageView) viewFindViewById3;
        }

        public final void a(MaaDocument maaDocument, Function1<? super MaaDocument, v> function1) {
            j.c(function1, "onClick");
            this.f13162a.setText(maaDocument != null ? maaDocument.getName() : null);
            this.f13163b.setText(maaDocument != null ? maaDocument.getDescription() : null);
            this.f13164c.setImageResource(a(maaDocument != null ? maaDocument.getFileType() : null));
            this.itemView.setOnClickListener(new ViewOnClickListenerC0244a(function1, maaDocument));
        }

        /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.u$a$a, reason: collision with other inner class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
        static final class ViewOnClickListenerC0244a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function1 f13165a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MaaDocument f13166b;

            ViewOnClickListenerC0244a(Function1 function1, MaaDocument maaDocument) {
                this.f13165a = function1;
                this.f13166b = maaDocument;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13165a.a(this.f13166b);
            }
        }

        private final int a(String str) {
            if (str != null && str.hashCode() == 1644347675 && str.equals("DOCUMENT")) {
                return b.e.X;
            }
            return b.e.X;
        }
    }
}
