package com.bumptech.glide.load.b;

import androidx.core.f.e;
import com.bumptech.glide.load.b.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class t<Data, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<Data> f4149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.a<List<Throwable>> f4150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<? extends i<Data, ResourceType, Transcode>> f4151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4152d;

    public t(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<i<Data, ResourceType, Transcode>> list, e.a<List<Throwable>> aVar) {
        this.f4149a = cls;
        this.f4150b = aVar;
        this.f4151c = (List) com.bumptech.glide.h.j.a(list);
        this.f4152d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public v<Transcode> a(com.bumptech.glide.load.a.e<Data> eVar, com.bumptech.glide.load.i iVar, int i, int i2, i.a<ResourceType> aVar) throws q {
        List<Throwable> list = (List) com.bumptech.glide.h.j.a(this.f4150b.a());
        try {
            return a(eVar, iVar, i, i2, aVar, list);
        } finally {
            this.f4150b.a(list);
        }
    }

    private v<Transcode> a(com.bumptech.glide.load.a.e<Data> eVar, com.bumptech.glide.load.i iVar, int i, int i2, i.a<ResourceType> aVar, List<Throwable> list) throws q {
        int size = this.f4151c.size();
        v<Transcode> vVarA = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                vVarA = this.f4151c.get(i3).a(eVar, i, i2, iVar, aVar);
            } catch (q e) {
                list.add(e);
            }
            if (vVarA != null) {
                break;
            }
        }
        if (vVarA != null) {
            return vVarA;
        }
        throw new q(this.f4152d, new ArrayList(list));
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f4151c.toArray()) + '}';
    }
}
