package com.google.android.libraries.places.internal;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.g.v;
import androidx.g.a.a.b;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import com.google.android.libraries.places.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class zzew extends c {
    private final int zzd;
    private final ArrayList<RecyclerView.x> zzb = new ArrayList<>();
    private final ArrayList<RecyclerView.x> zzc = new ArrayList<>();
    final ArrayList<RecyclerView.x> zza = new ArrayList<>();

    public zzew(Resources resources) {
        this.zzd = resources.getDimensionPixelSize(R.dimen.places_autocomplete_vertical_dropdown);
    }

    @Override // androidx.recyclerview.widget.c, androidx.recyclerview.widget.o
    public final boolean animateAdd(RecyclerView.x xVar) {
        try {
            endAnimation(xVar);
            v.a(xVar.itemView, 0.0f);
            if ((xVar instanceof zzex) && ((zzex) xVar).zzb()) {
                this.zzb.add(xVar);
                return true;
            }
            this.zzc.add(xVar);
            return true;
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    @Override // androidx.recyclerview.widget.c, androidx.recyclerview.widget.RecyclerView.f
    public final void endAnimation(RecyclerView.x xVar) {
        try {
            super.endAnimation(xVar);
            View view = xVar.itemView;
            if (this.zzb.remove(xVar)) {
                zza(view);
                dispatchAddFinished(xVar);
            }
            zza();
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    @Override // androidx.recyclerview.widget.c, androidx.recyclerview.widget.RecyclerView.f
    public final boolean isRunning() {
        try {
            if (super.isRunning() || !this.zzb.isEmpty()) {
                return true;
            }
            return !this.zza.isEmpty();
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    @Override // androidx.recyclerview.widget.c, androidx.recyclerview.widget.RecyclerView.f
    public final void endAnimations() {
        try {
            for (int size = this.zzb.size() - 1; size >= 0; size--) {
                RecyclerView.x xVar = this.zzb.get(size);
                zza(xVar.itemView);
                dispatchAddFinished(xVar);
                this.zzb.remove(size);
            }
            ArrayList<RecyclerView.x> arrayList = this.zza;
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                arrayList.get(size2).itemView.animate().cancel();
            }
            super.endAnimations();
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    @Override // androidx.recyclerview.widget.c, androidx.recyclerview.widget.RecyclerView.f
    public final void runPendingAnimations() {
        try {
            ArrayList<RecyclerView.x> arrayList = this.zzc;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                RecyclerView.x xVar = arrayList.get(i2);
                i2++;
                super.animateAdd(xVar);
            }
            this.zzc.clear();
            super.runPendingAnimations();
            if (this.zzb.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList(this.zzb);
            this.zzb.clear();
            ArrayList arrayList3 = arrayList2;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj = arrayList3.get(i);
                i++;
                RecyclerView.x xVar2 = (RecyclerView.x) obj;
                View view = xVar2.itemView;
                this.zza.add(xVar2);
                long moveDuration = getMoveDuration();
                if (xVar2 instanceof zzex) {
                    moveDuration += (long) (((zzex) xVar2).zza() * 67);
                }
                view.setTranslationY(-this.zzd);
                view.setAlpha(0.0f);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                viewPropertyAnimatorAnimate.cancel();
                viewPropertyAnimatorAnimate.translationY(0.0f).alpha(1.0f).setDuration(133L).setInterpolator(new b()).setStartDelay(moveDuration);
                viewPropertyAnimatorAnimate.setListener(new zzev(this, view, xVar2, viewPropertyAnimatorAnimate)).start();
            }
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza() {
        if (isRunning()) {
            return;
        }
        dispatchAnimationsFinished();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zza(View view) {
        view.setAlpha(1.0f);
        view.setTranslationY(0.0f);
    }
}
