package androidx.camera.a.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class al<C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<C> f969a = new HashSet();

    @Override // 
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public abstract al<C> clone();

    public void a(List<C> list) {
        this.f969a.addAll(list);
    }

    public List<C> d() {
        return Collections.unmodifiableList(new ArrayList(this.f969a));
    }
}
