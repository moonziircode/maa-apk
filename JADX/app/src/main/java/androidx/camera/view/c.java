package androidx.camera.view;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.lifecycle.x;

/* JADX INFO: loaded from: classes.dex */
final class c<T> extends u<T> {
    private LiveData<T> e;

    /* JADX WARN: Multi-variable type inference failed */
    void a(LiveData<T> liveData) {
        LiveData<T> liveData2 = this.e;
        if (liveData2 != null) {
            super.b((LiveData) liveData2);
        }
        this.e = liveData;
        super.a(liveData, new x() { // from class: androidx.camera.view.-$$Lambda$SiuYYgzZ3sb454SjrDeYxRdIKl4
            @Override // androidx.lifecycle.x
            public final void onChanged(Object obj) {
                this.f$0.b(obj);
            }
        });
    }

    @Override // androidx.lifecycle.LiveData
    public T a() {
        LiveData<T> liveData = this.e;
        if (liveData == null) {
            return null;
        }
        return liveData.a();
    }
}
