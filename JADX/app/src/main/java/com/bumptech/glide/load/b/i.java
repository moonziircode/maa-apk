package com.bumptech.glide.load.b;

import android.util.Log;
import androidx.core.f.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i<DataType, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<DataType> f4097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<? extends com.bumptech.glide.load.k<DataType, ResourceType>> f4098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.d.f.e<ResourceType, Transcode> f4099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e.a<List<Throwable>> f4100d;
    private final String e;

    interface a<ResourceType> {
        v<ResourceType> a(v<ResourceType> vVar);
    }

    public i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends com.bumptech.glide.load.k<DataType, ResourceType>> list, com.bumptech.glide.load.d.f.e<ResourceType, Transcode> eVar, e.a<List<Throwable>> aVar) {
        this.f4097a = cls;
        this.f4098b = list;
        this.f4099c = eVar;
        this.f4100d = aVar;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public v<Transcode> a(com.bumptech.glide.load.a.e<DataType> eVar, int i, int i2, com.bumptech.glide.load.i iVar, a<ResourceType> aVar) throws q {
        return this.f4099c.a(aVar.a(a(eVar, i, i2, iVar)), iVar);
    }

    private v<ResourceType> a(com.bumptech.glide.load.a.e<DataType> eVar, int i, int i2, com.bumptech.glide.load.i iVar) throws q {
        List<Throwable> list = (List) com.bumptech.glide.h.j.a(this.f4100d.a());
        try {
            return a(eVar, i, i2, iVar, list);
        } finally {
            this.f4100d.a(list);
        }
    }

    private v<ResourceType> a(com.bumptech.glide.load.a.e<DataType> eVar, int i, int i2, com.bumptech.glide.load.i iVar, List<Throwable> list) throws q {
        int size = this.f4098b.size();
        v<ResourceType> vVarA = null;
        for (int i3 = 0; i3 < size; i3++) {
            com.bumptech.glide.load.k<DataType, ResourceType> kVar = this.f4098b.get(i3);
            try {
                if (kVar.a(eVar.a(), iVar)) {
                    vVarA = kVar.a(eVar.a(), i, i2, iVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + kVar, e);
                }
                list.add(e);
            }
            if (vVarA != null) {
                break;
            }
        }
        if (vVarA != null) {
            return vVarA;
        }
        throw new q(this.e, new ArrayList(list));
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f4097a + ", decoders=" + this.f4098b + ", transcoder=" + this.f4099c + '}';
    }
}
