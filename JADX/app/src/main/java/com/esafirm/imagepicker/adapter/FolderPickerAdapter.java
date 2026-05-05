package com.esafirm.imagepicker.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.esafirm.imagepicker.a;
import com.esafirm.imagepicker.features.e.c;
import com.esafirm.imagepicker.listeners.OnFolderClickListener;
import com.esafirm.imagepicker.model.Folder;
import com.esafirm.imagepicker.model.Image;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.esafirm.imagepicker.a.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000eH\u0016J\u0016\u0010\u0017\u001a\u00020\u00102\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0018R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/esafirm/imagepicker/adapter/FolderPickerAdapter;", "Lcom/esafirm/imagepicker/adapter/BaseListAdapter;", "Lcom/esafirm/imagepicker/adapter/FolderPickerAdapter$FolderViewHolder;", "context", "Landroid/content/Context;", "imageLoader", "Lcom/esafirm/imagepicker/features/imageloader/ImageLoader;", "folderClickListener", "Lcom/esafirm/imagepicker/listeners/OnFolderClickListener;", "(Landroid/content/Context;Lcom/esafirm/imagepicker/features/imageloader/ImageLoader;Lcom/esafirm/imagepicker/listeners/OnFolderClickListener;)V", "folders", BuildConfig.FLAVOR, "Lcom/esafirm/imagepicker/model/Folder;", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setData", BuildConfig.FLAVOR, "FolderViewHolder", "imagepicker_release"}, k = 1, mv = {1, 4, 0})
public final class FolderPickerAdapter extends BaseListAdapter<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Folder> f4464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final OnFolderClickListener f4465b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FolderPickerAdapter(Context context, com.esafirm.imagepicker.features.e.b bVar, OnFolderClickListener onFolderClickListener) {
        super(context, bVar);
        j.d(context, "context");
        j.d(bVar, "imageLoader");
        this.f4465b = onFolderClickListener;
        this.f4464a = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.d(viewGroup, "parent");
        View viewInflate = getF4461a().inflate(a.d.f4454c, viewGroup, false);
        j.b(viewInflate, "layout");
        return new a(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.d(aVar, "holder");
        Folder folder = (Folder) kotlin.collections.j.a((List) this.f4464a, i);
        if (folder != null) {
            getF4463c().a((Image) kotlin.collections.j.d((List) folder.a()), aVar.getF4466a(), c.FOLDER);
            aVar.getF4467b().setText(folder.getF4491b());
            aVar.getF4468c().setText(String.valueOf(folder.a().size()));
            aVar.itemView.setOnClickListener(new b(folder));
        }
    }

    /* JADX INFO: renamed from: com.esafirm.imagepicker.a.b$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/esafirm/imagepicker/adapter/FolderPickerAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 4, 0})
    static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Folder f4470b;

        b(Folder folder) {
            this.f4470b = folder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OnFolderClickListener onFolderClickListener = FolderPickerAdapter.this.f4465b;
            if (onFolderClickListener != null) {
                onFolderClickListener.onFolderClick(this.f4470b);
            }
        }
    }

    public final void a(List<Folder> list) {
        if (list != null) {
            this.f4464a.clear();
            this.f4464a.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f4464a.size();
    }

    /* JADX INFO: renamed from: com.esafirm.imagepicker.a.b$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/esafirm/imagepicker/adapter/FolderPickerAdapter$FolderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "image", "Landroid/widget/ImageView;", "getImage", "()Landroid/widget/ImageView;", "name", "Landroid/widget/TextView;", "getName", "()Landroid/widget/TextView;", "number", "getNumber", "imagepicker_release"}, k = 1, mv = {1, 4, 0})
    public static final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImageView f4466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextView f4467b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final TextView f4468c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            j.d(view, "itemView");
            ImageView imageView = (ImageView) view.findViewById(a.c.f);
            j.b(imageView, "itemView.image");
            this.f4466a = imageView;
            TextView textView = (TextView) view.findViewById(a.c.n);
            j.b(textView, "itemView.tv_name");
            this.f4467b = textView;
            TextView textView2 = (TextView) view.findViewById(a.c.o);
            j.b(textView2, "itemView.tv_number");
            this.f4468c = textView2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ImageView getF4466a() {
            return this.f4466a;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextView getF4467b() {
            return this.f4467b;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextView getF4468c() {
            return this.f4468c;
        }
    }
}
