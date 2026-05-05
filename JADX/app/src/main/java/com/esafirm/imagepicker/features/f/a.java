package com.esafirm.imagepicker.features.f;

import android.content.Context;
import android.os.Parcelable;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.esafirm.imagepicker.a;
import com.esafirm.imagepicker.adapter.FolderPickerAdapter;
import com.esafirm.imagepicker.adapter.ImagePickerAdapter;
import com.esafirm.imagepicker.features.c;
import com.esafirm.imagepicker.features.e.b;
import com.esafirm.imagepicker.features.j;
import com.esafirm.imagepicker.listeners.OnFolderClickListener;
import com.esafirm.imagepicker.listeners.OnImageClickListener;
import com.esafirm.imagepicker.listeners.OnImageSelectedListener;
import com.esafirm.imagepicker.model.Folder;
import com.esafirm.imagepicker.model.Image;
import com.esafirm.imagepicker.view.GridSpacingItemDecoration;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RecyclerView f4537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f4538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private GridLayoutManager f4539d;
    private GridSpacingItemDecoration e;
    private ImagePickerAdapter f;
    private FolderPickerAdapter g;
    private Parcelable h;
    private int i;
    private int j;

    public a(RecyclerView recyclerView, c cVar, int i) {
        this.f4537b = recyclerView;
        this.f4538c = cVar;
        this.f4536a = recyclerView.getContext();
        a(i);
    }

    public void a(Parcelable parcelable) {
        this.f4539d.a(parcelable);
    }

    public Parcelable a() {
        return this.f4539d.e();
    }

    public void a(int i) {
        this.i = i == 1 ? 3 : 5;
        this.j = i == 1 ? 2 : 4;
        int i2 = this.f4538c.m() && f() ? this.j : this.i;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f4536a, i2);
        this.f4539d = gridLayoutManager;
        this.f4537b.setLayoutManager(gridLayoutManager);
        this.f4537b.setHasFixedSize(true);
        b(i2);
    }

    public void a(ArrayList<Image> arrayList, OnImageClickListener onImageClickListener, final OnFolderClickListener onFolderClickListener) {
        if (this.f4538c.b() == 1 && arrayList != null && arrayList.size() > 1) {
            arrayList = null;
        }
        b bVarB = com.esafirm.imagepicker.features.b.a().b();
        this.f = new ImagePickerAdapter(this.f4536a, bVarB, arrayList, onImageClickListener);
        this.g = new FolderPickerAdapter(this.f4536a, bVarB, new OnFolderClickListener() { // from class: com.esafirm.imagepicker.features.f.-$$Lambda$a$CzGervFPMaosaN9wB8sraC50Vo4
            @Override // com.esafirm.imagepicker.listeners.OnFolderClickListener
            public final void onFolderClick(Folder folder) {
                this.f$0.a(onFolderClickListener, folder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(OnFolderClickListener onFolderClickListener, Folder folder) {
        this.h = this.f4537b.getLayoutManager().e();
        onFolderClickListener.onFolderClick(folder);
    }

    private void b(int i) {
        GridSpacingItemDecoration gridSpacingItemDecoration = this.e;
        if (gridSpacingItemDecoration != null) {
            this.f4537b.b(gridSpacingItemDecoration);
        }
        GridSpacingItemDecoration gridSpacingItemDecoration2 = new GridSpacingItemDecoration(i, this.f4536a.getResources().getDimensionPixelSize(a.C0112a.f4442b), false);
        this.e = gridSpacingItemDecoration2;
        this.f4537b.a(gridSpacingItemDecoration2);
        this.f4539d.a(i);
    }

    public boolean b() {
        if (!this.f4538c.m() || f()) {
            return false;
        }
        b((List<Folder>) null);
        return true;
    }

    private boolean f() {
        return this.f4537b.getAdapter() == null || (this.f4537b.getAdapter() instanceof FolderPickerAdapter);
    }

    public String c() {
        if (f()) {
            return com.esafirm.imagepicker.helper.a.a(this.f4536a, this.f4538c);
        }
        if (this.f4538c.b() == 1) {
            return com.esafirm.imagepicker.helper.a.b(this.f4536a, this.f4538c);
        }
        int size = this.f.d().size();
        if (!com.esafirm.imagepicker.helper.c.a(this.f4538c.i()) && size == 0) {
            return com.esafirm.imagepicker.helper.a.b(this.f4536a, this.f4538c);
        }
        return this.f4538c.c() == 999 ? String.format(this.f4536a.getString(a.f.i), Integer.valueOf(size)) : String.format(this.f4536a.getString(a.f.j), Integer.valueOf(size), Integer.valueOf(this.f4538c.c()));
    }

    public void a(List<Image> list) {
        this.f.a(list);
        b(this.i);
        this.f4537b.setAdapter(this.f);
    }

    public void b(List<Folder> list) {
        this.g.a(list);
        b(this.j);
        this.f4537b.setAdapter(this.g);
        if (this.h != null) {
            this.f4539d.a(this.j);
            this.f4537b.getLayoutManager().a(this.h);
        }
    }

    private void g() {
        if (this.f == null) {
            throw new IllegalStateException("Must call setupAdapters first!");
        }
    }

    public List<Image> d() {
        g();
        return this.f.d();
    }

    public void a(OnImageSelectedListener onImageSelectedListener) {
        g();
        this.f.a(onImageSelectedListener);
    }

    public boolean a(boolean z) {
        if (this.f4538c.b() == 2) {
            if (this.f.d().size() >= this.f4538c.c() && !z) {
                Toast.makeText(this.f4536a, a.f.e, 0).show();
                return false;
            }
        } else if (this.f4538c.b() == 1 && this.f.d().size() > 0) {
            this.f.e();
        }
        return true;
    }

    public boolean e() {
        return (f() || this.f.d().isEmpty() || this.f4538c.p() == j.ALL || this.f4538c.p() == j.GALLERY_ONLY) ? false : true;
    }
}
