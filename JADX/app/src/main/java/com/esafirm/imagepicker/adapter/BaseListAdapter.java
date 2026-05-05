package com.esafirm.imagepicker.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.x;
import com.esafirm.imagepicker.features.e.b;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.esafirm.imagepicker.a.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/esafirm/imagepicker/adapter/BaseListAdapter;", "T", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "context", "Landroid/content/Context;", "imageLoader", "Lcom/esafirm/imagepicker/features/imageloader/ImageLoader;", "(Landroid/content/Context;Lcom/esafirm/imagepicker/features/imageloader/ImageLoader;)V", "getContext", "()Landroid/content/Context;", "getImageLoader", "()Lcom/esafirm/imagepicker/features/imageloader/ImageLoader;", "inflater", "Landroid/view/LayoutInflater;", "getInflater", "()Landroid/view/LayoutInflater;", "imagepicker_release"}, k = 1, mv = {1, 4, 0})
public abstract class BaseListAdapter<T extends RecyclerView.x> extends RecyclerView.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LayoutInflater f4461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f4462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f4463c;

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Context getF4462b() {
        return this.f4462b;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final b getF4463c() {
        return this.f4463c;
    }

    public BaseListAdapter(Context context, b bVar) {
        j.d(context, "context");
        j.d(bVar, "imageLoader");
        this.f4462b = context;
        this.f4463c = bVar;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        j.b(layoutInflaterFrom, "LayoutInflater.from(context)");
        this.f4461a = layoutInflaterFrom;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final LayoutInflater getF4461a() {
        return this.f4461a;
    }
}
