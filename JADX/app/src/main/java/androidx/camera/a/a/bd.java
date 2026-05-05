package androidx.camera.a.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public interface bd {

    public enum a {
        IMAGE_CAPTURE,
        PREVIEW,
        IMAGE_ANALYSIS,
        VIDEO_CAPTURE
    }

    public interface b {
        bd newInstance(Context context) throws androidx.camera.a.ah;
    }

    y a(a aVar);
}
