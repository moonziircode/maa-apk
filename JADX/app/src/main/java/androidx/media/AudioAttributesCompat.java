package androidx.media;

import android.media.AudioAttributes;
import android.os.Build;
import android.util.SparseIntArray;
import androidx.media.AudioAttributesImplApi21;
import androidx.media.AudioAttributesImplApi26;
import androidx.media.AudioAttributesImplBase;
import androidx.media.a;
import androidx.versionedparcelable.d;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompat implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f2758a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SparseIntArray f2759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f2760d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.media.a f2761b;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f2759c = sparseIntArray;
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
        f2760d = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};
    }

    AudioAttributesCompat() {
    }

    AudioAttributesCompat(androidx.media.a aVar) {
        this.f2761b = aVar;
    }

    public static AudioAttributesCompat a(Object obj) {
        if (f2758a) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return new AudioAttributesCompat(new AudioAttributesImplApi26((AudioAttributes) obj));
        }
        if (Build.VERSION.SDK_INT >= 21) {
            return new AudioAttributesCompat(new AudioAttributesImplApi21((AudioAttributes) obj));
        }
        return null;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a.InterfaceC0070a f2762a;

        public a() {
            if (AudioAttributesCompat.f2758a) {
                this.f2762a = new AudioAttributesImplBase.a();
                return;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                this.f2762a = new AudioAttributesImplApi26.a();
            } else if (Build.VERSION.SDK_INT >= 21) {
                this.f2762a = new AudioAttributesImplApi21.a();
            } else {
                this.f2762a = new AudioAttributesImplBase.a();
            }
        }

        public AudioAttributesCompat a() {
            return new AudioAttributesCompat(this.f2762a.a());
        }

        public a a(int i) {
            this.f2762a.a(i);
            return this;
        }
    }

    public int hashCode() {
        return this.f2761b.hashCode();
    }

    public String toString() {
        return this.f2761b.toString();
    }

    static String a(int i) {
        switch (i) {
            case 0:
                return "USAGE_UNKNOWN";
            case 1:
                return "USAGE_MEDIA";
            case 2:
                return "USAGE_VOICE_COMMUNICATION";
            case 3:
                return "USAGE_VOICE_COMMUNICATION_SIGNALLING";
            case 4:
                return "USAGE_ALARM";
            case 5:
                return "USAGE_NOTIFICATION";
            case 6:
                return "USAGE_NOTIFICATION_RINGTONE";
            case 7:
                return "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
            case 8:
                return "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
            case 9:
                return "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
            case 10:
                return "USAGE_NOTIFICATION_EVENT";
            case 11:
                return "USAGE_ASSISTANCE_ACCESSIBILITY";
            case 12:
                return "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
            case 13:
                return "USAGE_ASSISTANCE_SONIFICATION";
            case 14:
                return "USAGE_GAME";
            case 15:
            default:
                return "unknown usage " + i;
            case 16:
                return "USAGE_ASSISTANT";
        }
    }

    static int a(boolean z, int i, int i2) {
        if ((i & 1) == 1) {
            return z ? 1 : 7;
        }
        if ((i & 4) == 4) {
            return z ? 0 : 6;
        }
        switch (i2) {
            case 0:
            case 1:
            case 12:
            case 14:
            case 16:
                return 3;
            case 2:
                return 0;
            case 3:
                return z ? 0 : 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            case 11:
                return 10;
            case 13:
                return 1;
            case 15:
            default:
                if (!z) {
                    return 3;
                }
                throw new IllegalArgumentException("Unknown usage value " + i2 + " in audio attributes");
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        androidx.media.a aVar = this.f2761b;
        if (aVar == null) {
            return audioAttributesCompat.f2761b == null;
        }
        return aVar.equals(audioAttributesCompat.f2761b);
    }
}
