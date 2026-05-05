package androidx.media;

import androidx.versionedparcelable.b;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(b bVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f2766a = bVar.b(audioAttributesImplBase.f2766a, 1);
        audioAttributesImplBase.f2767b = bVar.b(audioAttributesImplBase.f2767b, 2);
        audioAttributesImplBase.f2768c = bVar.b(audioAttributesImplBase.f2768c, 3);
        audioAttributesImplBase.f2769d = bVar.b(audioAttributesImplBase.f2769d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, b bVar) {
        bVar.a(false, false);
        bVar.a(audioAttributesImplBase.f2766a, 1);
        bVar.a(audioAttributesImplBase.f2767b, 2);
        bVar.a(audioAttributesImplBase.f2768c, 3);
        bVar.a(audioAttributesImplBase.f2769d, 4);
    }
}
