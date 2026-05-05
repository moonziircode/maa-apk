package androidx.databinding;

import android.util.Log;
import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MergedDataBinderMapper extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<Class<? extends c>> f2198a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<c> f2199b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f2200c = new CopyOnWriteArrayList();

    public void a(c cVar) {
        if (this.f2198a.add((Class<? extends c>) cVar.getClass())) {
            this.f2199b.add(cVar);
            Iterator<c> it = cVar.a().iterator();
            while (it.hasNext()) {
                a(it.next());
            }
        }
    }

    @Override // androidx.databinding.c
    public ViewDataBinding a(d dVar, View view, int i) {
        Iterator<c> it = this.f2199b.iterator();
        while (it.hasNext()) {
            ViewDataBinding viewDataBindingA = it.next().a(dVar, view, i);
            if (viewDataBindingA != null) {
                return viewDataBindingA;
            }
        }
        if (b()) {
            return a(dVar, view, i);
        }
        return null;
    }

    @Override // androidx.databinding.c
    public ViewDataBinding a(d dVar, View[] viewArr, int i) {
        Iterator<c> it = this.f2199b.iterator();
        while (it.hasNext()) {
            ViewDataBinding viewDataBindingA = it.next().a(dVar, viewArr, i);
            if (viewDataBindingA != null) {
                return viewDataBindingA;
            }
        }
        if (b()) {
            return a(dVar, viewArr, i);
        }
        return null;
    }

    private boolean b() {
        boolean z = false;
        for (String str : this.f2200c) {
            try {
                Class<?> cls = Class.forName(str);
                if (c.class.isAssignableFrom(cls)) {
                    a((c) cls.newInstance());
                    this.f2200c.remove(str);
                    z = true;
                }
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e);
            } catch (InstantiationException e2) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e2);
            }
        }
        return z;
    }
}
