package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.a;
import androidx.core.graphics.drawable.IconCompat;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class k {

    public static class e {
        String A;
        Bundle B;
        int C;
        int D;
        Notification E;
        RemoteViews F;
        RemoteViews G;
        RemoteViews H;
        String I;
        int J;
        String K;
        long L;
        int M;
        boolean N;
        d O;
        Notification P;
        boolean Q;

        @Deprecated
        public ArrayList<String> R;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f1891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<a> f1892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ArrayList<a> f1893c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        CharSequence f1894d;
        CharSequence e;
        PendingIntent f;
        PendingIntent g;
        RemoteViews h;
        Bitmap i;
        CharSequence j;
        int k;
        int l;
        boolean m;
        boolean n;
        f o;
        CharSequence p;
        CharSequence[] q;
        int r;
        int s;
        boolean t;
        String u;
        boolean v;
        String w;
        boolean x;
        boolean y;
        boolean z;

        public e(Context context, String str) {
            this.f1892b = new ArrayList<>();
            this.f1893c = new ArrayList<>();
            this.m = true;
            this.x = false;
            this.C = 0;
            this.D = 0;
            this.J = 0;
            this.M = 0;
            Notification notification = new Notification();
            this.P = notification;
            this.f1891a = context;
            this.I = str;
            notification.when = System.currentTimeMillis();
            this.P.audioStreamType = -1;
            this.l = 0;
            this.R = new ArrayList<>();
            this.N = true;
        }

        @Deprecated
        public e(Context context) {
            this(context, null);
        }

        public e a(long j) {
            this.P.when = j;
            return this;
        }

        public e a(boolean z) {
            this.m = z;
            return this;
        }

        public e a(int i) {
            this.P.icon = i;
            return this;
        }

        public e a(CharSequence charSequence) {
            this.f1894d = d(charSequence);
            return this;
        }

        public e b(CharSequence charSequence) {
            this.e = d(charSequence);
            return this;
        }

        public e b(int i) {
            this.k = i;
            return this;
        }

        public e a(int i, int i2, boolean z) {
            this.r = i;
            this.s = i2;
            this.t = z;
            return this;
        }

        public e a(PendingIntent pendingIntent) {
            this.f = pendingIntent;
            return this;
        }

        public e b(PendingIntent pendingIntent) {
            this.P.deleteIntent = pendingIntent;
            return this;
        }

        public e c(CharSequence charSequence) {
            this.P.tickerText = d(charSequence);
            return this;
        }

        public e a(Bitmap bitmap) {
            this.i = b(bitmap);
            return this;
        }

        private Bitmap b(Bitmap bitmap) {
            if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
                return bitmap;
            }
            Resources resources = this.f1891a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(a.b.f1840b);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(a.b.f1839a);
            if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
                return bitmap;
            }
            double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
            return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
        }

        public e a(Uri uri) {
            this.P.sound = uri;
            this.P.audioStreamType = -1;
            if (Build.VERSION.SDK_INT >= 21) {
                this.P.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            }
            return this;
        }

        public e a(long[] jArr) {
            this.P.vibrate = jArr;
            return this;
        }

        public e a(int i, int i2, int i3) {
            this.P.ledARGB = i;
            this.P.ledOnMS = i2;
            this.P.ledOffMS = i3;
            int i4 = (this.P.ledOnMS == 0 || this.P.ledOffMS == 0) ? 0 : 1;
            Notification notification = this.P;
            notification.flags = i4 | (notification.flags & (-2));
            return this;
        }

        public e b(boolean z) {
            a(2, z);
            return this;
        }

        public e c(boolean z) {
            a(16, z);
            return this;
        }

        public e d(boolean z) {
            this.x = z;
            return this;
        }

        public e c(int i) {
            this.P.defaults = i;
            if ((i & 4) != 0) {
                this.P.flags |= 1;
            }
            return this;
        }

        private void a(int i, boolean z) {
            if (z) {
                Notification notification = this.P;
                notification.flags = i | notification.flags;
            } else {
                Notification notification2 = this.P;
                notification2.flags = (~i) & notification2.flags;
            }
        }

        public e d(int i) {
            this.l = i;
            return this;
        }

        public Bundle a() {
            if (this.B == null) {
                this.B = new Bundle();
            }
            return this.B;
        }

        public e a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f1892b.add(new a(i, charSequence, pendingIntent));
            return this;
        }

        public e a(f fVar) {
            if (this.o != fVar) {
                this.o = fVar;
                if (fVar != null) {
                    fVar.a(this);
                }
            }
            return this;
        }

        public e e(int i) {
            this.C = i;
            return this;
        }

        public e f(int i) {
            this.D = i;
            return this;
        }

        public e a(String str) {
            this.I = str;
            return this;
        }

        public Notification b() {
            return new l(this).b();
        }

        protected static CharSequence d(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }
    }

    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected e f1895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        CharSequence f1896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f1897c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f1898d = false;

        public void a(Bundle bundle) {
        }

        public void a(j jVar) {
        }

        public RemoteViews b(j jVar) {
            return null;
        }

        public RemoteViews c(j jVar) {
            return null;
        }

        public RemoteViews d(j jVar) {
            return null;
        }

        public void a(e eVar) {
            if (this.f1895a != eVar) {
                this.f1895a = eVar;
                if (eVar != null) {
                    eVar.a(this);
                }
            }
        }
    }

    public static class b extends f {
        private Bitmap e;
        private Bitmap f;
        private boolean g;

        public b a(Bitmap bitmap) {
            this.e = bitmap;
            return this;
        }

        public b b(Bitmap bitmap) {
            this.f = bitmap;
            this.g = true;
            return this;
        }

        @Override // androidx.core.app.k.f
        public void a(j jVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.BigPictureStyle bigPictureStyleBigPicture = new Notification.BigPictureStyle(jVar.a()).setBigContentTitle(this.f1896b).bigPicture(this.e);
                if (this.g) {
                    bigPictureStyleBigPicture.bigLargeIcon(this.f);
                }
                if (this.f1898d) {
                    bigPictureStyleBigPicture.setSummaryText(this.f1897c);
                }
            }
        }
    }

    public static class c extends f {
        private CharSequence e;

        public c a(CharSequence charSequence) {
            this.e = e.d(charSequence);
            return this;
        }

        @Override // androidx.core.app.k.f
        public void a(j jVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(jVar.a()).setBigContentTitle(this.f1896b).bigText(this.e);
                if (this.f1898d) {
                    bigTextStyleBigText.setSummaryText(this.f1897c);
                }
            }
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f1883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f1884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public int f1885c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CharSequence f1886d;
        public PendingIntent e;
        private IconCompat f;
        private final n[] g;
        private final n[] h;
        private boolean i;
        private final int j;
        private final boolean k;

        public a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i != 0 ? IconCompat.a(null, BuildConfig.FLAVOR, i) : null, charSequence, pendingIntent);
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, n[] nVarArr, n[] nVarArr2, boolean z, int i, boolean z2, boolean z3) {
            this.f1884b = true;
            this.f = iconCompat;
            if (iconCompat != null && iconCompat.a() == 2) {
                this.f1885c = iconCompat.c();
            }
            this.f1886d = e.d(charSequence);
            this.e = pendingIntent;
            this.f1883a = bundle == null ? new Bundle() : bundle;
            this.g = nVarArr;
            this.h = nVarArr2;
            this.i = z;
            this.j = i;
            this.f1884b = z2;
            this.k = z3;
        }

        public IconCompat a() {
            int i;
            if (this.f == null && (i = this.f1885c) != 0) {
                this.f = IconCompat.a(null, BuildConfig.FLAVOR, i);
            }
            return this.f;
        }

        public CharSequence b() {
            return this.f1886d;
        }

        public PendingIntent c() {
            return this.e;
        }

        public Bundle d() {
            return this.f1883a;
        }

        public boolean e() {
            return this.i;
        }

        public n[] f() {
            return this.g;
        }

        public int g() {
            return this.j;
        }

        public boolean h() {
            return this.k;
        }

        public n[] i() {
            return this.h;
        }

        public boolean j() {
            return this.f1884b;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private PendingIntent f1887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private PendingIntent f1888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private IconCompat f1889c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1890d;
        private int e;
        private int f;

        public PendingIntent a() {
            return this.f1887a;
        }

        public PendingIntent b() {
            return this.f1888b;
        }

        public IconCompat c() {
            return this.f1889c;
        }

        public int d() {
            return this.f1890d;
        }

        public int e() {
            return this.e;
        }

        public boolean f() {
            return (this.f & 1) != 0;
        }

        public boolean g() {
            return (this.f & 2) != 0;
        }

        public static Notification.BubbleMetadata a(d dVar) {
            if (dVar == null) {
                return null;
            }
            Notification.BubbleMetadata.Builder suppressNotification = new Notification.BubbleMetadata.Builder().setAutoExpandBubble(dVar.f()).setDeleteIntent(dVar.b()).setIcon(dVar.c().e()).setIntent(dVar.a()).setSuppressNotification(dVar.g());
            if (dVar.d() != 0) {
                suppressNotification.setDesiredHeight(dVar.d());
            }
            if (dVar.e() != 0) {
                suppressNotification.setDesiredHeightResId(dVar.e());
            }
            return suppressNotification.build();
        }
    }

    public static Bundle a(Notification notification) {
        if (Build.VERSION.SDK_INT >= 19) {
            return notification.extras;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return m.a(notification);
        }
        return null;
    }
}
