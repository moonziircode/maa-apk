package okhttp3.internal.cache;

import com.karumi.dexter.BuildConfig;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import kotlin.text.n;
import kotlin.v;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.io.FileSystem;
import okhttp3.internal.platform.Platform;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Sink;
import okio.Source;
import okio.p;

/* JADX INFO: renamed from: okhttp3.internal.b.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010)\n\u0002\b\u0007*\u0001\u0014\u0018\u0000 [2\u00020\u00012\u00020\u0002:\u0004[\\]^B7\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\b\u00108\u001a\u000209H\u0002J\b\u0010:\u001a\u000209H\u0016J!\u0010;\u001a\u0002092\n\u0010<\u001a\u00060=R\u00020\u00002\u0006\u0010>\u001a\u00020\u0010H\u0000¢\u0006\u0002\b?J\u0006\u0010@\u001a\u000209J \u0010A\u001a\b\u0018\u00010=R\u00020\u00002\u0006\u0010B\u001a\u00020(2\b\b\u0002\u0010C\u001a\u00020\u000bH\u0007J\u0006\u0010D\u001a\u000209J\b\u0010E\u001a\u000209H\u0016J\u0017\u0010F\u001a\b\u0018\u00010GR\u00020\u00002\u0006\u0010B\u001a\u00020(H\u0086\u0002J\u0006\u0010H\u001a\u000209J\u0006\u0010I\u001a\u00020\u0010J\b\u0010J\u001a\u00020\u0010H\u0002J\b\u0010K\u001a\u00020%H\u0002J\b\u0010L\u001a\u000209H\u0002J\b\u0010M\u001a\u000209H\u0002J\u0010\u0010N\u001a\u0002092\u0006\u0010O\u001a\u00020(H\u0002J\r\u0010P\u001a\u000209H\u0000¢\u0006\u0002\bQJ\u000e\u0010R\u001a\u00020\u00102\u0006\u0010B\u001a\u00020(J\u0019\u0010S\u001a\u00020\u00102\n\u0010T\u001a\u00060)R\u00020\u0000H\u0000¢\u0006\u0002\bUJ\b\u0010V\u001a\u00020\u0010H\u0002J\u0006\u00105\u001a\u00020\u000bJ\u0010\u0010W\u001a\f\u0012\b\u0012\u00060GR\u00020\u00000XJ\u0006\u0010Y\u001a\u000209J\u0010\u0010Z\u001a\u0002092\u0006\u0010B\u001a\u00020(H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0010X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010&\u001a\u0012\u0012\u0004\u0012\u00020(\u0012\b\u0012\u00060)R\u00020\u00000'X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R&\u0010\n\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u000e\u00101\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107¨\u0006_"}, d2 = {"Lokhttp3/internal/cache/DiskLruCache;", "Ljava/io/Closeable;", "Ljava/io/Flushable;", "fileSystem", "Lokhttp3/internal/io/FileSystem;", "directory", "Ljava/io/File;", "appVersion", BuildConfig.FLAVOR, "valueCount", "maxSize", BuildConfig.FLAVOR, "taskRunner", "Lokhttp3/internal/concurrent/TaskRunner;", "(Lokhttp3/internal/io/FileSystem;Ljava/io/File;IIJLokhttp3/internal/concurrent/TaskRunner;)V", "civilizedFileSystem", BuildConfig.FLAVOR, "cleanupQueue", "Lokhttp3/internal/concurrent/TaskQueue;", "cleanupTask", "okhttp3/internal/cache/DiskLruCache$cleanupTask$1", "Lokhttp3/internal/cache/DiskLruCache$cleanupTask$1;", "closed", "getClosed$okhttp", "()Z", "setClosed$okhttp", "(Z)V", "getDirectory", "()Ljava/io/File;", "getFileSystem$okhttp", "()Lokhttp3/internal/io/FileSystem;", "hasJournalErrors", "initialized", "journalFile", "journalFileBackup", "journalFileTmp", "journalWriter", "Lokio/BufferedSink;", "lruEntries", "Ljava/util/LinkedHashMap;", BuildConfig.FLAVOR, "Lokhttp3/internal/cache/DiskLruCache$Entry;", "getLruEntries$okhttp", "()Ljava/util/LinkedHashMap;", "value", "getMaxSize", "()J", "setMaxSize", "(J)V", "mostRecentRebuildFailed", "mostRecentTrimFailed", "nextSequenceNumber", "redundantOpCount", "size", "getValueCount$okhttp", "()I", "checkNotClosed", BuildConfig.FLAVOR, "close", "completeEdit", "editor", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "success", "completeEdit$okhttp", "delete", "edit", "key", "expectedSequenceNumber", "evictAll", "flush", "get", "Lokhttp3/internal/cache/DiskLruCache$Snapshot;", "initialize", "isClosed", "journalRebuildRequired", "newJournalWriter", "processJournal", "readJournal", "readJournalLine", "line", "rebuildJournal", "rebuildJournal$okhttp", "remove", "removeEntry", "entry", "removeEntry$okhttp", "removeOldestEntry", "snapshots", BuildConfig.FLAVOR, "trimToSize", "validateKey", "Companion", "Editor", "Entry", "Snapshot", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class DiskLruCache implements Closeable, Flushable {
    private long A;
    private final TaskQueue B;
    private final e C;
    private final FileSystem D;
    private final File E;
    private final int F;
    private final int G;
    private long m;
    private final File n;
    private final File o;
    private final File p;
    private long q;
    private BufferedSink r;
    private final LinkedHashMap<String, c> s;
    private int t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;
    public static final a l = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f17801a = "journal";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f17802b = "journal.tmp";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f17803c = "journal.bkp";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f17804d = "libcore.io.DiskLruCache";
    public static final String e = "1";
    public static final long f = -1;
    public static final Regex g = new Regex("[a-z0-9_-]{1,120}");
    public static final String h = "CLEAN";
    public static final String i = "DIRTY";
    public static final String j = "REMOVE";
    public static final String k = "READ";

    /* JADX INFO: renamed from: okhttp3.internal.b.d$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/io/IOException;", "invoke"}, k = 3, mv = {1, 4, 0})
    static final class f extends Lambda implements Function1<IOException, v> {
        f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ v a(IOException iOException) {
            a2(iOException);
            return v.f17480a;
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public final void a2(IOException iOException) {
            j.d(iOException, "it");
            DiskLruCache diskLruCache = DiskLruCache.this;
            if (!okhttp3.internal.b.f || Thread.holdsLock(diskLruCache)) {
                DiskLruCache.this.u = true;
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            j.b(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(diskLruCache);
            throw new AssertionError(sb.toString());
        }
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final FileSystem getD() {
        return this.D;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final File getE() {
        return this.E;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getG() {
        return this.G;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: okhttp3.internal.b.d$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"okhttp3/internal/cache/DiskLruCache$cleanupTask$1", "Lokhttp3/internal/concurrent/Task;", "runOnce", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class e extends Task {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DiskLruCache f17822a;

        @Override // okhttp3.internal.concurrent.Task
        public long a() {
            synchronized (this.f17822a) {
                if (!this.f17822a.w || this.f17822a.getX()) {
                    return -1L;
                }
                try {
                    this.f17822a.d();
                } catch (IOException unused) {
                    this.f17822a.y = true;
                }
                try {
                    if (this.f17822a.l()) {
                        this.f17822a.c();
                        this.f17822a.t = 0;
                    }
                } catch (IOException unused2) {
                    this.f17822a.z = true;
                    this.f17822a.r = p.a(p.a());
                }
                return -1L;
            }
        }
    }

    private final void i() throws IOException {
        BufferedSource bufferedSourceA = p.a(this.D.a(this.n));
        Throwable th = (Throwable) null;
        try {
            BufferedSource bufferedSource = bufferedSourceA;
            String strT = bufferedSource.t();
            String strT2 = bufferedSource.t();
            String strT3 = bufferedSource.t();
            String strT4 = bufferedSource.t();
            String strT5 = bufferedSource.t();
            if (!(!j.a((Object) f17804d, (Object) strT)) && !(!j.a((Object) e, (Object) strT2)) && !(!j.a((Object) String.valueOf(this.F), (Object) strT3)) && !(!j.a((Object) String.valueOf(this.G), (Object) strT4))) {
                int i2 = 0;
                if (!(strT5.length() > 0)) {
                    while (true) {
                        try {
                            c(bufferedSource.t());
                            i2++;
                        } catch (EOFException unused) {
                            this.t = i2 - this.s.size();
                            if (!bufferedSource.g()) {
                                c();
                            } else {
                                this.r = j();
                            }
                            v vVar = v.f17480a;
                            kotlin.io.b.a(bufferedSourceA, th);
                            return;
                        }
                    }
                }
            }
            throw new IOException("unexpected journal header: [" + strT + ", " + strT2 + ", " + strT4 + ", " + strT5 + ']');
        } finally {
        }
    }

    private final BufferedSink j() throws FileNotFoundException {
        return p.a(new FaultHidingSink(this.D.c(this.n), new f()));
    }

    private final void c(String str) throws IOException {
        String strSubstring;
        String str2 = str;
        int iA = n.a((CharSequence) str2, ' ', 0, false, 6, (Object) null);
        if (iA == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i2 = iA + 1;
        int iA2 = n.a((CharSequence) str2, ' ', i2, false, 4, (Object) null);
        if (iA2 == -1) {
            Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
            strSubstring = str.substring(i2);
            j.b(strSubstring, "(this as java.lang.String).substring(startIndex)");
            String str3 = j;
            if (iA == str3.length() && n.b(str, str3, false, 2, (Object) null)) {
                this.s.remove(strSubstring);
                return;
            }
        } else {
            Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
            strSubstring = str.substring(i2, iA2);
            j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        c cVar = this.s.get(strSubstring);
        if (cVar == null) {
            cVar = new c(this, strSubstring);
            this.s.put(strSubstring, cVar);
        }
        if (iA2 != -1) {
            String str4 = h;
            if (iA == str4.length() && n.b(str, str4, false, 2, (Object) null)) {
                Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                String strSubstring2 = str.substring(iA2 + 1);
                j.b(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                List<String> listA = n.a((CharSequence) strSubstring2, new char[]{' '}, false, 0, 6, (Object) null);
                cVar.a(true);
                cVar.a((b) null);
                cVar.a(listA);
                return;
            }
        }
        if (iA2 == -1) {
            String str5 = i;
            if (iA == str5.length() && n.b(str, str5, false, 2, (Object) null)) {
                cVar.a(new b(this, cVar));
                return;
            }
        }
        if (iA2 == -1) {
            String str6 = k;
            if (iA == str6.length() && n.b(str, str6, false, 2, (Object) null)) {
                return;
            }
        }
        throw new IOException("unexpected journal line: " + str);
    }

    private final void k() throws IOException {
        this.D.d(this.o);
        Iterator<c> it = this.s.values().iterator();
        while (it.hasNext()) {
            c next = it.next();
            j.b(next, "i.next()");
            c cVar = next;
            int i2 = 0;
            if (cVar.getG() == null) {
                int i3 = this.G;
                while (i2 < i3) {
                    this.q += cVar.getF17812b()[i2];
                    i2++;
                }
            } else {
                cVar.a((b) null);
                int i4 = this.G;
                while (i2 < i4) {
                    this.D.d(cVar.b().get(i2));
                    this.D.d(cVar.c().get(i2));
                    i2++;
                }
                it.remove();
            }
        }
    }

    public final synchronized void c() throws IOException {
        BufferedSink bufferedSink = this.r;
        if (bufferedSink != null) {
            bufferedSink.close();
        }
        BufferedSink bufferedSinkA = p.a(this.D.b(this.o));
        Throwable th = (Throwable) null;
        try {
            BufferedSink bufferedSink2 = bufferedSinkA;
            bufferedSink2.b(f17804d).c(10);
            bufferedSink2.b(e).c(10);
            bufferedSink2.k(this.F).c(10);
            bufferedSink2.k(this.G).c(10);
            bufferedSink2.c(10);
            for (c cVar : this.s.values()) {
                if (cVar.getG() != null) {
                    bufferedSink2.b(i).c(32);
                    bufferedSink2.b(cVar.getJ());
                    bufferedSink2.c(10);
                } else {
                    bufferedSink2.b(h).c(32);
                    bufferedSink2.b(cVar.getJ());
                    cVar.a(bufferedSink2);
                    bufferedSink2.c(10);
                }
            }
            v vVar = v.f17480a;
            kotlin.io.b.a(bufferedSinkA, th);
            if (this.D.e(this.n)) {
                this.D.a(this.n, this.p);
            }
            this.D.a(this.o, this.n);
            this.D.d(this.p);
            this.r = j();
            this.u = false;
            this.z = false;
        } finally {
        }
    }

    public final synchronized d a(String str) throws IOException {
        j.d(str, "key");
        b();
        m();
        d(str);
        c cVar = this.s.get(str);
        if (cVar == null) {
            return null;
        }
        j.b(cVar, "lruEntries[key] ?: return null");
        d dVarI = cVar.i();
        if (dVarI == null) {
            return null;
        }
        this.t++;
        BufferedSink bufferedSink = this.r;
        j.a(bufferedSink);
        bufferedSink.b(k).c(32).b(str).c(10);
        if (l()) {
            TaskQueue.a(this.B, this.C, 0L, 2, null);
        }
        return dVarI;
    }

    public static /* synthetic */ b a(DiskLruCache diskLruCache, String str, long j2, int i2, Object obj) throws IOException {
        if ((i2 & 2) != 0) {
            j2 = f;
        }
        return diskLruCache.a(str, j2);
    }

    public final synchronized b a(String str, long j2) throws IOException {
        j.d(str, "key");
        b();
        m();
        d(str);
        c cVar = this.s.get(str);
        if (j2 != f && (cVar == null || cVar.getI() != j2)) {
            return null;
        }
        if ((cVar != null ? cVar.getG() : null) != null) {
            return null;
        }
        if (cVar != null && cVar.getH() != 0) {
            return null;
        }
        if (!this.y && !this.z) {
            BufferedSink bufferedSink = this.r;
            j.a(bufferedSink);
            bufferedSink.b(i).c(32).b(str).c(10);
            bufferedSink.flush();
            if (this.u) {
                return null;
            }
            if (cVar == null) {
                cVar = new c(this, str);
                this.s.put(str, cVar);
            }
            b bVar = new b(this, cVar);
            cVar.a(bVar);
            return bVar;
        }
        TaskQueue.a(this.B, this.C, 0L, 2, null);
        return null;
    }

    public final synchronized void a(b bVar, boolean z) throws IOException {
        j.d(bVar, "editor");
        c f17808d = bVar.getF17808d();
        if (!j.a(f17808d.getG(), bVar)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (z && !f17808d.getE()) {
            int i2 = this.G;
            for (int i3 = 0; i3 < i2; i3++) {
                boolean[] f17806b = bVar.getF17806b();
                j.a(f17806b);
                if (!f17806b[i3]) {
                    bVar.d();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i3);
                }
                if (!this.D.e(f17808d.c().get(i3))) {
                    bVar.d();
                    return;
                }
            }
        }
        int i4 = this.G;
        for (int i5 = 0; i5 < i4; i5++) {
            File file = f17808d.c().get(i5);
            if (z && !f17808d.getF()) {
                if (this.D.e(file)) {
                    File file2 = f17808d.b().get(i5);
                    this.D.a(file, file2);
                    long j2 = f17808d.getF17812b()[i5];
                    long jF = this.D.f(file2);
                    f17808d.getF17812b()[i5] = jF;
                    this.q = (this.q - j2) + jF;
                }
            } else {
                this.D.d(file);
            }
        }
        f17808d.a((b) null);
        if (f17808d.getF()) {
            a(f17808d);
            return;
        }
        this.t++;
        BufferedSink bufferedSink = this.r;
        j.a(bufferedSink);
        if (f17808d.getE() || z) {
            f17808d.a(true);
            bufferedSink.b(h).c(32);
            bufferedSink.b(f17808d.getJ());
            f17808d.a(bufferedSink);
            bufferedSink.c(10);
            if (z) {
                long j3 = this.A;
                this.A = 1 + j3;
                f17808d.a(j3);
            }
        } else {
            this.s.remove(f17808d.getJ());
            bufferedSink.b(j).c(32);
            bufferedSink.b(f17808d.getJ());
            bufferedSink.c(10);
        }
        bufferedSink.flush();
        if (this.q > this.m || l()) {
            TaskQueue.a(this.B, this.C, 0L, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean l() {
        int i2 = this.t;
        return i2 >= 2000 && i2 >= this.s.size();
    }

    public final synchronized boolean b(String str) throws IOException {
        j.d(str, "key");
        b();
        m();
        d(str);
        c cVar = this.s.get(str);
        if (cVar == null) {
            return false;
        }
        j.b(cVar, "lruEntries[key] ?: return false");
        boolean zA = a(cVar);
        if (zA && this.q <= this.m) {
            this.y = false;
        }
        return zA;
    }

    public final boolean a(c cVar) throws IOException {
        BufferedSink bufferedSink;
        j.d(cVar, "entry");
        if (!this.v) {
            if (cVar.getH() > 0 && (bufferedSink = this.r) != null) {
                bufferedSink.b(i);
                bufferedSink.c(32);
                bufferedSink.b(cVar.getJ());
                bufferedSink.c(10);
                bufferedSink.flush();
            }
            if (cVar.getH() > 0 || cVar.getG() != null) {
                cVar.b(true);
                return true;
            }
        }
        b g2 = cVar.getG();
        if (g2 != null) {
            g2.b();
        }
        int i2 = this.G;
        for (int i3 = 0; i3 < i2; i3++) {
            this.D.d(cVar.b().get(i3));
            this.q -= cVar.getF17812b()[i3];
            cVar.getF17812b()[i3] = 0;
        }
        this.t++;
        BufferedSink bufferedSink2 = this.r;
        if (bufferedSink2 != null) {
            bufferedSink2.b(j);
            bufferedSink2.c(32);
            bufferedSink2.b(cVar.getJ());
            bufferedSink2.c(10);
        }
        this.s.remove(cVar.getJ());
        if (l()) {
            TaskQueue.a(this.B, this.C, 0L, 2, null);
        }
        return true;
    }

    private final synchronized void m() {
        if (!(!this.x)) {
            throw new IllegalStateException("cache is closed".toString());
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.w) {
            m();
            d();
            BufferedSink bufferedSink = this.r;
            j.a(bufferedSink);
            bufferedSink.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        b g2;
        if (this.w && !this.x) {
            Collection<c> collectionValues = this.s.values();
            j.b(collectionValues, "lruEntries.values");
            Object[] array = collectionValues.toArray(new c[0]);
            if (array != null) {
                for (c cVar : (c[]) array) {
                    if (cVar.getG() != null && (g2 = cVar.getG()) != null) {
                        g2.b();
                    }
                }
                d();
                BufferedSink bufferedSink = this.r;
                j.a(bufferedSink);
                bufferedSink.close();
                this.r = (BufferedSink) null;
                this.x = true;
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        this.x = true;
    }

    public final void d() throws IOException {
        while (this.q > this.m) {
            if (!n()) {
                return;
            }
        }
        this.y = false;
    }

    private final boolean n() throws IOException {
        for (c cVar : this.s.values()) {
            if (!cVar.getF()) {
                j.b(cVar, "toEvict");
                a(cVar);
                return true;
            }
        }
        return false;
    }

    public final void e() throws IOException {
        close();
        this.D.g(this.E);
    }

    private final void d(String str) {
        if (g.a(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }

    /* JADX INFO: renamed from: okhttp3.internal.b.d$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J\f\u0010\u000e\u001a\b\u0018\u00010\u000fR\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0002\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lokhttp3/internal/cache/DiskLruCache$Snapshot;", "Ljava/io/Closeable;", "key", BuildConfig.FLAVOR, "sequenceNumber", BuildConfig.FLAVOR, "sources", BuildConfig.FLAVOR, "Lokio/Source;", "lengths", BuildConfig.FLAVOR, "(Lokhttp3/internal/cache/DiskLruCache;Ljava/lang/String;JLjava/util/List;[J)V", "close", BuildConfig.FLAVOR, "edit", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "Lokhttp3/internal/cache/DiskLruCache;", "getLength", "index", BuildConfig.FLAVOR, "getSource", "okhttp"}, k = 1, mv = {1, 4, 0})
    public final class d implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DiskLruCache f17818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f17819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f17820c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<Source> f17821d;
        private final long[] e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(DiskLruCache diskLruCache, String str, long j, List<? extends Source> list, long[] jArr) {
            j.d(str, "key");
            j.d(list, "sources");
            j.d(jArr, "lengths");
            this.f17818a = diskLruCache;
            this.f17819b = str;
            this.f17820c = j;
            this.f17821d = list;
            this.e = jArr;
        }

        public final b a() throws IOException {
            return this.f17818a.a(this.f17819b, this.f17820c);
        }

        public final Source a(int i) {
            return this.f17821d.get(i);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Iterator<Source> it = this.f17821d.iterator();
            while (it.hasNext()) {
                okhttp3.internal.b.a(it.next());
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.b.d$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\r\u0010\u0011\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0002\u001a\u00060\u0003R\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lokhttp3/internal/cache/DiskLruCache$Editor;", BuildConfig.FLAVOR, "entry", "Lokhttp3/internal/cache/DiskLruCache$Entry;", "Lokhttp3/internal/cache/DiskLruCache;", "(Lokhttp3/internal/cache/DiskLruCache;Lokhttp3/internal/cache/DiskLruCache$Entry;)V", "done", BuildConfig.FLAVOR, "getEntry$okhttp", "()Lokhttp3/internal/cache/DiskLruCache$Entry;", "written", BuildConfig.FLAVOR, "getWritten$okhttp", "()[Z", "abort", BuildConfig.FLAVOR, "commit", "detach", "detach$okhttp", "newSink", "Lokio/Sink;", "index", BuildConfig.FLAVOR, "newSource", "Lokio/Source;", "okhttp"}, k = 1, mv = {1, 4, 0})
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DiskLruCache f17805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f17806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17807c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f17808d;

        /* JADX INFO: renamed from: okhttp3.internal.b.d$b$a */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/io/IOException;", "invoke", "okhttp3/internal/cache/DiskLruCache$Editor$newSink$1$1"}, k = 3, mv = {1, 4, 0})
        static final class a extends Lambda implements Function1<IOException, v> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f17810b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(int i) {
                super(1);
                this.f17810b = i;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ v a(IOException iOException) {
                a2(iOException);
                return v.f17480a;
            }

            /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
            public final void a2(IOException iOException) {
                j.d(iOException, "it");
                synchronized (b.this.f17805a) {
                    b.this.b();
                    v vVar = v.f17480a;
                }
            }
        }

        public b(DiskLruCache diskLruCache, c cVar) {
            j.d(cVar, "entry");
            this.f17805a = diskLruCache;
            this.f17808d = cVar;
            this.f17806b = cVar.getE() ? null : new boolean[diskLruCache.getG()];
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final c getF17808d() {
            return this.f17808d;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean[] getF17806b() {
            return this.f17806b;
        }

        public final void b() throws IOException {
            if (j.a(this.f17808d.getG(), this)) {
                if (this.f17805a.v) {
                    this.f17805a.a(this, false);
                } else {
                    this.f17808d.b(true);
                }
            }
        }

        public final Sink a(int i) {
            synchronized (this.f17805a) {
                if (!(!this.f17807c)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (!j.a(this.f17808d.getG(), this)) {
                    return p.a();
                }
                if (!this.f17808d.getE()) {
                    boolean[] zArr = this.f17806b;
                    j.a(zArr);
                    zArr[i] = true;
                }
                try {
                    return new FaultHidingSink(this.f17805a.getD().b(this.f17808d.c().get(i)), new a(i));
                } catch (FileNotFoundException unused) {
                    return p.a();
                }
            }
        }

        public final void c() throws IOException {
            synchronized (this.f17805a) {
                if (!(!this.f17807c)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (j.a(this.f17808d.getG(), this)) {
                    this.f17805a.a(this, true);
                }
                this.f17807c = true;
                v vVar = v.f17480a;
            }
        }

        public final void d() throws IOException {
            synchronized (this.f17805a) {
                if (!(!this.f17807c)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (j.a(this.f17808d.getG(), this)) {
                    this.f17805a.a(this, false);
                }
                this.f17807c = true;
                v vVar = v.f17480a;
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.b.d$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010.\u001a\u00020/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000301H\u0002J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u001aH\u0002J\u001b\u00105\u001a\u0002062\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000301H\u0000¢\u0006\u0002\b7J\u0013\u00108\u001a\b\u0018\u000109R\u00020\fH\u0000¢\u0006\u0002\b:J\u0015\u0010;\u001a\u0002062\u0006\u0010<\u001a\u00020=H\u0000¢\u0006\u0002\b>R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR \u0010\n\u001a\b\u0018\u00010\u000bR\u00020\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020 X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020&X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020 X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\"\"\u0004\b-\u0010$¨\u0006?"}, d2 = {"Lokhttp3/internal/cache/DiskLruCache$Entry;", BuildConfig.FLAVOR, "key", BuildConfig.FLAVOR, "(Lokhttp3/internal/cache/DiskLruCache;Ljava/lang/String;)V", "cleanFiles", BuildConfig.FLAVOR, "Ljava/io/File;", "getCleanFiles$okhttp", "()Ljava/util/List;", "currentEditor", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "Lokhttp3/internal/cache/DiskLruCache;", "getCurrentEditor$okhttp", "()Lokhttp3/internal/cache/DiskLruCache$Editor;", "setCurrentEditor$okhttp", "(Lokhttp3/internal/cache/DiskLruCache$Editor;)V", "dirtyFiles", "getDirtyFiles$okhttp", "getKey$okhttp", "()Ljava/lang/String;", "lengths", BuildConfig.FLAVOR, "getLengths$okhttp", "()[J", "lockingSourceCount", BuildConfig.FLAVOR, "getLockingSourceCount$okhttp", "()I", "setLockingSourceCount$okhttp", "(I)V", "readable", BuildConfig.FLAVOR, "getReadable$okhttp", "()Z", "setReadable$okhttp", "(Z)V", "sequenceNumber", BuildConfig.FLAVOR, "getSequenceNumber$okhttp", "()J", "setSequenceNumber$okhttp", "(J)V", "zombie", "getZombie$okhttp", "setZombie$okhttp", "invalidLengths", BuildConfig.FLAVOR, "strings", BuildConfig.FLAVOR, "newSource", "Lokio/Source;", "index", "setLengths", BuildConfig.FLAVOR, "setLengths$okhttp", "snapshot", "Lokhttp3/internal/cache/DiskLruCache$Snapshot;", "snapshot$okhttp", "writeLengths", "writer", "Lokio/BufferedSink;", "writeLengths$okhttp", "okhttp"}, k = 1, mv = {1, 4, 0})
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DiskLruCache f17811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f17812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<File> f17813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<File> f17814d;
        private boolean e;
        private boolean f;
        private b g;
        private int h;
        private long i;
        private final String j;

        public c(DiskLruCache diskLruCache, String str) {
            j.d(str, "key");
            this.f17811a = diskLruCache;
            this.j = str;
            this.f17812b = new long[diskLruCache.getG()];
            this.f17813c = new ArrayList();
            this.f17814d = new ArrayList();
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            int g = diskLruCache.getG();
            for (int i = 0; i < g; i++) {
                sb.append(i);
                this.f17813c.add(new File(diskLruCache.getE(), sb.toString()));
                sb.append(".tmp");
                this.f17814d.add(new File(diskLruCache.getE(), sb.toString()));
                sb.setLength(length);
            }
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getJ() {
            return this.j;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long[] getF17812b() {
            return this.f17812b;
        }

        public final List<File> b() {
            return this.f17813c;
        }

        public final List<File> c() {
            return this.f17814d;
        }

        public final void a(boolean z) {
            this.e = z;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getE() {
            return this.e;
        }

        public final void b(boolean z) {
            this.f = z;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getF() {
            return this.f;
        }

        public final void a(b bVar) {
            this.g = bVar;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final b getG() {
            return this.g;
        }

        public final void a(int i) {
            this.h = i;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getH() {
            return this.h;
        }

        public final void a(long j) {
            this.i = j;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final long getI() {
            return this.i;
        }

        public final void a(List<String> list) throws IOException {
            j.d(list, "strings");
            if (list.size() != this.f17811a.getG()) {
                b(list);
                throw new KotlinNothingValueException();
            }
            try {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    this.f17812b[i] = Long.parseLong(list.get(i));
                }
            } catch (NumberFormatException unused) {
                b(list);
                throw new KotlinNothingValueException();
            }
        }

        public final void a(BufferedSink bufferedSink) throws IOException {
            j.d(bufferedSink, "writer");
            for (long j : this.f17812b) {
                bufferedSink.c(32).k(j);
            }
        }

        private final Void b(List<String> list) throws IOException {
            throw new IOException("unexpected journal line: " + list);
        }

        public final d i() {
            DiskLruCache diskLruCache = this.f17811a;
            if (!okhttp3.internal.b.f || Thread.holdsLock(diskLruCache)) {
                if (!this.e) {
                    return null;
                }
                if (!this.f17811a.v && (this.g != null || this.f)) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                long[] jArr = (long[]) this.f17812b.clone();
                try {
                    int g = this.f17811a.getG();
                    for (int i = 0; i < g; i++) {
                        arrayList.add(b(i));
                    }
                    return new d(this.f17811a, this.j, this.i, arrayList, jArr);
                } catch (FileNotFoundException unused) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        okhttp3.internal.b.a((Source) it.next());
                    }
                    try {
                        this.f17811a.a(this);
                    } catch (IOException unused2) {
                    }
                    return null;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            j.b(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(diskLruCache);
            throw new AssertionError(sb.toString());
        }

        private final Source b(int i) throws FileNotFoundException {
            Source sourceA = this.f17811a.getD().a(this.f17813c.get(i));
            if (this.f17811a.v) {
                return sourceA;
            }
            this.h++;
            return new a(sourceA, sourceA);
        }

        /* JADX INFO: renamed from: okhttp3.internal.b.d$c$a */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0004\u001a\u00020\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"okhttp3/internal/cache/DiskLruCache$Entry$newSource$1", "Lokio/ForwardingSource;", "closed", BuildConfig.FLAVOR, "close", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
        public static final class a extends ForwardingSource {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Source f17816b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f17817c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Source source, Source source2) {
                super(source2);
                this.f17816b = source;
            }

            @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                super.close();
                if (this.f17817c) {
                    return;
                }
                this.f17817c = true;
                synchronized (c.this.f17811a) {
                    c.this.a(r1.getH() - 1);
                    if (c.this.getH() == 0 && c.this.getF()) {
                        c.this.f17811a.a(c.this);
                    }
                    v vVar = v.f17480a;
                }
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.b.d$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lokhttp3/internal/cache/DiskLruCache$Companion;", BuildConfig.FLAVOR, "()V", "ANY_SEQUENCE_NUMBER", BuildConfig.FLAVOR, "CLEAN", BuildConfig.FLAVOR, "DIRTY", "JOURNAL_FILE", "JOURNAL_FILE_BACKUP", "JOURNAL_FILE_TEMP", "LEGAL_KEY_PATTERN", "Lkotlin/text/Regex;", "MAGIC", "READ", "REMOVE", "VERSION_1", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final synchronized void b() throws IOException {
        if (okhttp3.internal.b.f && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            j.b(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        if (this.w) {
            return;
        }
        if (this.D.e(this.p)) {
            if (this.D.e(this.n)) {
                this.D.d(this.p);
            } else {
                this.D.a(this.p, this.n);
            }
        }
        this.v = okhttp3.internal.b.a(this.D, this.p);
        if (this.D.e(this.n)) {
            try {
                i();
                k();
                this.w = true;
                return;
            } catch (IOException e2) {
                Platform.f18119b.a().a("DiskLruCache " + this.E + " is corrupt: " + e2.getMessage() + ", removing", 5, e2);
                try {
                    e();
                    this.x = false;
                    c();
                    this.w = true;
                } catch (Throwable th) {
                    this.x = false;
                    throw th;
                }
            }
        }
        c();
        this.w = true;
    }
}
