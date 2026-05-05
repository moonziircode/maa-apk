package androidx.navigation;

import android.os.Bundle;
import androidx.navigation.n;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
public abstract class w<D extends n> {

    public interface a {
    }

    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface b {
        String a();
    }

    public abstract n a(D d2, Bundle bundle, t tVar, a aVar);

    public void a(Bundle bundle) {
    }

    public abstract boolean b();

    public abstract D c();

    public Bundle d() {
        return null;
    }
}
