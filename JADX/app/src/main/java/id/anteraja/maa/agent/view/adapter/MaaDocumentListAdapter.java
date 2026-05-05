package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.ma;
import id.anteraja.maa.agent.model.response.MaaDocument;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.t, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u001f\u0012\u0010\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDocumentListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaDocumentListAdapter$DocumentViewHolder;", "documentList", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/response/MaaDocument;", "documentClickListener", "Lid/anteraja/maa/agent/view/adapter/DocumentClickListener;", "(Ljava/util/List;Lid/anteraja/maa/agent/view/adapter/DocumentClickListener;)V", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "DocumentViewHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDocumentListAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<MaaDocument> f13153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DocumentClickListener f13154b;

    public MaaDocumentListAdapter(List<MaaDocument> list, DocumentClickListener documentClickListener) {
        j.c(documentClickListener, "documentClickListener");
        this.f13153a = list;
        this.f13154b = documentClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        ma maVarA = ma.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) maVarA, "ItemDocumentBinding.infl…tInflater, parent, false)");
        return new a(maVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        List<MaaDocument> list = this.f13153a;
        MaaDocument maaDocument = list != null ? list.get(i) : null;
        if (maaDocument != null) {
            aVar.a(maaDocument, this.f13154b);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        List<MaaDocument> list = this.f13153a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.t$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDocumentListAdapter$DocumentViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/ItemDocumentBinding;", "(Lid/anteraja/maa/agent/databinding/ItemDocumentBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/ItemDocumentBinding;", "bind", BuildConfig.FLAVOR, "document", "Lid/anteraja/maa/agent/model/response/MaaDocument;", "documentClickListener", "Lid/anteraja/maa/agent/view/adapter/DocumentClickListener;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ma f13155a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ma maVar) {
            super(maVar.d());
            j.c(maVar, "binding");
            this.f13155a = maVar;
        }

        public final void a(MaaDocument maaDocument, DocumentClickListener documentClickListener) {
            j.c(maaDocument, "document");
            j.c(documentClickListener, "documentClickListener");
            FontTextView fontTextView = this.f13155a.e;
            j.a((Object) fontTextView, "binding.ftvName");
            fontTextView.setText(maaDocument.getName());
            this.f13155a.f11904d.setOnClickListener(new ViewOnClickListenerC0243a(documentClickListener, maaDocument));
            this.f13155a.f11903c.setOnClickListener(new b(documentClickListener, maaDocument));
        }

        /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.t$a$a, reason: collision with other inner class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
        static final class ViewOnClickListenerC0243a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ DocumentClickListener f13156a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MaaDocument f13157b;

            ViewOnClickListenerC0243a(DocumentClickListener documentClickListener, MaaDocument maaDocument) {
                this.f13156a = documentClickListener;
                this.f13157b = maaDocument;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13156a.a(this.f13157b);
            }
        }

        /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.t$a$b */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
        static final class b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ DocumentClickListener f13158a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MaaDocument f13159b;

            b(DocumentClickListener documentClickListener, MaaDocument maaDocument) {
                this.f13158a = documentClickListener;
                this.f13159b = maaDocument;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13158a.a(this.f13159b);
            }
        }
    }
}
