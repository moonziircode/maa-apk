package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.b;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(b bVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f2763a = (AudioAttributes) bVar.b(audioAttributesImplApi21.f2763a, 1);
        audioAttributesImplApi21.f2764b = bVar.b(audioAttributesImplApi21.f2764b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, b bVar) {
        bVar.a(false, false);
        bVar.a(audioAttributesImplApi21.f2763a, 1);
        bVar.a(audioAttributesImplApi21.f2764b, 2);
    }
}
