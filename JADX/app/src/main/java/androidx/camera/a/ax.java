package androidx.camera.a;

import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Size;
import android.view.Surface;
import androidx.camera.a.a.af;
import androidx.camera.a.a.av;
import androidx.camera.a.a.bc;
import androidx.camera.a.a.bd;
import androidx.camera.a.a.be;
import androidx.camera.a.a.y;
import java.io.IOException;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class ax extends av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f1170a = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f1171d = {8, 6, 5, 4};
    private static final short[] e = {2, 3, 4};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    MediaCodec f1172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Surface f1173c;
    private final AtomicBoolean f;
    private final AtomicBoolean g;
    private HandlerThread h;
    private Handler i;
    private HandlerThread j;
    private Handler k;
    private MediaCodec l;
    private com.google.a.a.a.a<Void> m;
    private int n;
    private int o;
    private AudioRecord p;
    private int q;
    private boolean r;
    private int s;
    private int t;
    private int u;
    private androidx.camera.a.a.z v;

    private static MediaFormat a(be beVar, Size size) {
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", size.getWidth(), size.getHeight());
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("bitrate", beVar.e());
        mediaFormatCreateVideoFormat.setInteger("frame-rate", beVar.b());
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", beVar.f());
        return mediaFormatCreateVideoFormat;
    }

    @Override // androidx.camera.a.av
    public bc<?> a(boolean z, bd bdVar) {
        androidx.camera.a.a.y yVarA = bdVar.a(bd.a.VIDEO_CAPTURE);
        if (z) {
            yVarA = y.CC.a(yVarA, f1170a.a());
        }
        if (yVarA == null) {
            return null;
        }
        return a(yVarA).d();
    }

    @Override // androidx.camera.a.av
    public void e() {
        this.h = new HandlerThread("CameraX-video encoding thread");
        this.j = new HandlerThread("CameraX-audio encoding thread");
        this.h.start();
        this.i = new Handler(this.h.getLooper());
        this.j.start();
        this.k = new Handler(this.j.getLooper());
    }

    @Override // androidx.camera.a.av
    protected Size a(Size size) {
        if (this.f1173c != null) {
            this.f1172b.stop();
            this.f1172b.release();
            this.l.stop();
            this.l.release();
            a(false);
        }
        try {
            this.f1172b = MediaCodec.createEncoderByType("video/avc");
            this.l = MediaCodec.createEncoderByType("audio/mp4a-latm");
            a(n(), size);
            return size;
        } catch (IOException e2) {
            throw new IllegalStateException("Unable to create MediaCodec due to: " + e2.getCause());
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void y() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            androidx.camera.a.a.a.a.a.a().execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$ax$1GcQI26g4v_vh5MlZsd-AKOBpW8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.y();
                }
            });
            return;
        }
        ai.b("VideoCapture", "stopRecording");
        j();
        if (this.g.get() || !this.r) {
            return;
        }
        this.f.set(true);
    }

    @Override // androidx.camera.a.av
    public void d() {
        y();
        com.google.a.a.a.a<Void> aVar = this.m;
        if (aVar != null) {
            aVar.a(new Runnable() { // from class: androidx.camera.a.-$$Lambda$ax$Y6nC7tMALgRMH-ZWw4q2kGj2Q64
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.x();
                }
            }, androidx.camera.a.a.a.a.a.a());
        } else {
            x();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void x() {
        this.h.quitSafely();
        this.j.quitSafely();
        MediaCodec mediaCodec = this.l;
        if (mediaCodec != null) {
            mediaCodec.release();
            this.l = null;
        }
        AudioRecord audioRecord = this.p;
        if (audioRecord != null) {
            audioRecord.release();
            this.p = null;
        }
        if (this.f1173c != null) {
            a(true);
        }
    }

    @Override // androidx.camera.a.av
    public bc.a<?, ?, ?> a(androidx.camera.a.a.y yVar) {
        return a.a(yVar);
    }

    @Override // androidx.camera.a.av
    public void f() {
        y();
    }

    private void a(final boolean z) {
        androidx.camera.a.a.z zVar = this.v;
        if (zVar == null) {
            return;
        }
        final MediaCodec mediaCodec = this.f1172b;
        zVar.f();
        this.v.d().a(new Runnable() { // from class: androidx.camera.a.-$$Lambda$ax$6-tzQhetYo-sRGp-PXHXXc8Itzw
            @Override // java.lang.Runnable
            public final void run() {
                ax.a(z, mediaCodec);
            }
        }, androidx.camera.a.a.a.a.a.a());
        if (z) {
            this.f1172b = null;
        }
        this.f1173c = null;
        this.v = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(boolean z, MediaCodec mediaCodec) {
        if (!z || mediaCodec == null) {
            return;
        }
        mediaCodec.release();
    }

    void a(final String str, final Size size) {
        be beVar = (be) p();
        this.f1172b.reset();
        this.f1172b.configure(a(beVar, size), (Surface) null, (MediaCrypto) null, 1);
        if (this.f1173c != null) {
            a(false);
        }
        final Surface surfaceCreateInputSurface = this.f1172b.createInputSurface();
        this.f1173c = surfaceCreateInputSurface;
        av.b bVarA = av.b.a((bc<?>) beVar);
        androidx.camera.a.a.z zVar = this.v;
        if (zVar != null) {
            zVar.f();
        }
        androidx.camera.a.a.ai aiVar = new androidx.camera.a.a.ai(this.f1173c);
        this.v = aiVar;
        com.google.a.a.a.a<Void> aVarD = aiVar.d();
        Objects.requireNonNull(surfaceCreateInputSurface);
        aVarD.a(new Runnable() { // from class: androidx.camera.a.-$$Lambda$PL53KcydsIe6GhkDkql7rLdOZhc
            @Override // java.lang.Runnable
            public final void run() {
                surfaceCreateInputSurface.release();
            }
        }, androidx.camera.a.a.a.a.a.a());
        bVarA.a(this.v);
        bVarA.a(new av.c() { // from class: androidx.camera.a.ax.1
            @Override // androidx.camera.a.a.av.c
            public void onError(androidx.camera.a.a.av avVar, av.e eVar) {
                if (ax.this.a(str)) {
                    ax.this.a(str, size);
                    ax.this.l();
                }
            }
        });
        a(bVarA.b());
        a(size, str);
        this.l.reset();
        this.l.configure(w(), (Surface) null, (MediaCrypto) null, 1);
        AudioRecord audioRecord = this.p;
        if (audioRecord != null) {
            audioRecord.release();
        }
        AudioRecord audioRecordA = a(beVar);
        this.p = audioRecordA;
        if (audioRecordA == null) {
            ai.d("VideoCapture", "AudioRecord object cannot initialized correctly!");
        }
        this.n = -1;
        this.o = -1;
        this.r = false;
    }

    private MediaFormat w() {
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", this.t, this.s);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        mediaFormatCreateAudioFormat.setInteger("bitrate", this.u);
        return mediaFormatCreateAudioFormat;
    }

    private AudioRecord a(be beVar) {
        for (short s : e) {
            int i = this.s == 1 ? 16 : 12;
            int iL = beVar.l();
            try {
                int minBufferSize = AudioRecord.getMinBufferSize(this.t, i, s);
                if (minBufferSize <= 0) {
                    minBufferSize = beVar.m();
                }
                int i2 = minBufferSize;
                AudioRecord audioRecord = new AudioRecord(iL, this.t, i, s, i2 * 2);
                if (audioRecord.getState() == 1) {
                    this.q = i2;
                    ai.b("VideoCapture", "source: " + iL + " audioSampleRate: " + this.t + " channelConfig: " + i + " audioFormat: " + ((int) s) + " bufferSize: " + i2);
                    return audioRecord;
                }
                continue;
            } catch (Exception e2) {
                ai.d("VideoCapture", "Exception, keep trying.", e2);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        r7.s = r4.audioChannels;
        r7.t = r4.audioSampleRate;
        r7.u = r4.audioBitRate;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0037, code lost:
    
        r0 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(android.util.Size r8, java.lang.String r9) {
        /*
            r7 = this;
            r0 = 0
            int[] r1 = androidx.camera.a.ax.f1171d     // Catch: java.lang.NumberFormatException -> L3d
            int r2 = r1.length     // Catch: java.lang.NumberFormatException -> L3d
            r3 = 0
        L5:
            if (r3 >= r2) goto L44
            r4 = r1[r3]     // Catch: java.lang.NumberFormatException -> L3d
            int r5 = java.lang.Integer.parseInt(r9)     // Catch: java.lang.NumberFormatException -> L3d
            boolean r5 = android.media.CamcorderProfile.hasProfile(r5, r4)     // Catch: java.lang.NumberFormatException -> L3d
            if (r5 == 0) goto L3a
            int r5 = java.lang.Integer.parseInt(r9)     // Catch: java.lang.NumberFormatException -> L3d
            android.media.CamcorderProfile r4 = android.media.CamcorderProfile.get(r5, r4)     // Catch: java.lang.NumberFormatException -> L3d
            int r5 = r8.getWidth()     // Catch: java.lang.NumberFormatException -> L3d
            int r6 = r4.videoFrameWidth     // Catch: java.lang.NumberFormatException -> L3d
            if (r5 != r6) goto L3a
            int r5 = r8.getHeight()     // Catch: java.lang.NumberFormatException -> L3d
            int r6 = r4.videoFrameHeight     // Catch: java.lang.NumberFormatException -> L3d
            if (r5 != r6) goto L3a
            int r8 = r4.audioChannels     // Catch: java.lang.NumberFormatException -> L3d
            r7.s = r8     // Catch: java.lang.NumberFormatException -> L3d
            int r8 = r4.audioSampleRate     // Catch: java.lang.NumberFormatException -> L3d
            r7.t = r8     // Catch: java.lang.NumberFormatException -> L3d
            int r8 = r4.audioBitRate     // Catch: java.lang.NumberFormatException -> L3d
            r7.u = r8     // Catch: java.lang.NumberFormatException -> L3d
            r8 = 1
            r0 = 1
            goto L44
        L3a:
            int r3 = r3 + 1
            goto L5
        L3d:
            java.lang.String r8 = "VideoCapture"
            java.lang.String r9 = "The camera Id is not an integer because the camera may be a removable device. Use the default values for the audio related settings."
            androidx.camera.a.ai.b(r8, r9)
        L44:
            if (r0 != 0) goto L5e
            androidx.camera.a.a.bc r8 = r7.p()
            androidx.camera.a.a.be r8 = (androidx.camera.a.a.be) r8
            int r9 = r8.k()
            r7.s = r9
            int r9 = r8.j()
            r7.t = r9
            int r8 = r8.g()
            r7.u = r8
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.a.ax.a(android.util.Size, java.lang.String):void");
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Size f1178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final be f1179b;

        static {
            Size size = new Size(1920, 1080);
            f1178a = size;
            f1179b = new a().a(30).b(8388608).c(1).e(64000).f(8000).g(1).h(1).i(1024).b(size).l(3).j(1).d();
        }

        public be a() {
            return f1179b;
        }
    }

    public static final class a implements af.a<a>, bc.a<ax, be, a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.camera.a.a.an f1177a;

        public a() {
            this(androidx.camera.a.a.an.a());
        }

        private a(androidx.camera.a.a.an anVar) {
            this.f1177a = anVar;
            Class cls = (Class) anVar.a(androidx.camera.a.b.f.q, (Object) null);
            if (cls != null && !cls.equals(ax.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            a(ax.class);
        }

        static a a(androidx.camera.a.a.y yVar) {
            return new a(androidx.camera.a.a.an.a(yVar));
        }

        @Override // androidx.camera.a.r
        public androidx.camera.a.a.am a() {
            return this.f1177a;
        }

        @Override // androidx.camera.a.a.bc.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public be d() {
            return new be(androidx.camera.a.a.aq.b(this.f1177a));
        }

        public a a(int i) {
            a().b(be.f1014a, Integer.valueOf(i));
            return this;
        }

        public a b(int i) {
            a().b(be.f1015b, Integer.valueOf(i));
            return this;
        }

        public a c(int i) {
            a().b(be.f1016c, Integer.valueOf(i));
            return this;
        }

        public a e(int i) {
            a().b(be.f1017d, Integer.valueOf(i));
            return this;
        }

        public a f(int i) {
            a().b(be.e, Integer.valueOf(i));
            return this;
        }

        public a g(int i) {
            a().b(be.f, Integer.valueOf(i));
            return this;
        }

        public a h(int i) {
            a().b(be.g, Integer.valueOf(i));
            return this;
        }

        public a i(int i) {
            a().b(be.h, Integer.valueOf(i));
            return this;
        }

        public a a(Class<ax> cls) {
            a().b(androidx.camera.a.b.f.q, cls);
            if (a().a(androidx.camera.a.b.f.a_, (Object) null) == null) {
                a(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public a a(String str) {
            a().b(androidx.camera.a.b.f.a_, str);
            return this;
        }

        public a j(int i) {
            a().b(androidx.camera.a.a.af.h_, Integer.valueOf(i));
            return this;
        }

        @Override // androidx.camera.a.a.af.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public a d(int i) {
            a().b(androidx.camera.a.a.af.i_, Integer.valueOf(i));
            return this;
        }

        @Override // androidx.camera.a.a.af.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a d(Size size) {
            a().b(androidx.camera.a.a.af.j_, size);
            return this;
        }

        public a b(Size size) {
            a().b(androidx.camera.a.a.af.k_, size);
            return this;
        }

        public a l(int i) {
            a().b(bc.f_, Integer.valueOf(i));
            return this;
        }
    }
}
