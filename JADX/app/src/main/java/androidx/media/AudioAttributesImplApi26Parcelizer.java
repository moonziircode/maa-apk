package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.b;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(b bVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f2763a = (AudioAttributes) bVar.b(audioAttributesImplApi26.f2763a, 1);
        audioAttributesImplApi26.f2764b = bVar.b(audioAttributesImplApi26.f2764b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, b bVar) {
        bVar.a(false, false);
        bVar.a(audioAttributesImplApi26.f2763a, 1);
        bVar.a(audioAttributesImplApi26.f2764b, 2);
    }
}
