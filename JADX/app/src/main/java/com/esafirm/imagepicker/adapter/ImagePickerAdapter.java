package com.esafirm.imagepicker.adapter;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.esafirm.imagepicker.a;
import com.esafirm.imagepicker.listeners.OnImageClickListener;
import com.esafirm.imagepicker.listeners.OnImageSelectedListener;
import com.esafirm.imagepicker.model.Image;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: com.esafirm.imagepicker.a.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001d\u001a\u00020\u001bH\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u0010\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0018\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001bH\u0016J\u0006\u0010)\u001a\u00020\u0018J\u0018\u0010*\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0014\u0010+\u001a\u00020\u00182\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0010\u0010,\u001a\u00020\u00182\b\u0010\r\u001a\u0004\u0018\u00010\u000eR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/esafirm/imagepicker/adapter/ImagePickerAdapter;", "Lcom/esafirm/imagepicker/adapter/BaseListAdapter;", "Lcom/esafirm/imagepicker/adapter/ImagePickerAdapter$ImageViewHolder;", "context", "Landroid/content/Context;", "imageLoader", "Lcom/esafirm/imagepicker/features/imageloader/ImageLoader;", "selectedImages", BuildConfig.FLAVOR, "Lcom/esafirm/imagepicker/model/Image;", "itemClickListener", "Lcom/esafirm/imagepicker/listeners/OnImageClickListener;", "(Landroid/content/Context;Lcom/esafirm/imagepicker/features/imageloader/ImageLoader;Ljava/util/List;Lcom/esafirm/imagepicker/listeners/OnImageClickListener;)V", "imageSelectedListener", "Lcom/esafirm/imagepicker/listeners/OnImageSelectedListener;", "images", BuildConfig.FLAVOR, "getSelectedImages", "()Ljava/util/List;", "videoDurationHolder", "Ljava/util/HashMap;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "addSelected", BuildConfig.FLAVOR, "image", "position", BuildConfig.FLAVOR, "getItem", "getItemCount", "isSelected", BuildConfig.FLAVOR, "mutateSelection", "runnable", "Ljava/lang/Runnable;", "onBindViewHolder", "viewHolder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "removeAllSelectedSingleClick", "removeSelectedImage", "setData", "setImageSelectedListener", "ImageViewHolder", "imagepicker_release"}, k = 1, mv = {1, 4, 0})
public final class ImagePickerAdapter extends BaseListAdapter<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Image> f4471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Image> f4472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private OnImageSelectedListener f4473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap<Long, String> f4474d;
    private final OnImageClickListener e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePickerAdapter(Context context, com.esafirm.imagepicker.features.e.b bVar, List<? extends Image> list, OnImageClickListener onImageClickListener) {
        super(context, bVar);
        j.d(context, "context");
        j.d(bVar, "imageLoader");
        j.d(list, "selectedImages");
        j.d(onImageClickListener, "itemClickListener");
        this.e = onImageClickListener;
        this.f4471a = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.f4472b = arrayList;
        this.f4474d = new HashMap<>();
        List<? extends Image> list2 = list;
        if (!list2.isEmpty()) {
            arrayList.addAll(list2);
        }
    }

    public final List<Image> d() {
        return this.f4472b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.d(viewGroup, "parent");
        View viewInflate = getF4461a().inflate(a.d.f4455d, viewGroup, false);
        j.b(viewInflate, "layout");
        return new a(viewInflate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v16, types: [T, java.lang.String] */
    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.d(aVar, "viewHolder");
        Image image = (Image) kotlin.collections.j.a((List) this.f4471a, i);
        if (image != null) {
            boolean zA = a(image);
            getF4463c().a(image, aVar.getF4475a(), com.esafirm.imagepicker.features.e.c.GALLERY);
            s.a aVar2 = new s.a();
            aVar2.f17398a = false;
            s.d dVar = new s.d();
            dVar.f17401a = BuildConfig.FLAVOR;
            if (com.esafirm.imagepicker.helper.c.a(image)) {
                dVar.f17401a = getF4462b().getResources().getString(a.f.f4460d);
                aVar2.f17398a = true;
            }
            if (com.esafirm.imagepicker.helper.c.b(image)) {
                if (!this.f4474d.containsKey(Long.valueOf(image.getF4493b()))) {
                    this.f4474d.put(Long.valueOf(image.getF4493b()), com.esafirm.imagepicker.helper.c.b(getF4462b(), Uri.withAppendedPath(MediaStore.Files.getContentUri("external"), BuildConfig.FLAVOR + image.getF4493b())));
                }
                dVar.f17401a = this.f4474d.get(Long.valueOf(image.getF4493b()));
                aVar2.f17398a = true;
            }
            aVar.getF4477c().setText((String) dVar.f17401a);
            aVar.getF4477c().setVisibility(aVar2.f17398a ? 0 : 8);
            aVar.getF4476b().setAlpha(zA ? 0.5f : 0.0f);
            aVar.itemView.setOnClickListener(new c(dVar, aVar2, zA, image, i));
            FrameLayout f4478d = aVar.getF4478d();
            if (f4478d != null) {
                f4478d.setForeground(zA ? androidx.core.content.a.a(getF4462b(), a.b.f4447d) : null);
            }
        }
    }

    /* JADX INFO: renamed from: com.esafirm.imagepicker.a.c$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/esafirm/imagepicker/adapter/ImagePickerAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 4, 0})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s.d f4483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ s.a f4484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f4485d;
        final /* synthetic */ Image e;
        final /* synthetic */ int f;

        c(s.d dVar, s.a aVar, boolean z, Image image, int i) {
            this.f4483b = dVar;
            this.f4484c = aVar;
            this.f4485d = z;
            this.e = image;
            this.f = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            boolean zOnImageClick = ImagePickerAdapter.this.e.onImageClick(this.f4485d);
            if (this.f4485d) {
                ImagePickerAdapter.this.b(this.e, this.f);
            } else if (zOnImageClick) {
                ImagePickerAdapter.this.a(this.e, this.f);
            }
        }
    }

    private final boolean a(Image image) {
        List<Image> list = this.f4472b;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (j.a((Object) ((Image) it.next()).getF4495d(), (Object) image.getF4495d())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f4471a.size();
    }

    public final void a(List<? extends Image> list) {
        j.d(list, "images");
        this.f4471a.clear();
        this.f4471a.addAll(list);
    }

    /* JADX INFO: renamed from: com.esafirm.imagepicker.a.c$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 4, 0})
    static final class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Image f4480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4481c;

        b(Image image, int i) {
            this.f4480b = image;
            this.f4481c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ImagePickerAdapter.this.d().add(this.f4480b);
            ImagePickerAdapter.this.notifyItemChanged(this.f4481c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Image image, int i) {
        a(new b(image, i));
    }

    /* JADX INFO: renamed from: com.esafirm.imagepicker.a.c$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 4, 0})
    static final class e implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Image f4488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4489c;

        e(Image image, int i) {
            this.f4488b = image;
            this.f4489c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ImagePickerAdapter.this.d().remove(this.f4488b);
            ImagePickerAdapter.this.notifyItemChanged(this.f4489c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Image image, int i) {
        a(new e(image, i));
    }

    /* JADX INFO: renamed from: com.esafirm.imagepicker.a.c$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 4, 0})
    static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ImagePickerAdapter.this.d().clear();
            ImagePickerAdapter.this.notifyDataSetChanged();
        }
    }

    public final void e() {
        a(new d());
    }

    private final void a(Runnable runnable) {
        runnable.run();
        OnImageSelectedListener onImageSelectedListener = this.f4473c;
        if (onImageSelectedListener != null) {
            onImageSelectedListener.onSelectionUpdate(this.f4472b);
        }
    }

    public final void a(OnImageSelectedListener onImageSelectedListener) {
        this.f4473c = onImageSelectedListener;
    }

    /* JADX INFO: renamed from: com.esafirm.imagepicker.a.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/esafirm/imagepicker/adapter/ImagePickerAdapter$ImageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "alphaView", "getAlphaView", "()Landroid/view/View;", "container", "Landroid/widget/FrameLayout;", "getContainer", "()Landroid/widget/FrameLayout;", "fileTypeIndicator", "Landroid/widget/TextView;", "getFileTypeIndicator", "()Landroid/widget/TextView;", "imageView", "Landroid/widget/ImageView;", "getImageView", "()Landroid/widget/ImageView;", "imagepicker_release"}, k = 1, mv = {1, 4, 0})
    public static final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImageView f4475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f4476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final TextView f4477c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final FrameLayout f4478d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            j.d(view, "itemView");
            ImageView imageView = (ImageView) view.findViewById(a.c.g);
            j.b(imageView, "itemView.image_view");
            this.f4475a = imageView;
            View viewFindViewById = view.findViewById(a.c.p);
            j.b(viewFindViewById, "itemView.view_alpha");
            this.f4476b = viewFindViewById;
            TextView textView = (TextView) view.findViewById(a.c.f4449b);
            j.b(textView, "itemView.ef_item_file_type_indicator");
            this.f4477c = textView;
            this.f4478d = (FrameLayout) (view instanceof FrameLayout ? view : null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ImageView getF4475a() {
            return this.f4475a;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final View getF4476b() {
            return this.f4476b;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextView getF4477c() {
            return this.f4477c;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final FrameLayout getF4478d() {
            return this.f4478d;
        }
    }
}
