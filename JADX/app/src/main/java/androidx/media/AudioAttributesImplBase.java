package androidx.media;

import androidx.media.a;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBase implements androidx.media.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2769d;

    AudioAttributesImplBase() {
        this.f2766a = 0;
        this.f2767b = 0;
        this.f2768c = 0;
        this.f2769d = -1;
    }

    AudioAttributesImplBase(int i, int i2, int i3, int i4) {
        this.f2766a = 0;
        this.f2767b = 0;
        this.f2768c = 0;
        this.f2769d = -1;
        this.f2767b = i;
        this.f2768c = i2;
        this.f2766a = i3;
        this.f2769d = i4;
    }

    public int a() {
        int i = this.f2769d;
        return i != -1 ? i : AudioAttributesCompat.a(false, this.f2768c, this.f2766a);
    }

    public int b() {
        return this.f2767b;
    }

    public int c() {
        return this.f2766a;
    }

    public int d() {
        int i = this.f2768c;
        int iA = a();
        if (iA == 6) {
            i |= 4;
        } else if (iA == 7) {
            i |= 1;
        }
        return i & 273;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2767b), Integer.valueOf(this.f2768c), Integer.valueOf(this.f2766a), Integer.valueOf(this.f2769d)});
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f2767b == audioAttributesImplBase.b() && this.f2768c == audioAttributesImplBase.d() && this.f2766a == audioAttributesImplBase.c() && this.f2769d == audioAttributesImplBase.f2769d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f2769d != -1) {
            sb.append(" stream=");
            sb.append(this.f2769d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.a(this.f2766a));
        sb.append(" content=");
        sb.append(this.f2767b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f2768c).toUpperCase());
        return sb.toString();
    }

    static class a implements a.InterfaceC0070a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f2770a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2771b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f2772c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f2773d = -1;

        a() {
        }

        @Override // androidx.media.a.InterfaceC0070a
        public androidx.media.a a() {
            return new AudioAttributesImplBase(this.f2771b, this.f2772c, this.f2770a, this.f2773d);
        }

        @Override // androidx.media.a.InterfaceC0070a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a(int i) {
            if (i == 10) {
                throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
            }
            this.f2773d = i;
            return this;
        }
    }
}
