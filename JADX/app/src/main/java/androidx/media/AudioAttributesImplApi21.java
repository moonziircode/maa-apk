package androidx.media;

import android.media.AudioAttributes;
import androidx.media.a;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21 implements androidx.media.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioAttributes f2763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2764b;

    AudioAttributesImplApi21() {
        this.f2764b = -1;
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes) {
        this(audioAttributes, -1);
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes, int i) {
        this.f2764b = -1;
        this.f2763a = audioAttributes;
        this.f2764b = i;
    }

    public int hashCode() {
        return this.f2763a.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f2763a.equals(((AudioAttributesImplApi21) obj).f2763a);
        }
        return false;
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f2763a;
    }

    static class a implements a.InterfaceC0070a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AudioAttributes.Builder f2765a = new AudioAttributes.Builder();

        a() {
        }

        @Override // androidx.media.a.InterfaceC0070a
        public androidx.media.a a() {
            return new AudioAttributesImplApi21(this.f2765a.build());
        }

        @Override // androidx.media.a.InterfaceC0070a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a(int i) {
            this.f2765a.setLegacyStreamType(i);
            return this;
        }
    }
}
