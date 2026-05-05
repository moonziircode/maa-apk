package androidx.l.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import com.google.crypto.tink.Aead;
import com.google.crypto.tink.DeterministicAead;
import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.KeysetHandle;
import com.google.crypto.tink.aead.AeadConfig;
import com.google.crypto.tink.aead.AesGcmKeyManager;
import com.google.crypto.tink.daead.AesSivKeyManager;
import com.google.crypto.tink.daead.DeterministicAeadConfig;
import com.google.crypto.tink.integration.android.AndroidKeysetManager;
import com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient;
import com.google.crypto.tink.subtle.Base64;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class a implements SharedPreferences {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SharedPreferences f2604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final List<SharedPreferences.OnSharedPreferenceChangeListener> f2605b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f2606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f2607d;
    final Aead e;
    final DeterministicAead f;

    a(String str, String str2, SharedPreferences sharedPreferences, Aead aead, DeterministicAead deterministicAead) {
        this.f2606c = str;
        this.f2604a = sharedPreferences;
        this.f2607d = str2;
        this.e = aead;
        this.f = deterministicAead;
    }

    public static SharedPreferences a(Context context, String str, androidx.l.a.b bVar, c cVar, d dVar) throws GeneralSecurityException, IOException {
        return a(str, bVar.b(), context, cVar, dVar);
    }

    @Deprecated
    public static SharedPreferences a(String str, String str2, Context context, c cVar, d dVar) throws GeneralSecurityException, IOException {
        DeterministicAeadConfig.register();
        AeadConfig.register();
        Context applicationContext = context.getApplicationContext();
        KeysetHandle keysetHandle = new AndroidKeysetManager.Builder().withKeyTemplate(cVar.a()).withSharedPref(applicationContext, "__androidx_security_crypto_encrypted_prefs_key_keyset__", str).withMasterKeyUri(AndroidKeystoreKmsClient.PREFIX + str2).build().getKeysetHandle();
        KeysetHandle keysetHandle2 = new AndroidKeysetManager.Builder().withKeyTemplate(dVar.a()).withSharedPref(applicationContext, "__androidx_security_crypto_encrypted_prefs_value_keyset__", str).withMasterKeyUri(AndroidKeystoreKmsClient.PREFIX + str2).build().getKeysetHandle();
        return new a(str, str2, applicationContext.getSharedPreferences(str, 0), (Aead) keysetHandle2.getPrimitive(Aead.class), (DeterministicAead) keysetHandle.getPrimitive(DeterministicAead.class));
    }

    public enum c {
        AES256_SIV(AesSivKeyManager.aes256SivTemplate());


        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final KeyTemplate f2619b;

        c(KeyTemplate keyTemplate) {
            this.f2619b = keyTemplate;
        }

        KeyTemplate a() {
            return this.f2619b;
        }
    }

    public enum d {
        AES256_GCM(AesGcmKeyManager.aes256GcmTemplate());


        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final KeyTemplate f2622b;

        d(KeyTemplate keyTemplate) {
            this.f2622b = keyTemplate;
        }

        KeyTemplate a() {
            return this.f2622b;
        }
    }

    /* JADX INFO: renamed from: androidx.l.a.a$a, reason: collision with other inner class name */
    private static final class SharedPreferencesEditorC0064a implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f2609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SharedPreferences.Editor f2610b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private AtomicBoolean f2612d = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<String> f2611c = new CopyOnWriteArrayList();

        SharedPreferencesEditorC0064a(a aVar, SharedPreferences.Editor editor) {
            this.f2609a = aVar;
            this.f2610b = editor;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            if (str2 == null) {
                str2 = "__NULL__";
            }
            byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
            int length = bytes.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 8);
            byteBufferAllocate.putInt(b.STRING.a());
            byteBufferAllocate.putInt(length);
            byteBufferAllocate.put(bytes);
            a(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            if (set == null) {
                set = new androidx.b.b<>();
                set.add("__NULL__");
            }
            ArrayList<byte[]> arrayList = new ArrayList(set.size());
            int size = set.size() * 4;
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                byte[] bytes = it.next().getBytes(StandardCharsets.UTF_8);
                arrayList.add(bytes);
                size += bytes.length;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size + 4);
            byteBufferAllocate.putInt(b.STRING_SET.a());
            for (byte[] bArr : arrayList) {
                byteBufferAllocate.putInt(bArr.length);
                byteBufferAllocate.put(bArr);
            }
            a(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(b.INT.a());
            byteBufferAllocate.putInt(i);
            a(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
            byteBufferAllocate.putInt(b.LONG.a());
            byteBufferAllocate.putLong(j);
            a(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(b.FLOAT.a());
            byteBufferAllocate.putFloat(f);
            a(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
            byteBufferAllocate.putInt(b.BOOLEAN.a());
            byteBufferAllocate.put(z ? (byte) 1 : (byte) 0);
            a(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            if (this.f2609a.c(str)) {
                throw new SecurityException(str + " is a reserved key for the encryption keyset.");
            }
            this.f2610b.remove(this.f2609a.a(str));
            this.f2611c.remove(str);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            this.f2612d.set(true);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            a();
            try {
                return this.f2610b.commit();
            } finally {
                b();
                this.f2611c.clear();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            a();
            this.f2610b.apply();
            b();
            this.f2611c.clear();
        }

        private void a() {
            if (this.f2612d.getAndSet(false)) {
                for (String str : this.f2609a.getAll().keySet()) {
                    if (!this.f2611c.contains(str) && !this.f2609a.c(str)) {
                        this.f2610b.remove(this.f2609a.a(str));
                    }
                }
            }
        }

        private void a(String str, byte[] bArr) {
            if (this.f2609a.c(str)) {
                throw new SecurityException(str + " is a reserved key for the encryption keyset.");
            }
            this.f2611c.add(str);
            if (str == null) {
                str = "__NULL__";
            }
            try {
                Pair<String, String> pairA = this.f2609a.a(str, bArr);
                this.f2610b.putString((String) pairA.first, (String) pairA.second);
            } catch (GeneralSecurityException e) {
                throw new SecurityException("Could not encrypt data: " + e.getMessage(), e);
            }
        }

        private void b() {
            for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : this.f2609a.f2605b) {
                Iterator<String> it = this.f2611c.iterator();
                while (it.hasNext()) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(this.f2609a, it.next());
                }
            }
        }
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : this.f2604a.getAll().entrySet()) {
            if (!c(entry.getKey())) {
                String strB = b(entry.getKey());
                map.put(strB, d(strB));
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        Object objD = d(str);
        return (objD == null || !(objD instanceof String)) ? str2 : (String) objD;
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        Set<String> bVar;
        Object objD = d(str);
        if (objD instanceof Set) {
            bVar = (Set) objD;
        } else {
            bVar = new androidx.b.b<>();
        }
        return bVar.size() > 0 ? bVar : set;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        Object objD = d(str);
        return (objD == null || !(objD instanceof Integer)) ? i : ((Integer) objD).intValue();
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        Object objD = d(str);
        return (objD == null || !(objD instanceof Long)) ? j : ((Long) objD).longValue();
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        Object objD = d(str);
        return (objD == null || !(objD instanceof Float)) ? f : ((Float) objD).floatValue();
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        Object objD = d(str);
        return (objD == null || !(objD instanceof Boolean)) ? z : ((Boolean) objD).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        if (c(str)) {
            throw new SecurityException(str + " is a reserved key for the encryption keyset.");
        }
        return this.f2604a.contains(a(str));
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new SharedPreferencesEditorC0064a(this, this.f2604a.edit());
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f2605b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f2605b.remove(onSharedPreferenceChangeListener);
    }

    private enum b {
        STRING(0),
        STRING_SET(1),
        INT(2),
        LONG(3),
        FLOAT(4),
        BOOLEAN(5);

        private final int g;

        b(int i) {
            this.g = i;
        }

        public int a() {
            return this.g;
        }

        public static b a(int i) {
            if (i == 0) {
                return STRING;
            }
            if (i == 1) {
                return STRING_SET;
            }
            if (i == 2) {
                return INT;
            }
            if (i == 3) {
                return LONG;
            }
            if (i == 4) {
                return FLOAT;
            }
            if (i != 5) {
                return null;
            }
            return BOOLEAN;
        }
    }

    private Object d(String str) {
        if (c(str)) {
            throw new SecurityException(str + " is a reserved key for the encryption keyset.");
        }
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String strA = a(str);
            String string = this.f2604a.getString(strA, null);
            if (string == null) {
                return null;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.e.decrypt(Base64.decode(string, 0), strA.getBytes(StandardCharsets.UTF_8)));
            byteBufferWrap.position(0);
            switch (AnonymousClass1.f2608a[b.a(byteBufferWrap.getInt()).ordinal()]) {
                case 1:
                    int i = byteBufferWrap.getInt();
                    ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                    byteBufferWrap.limit(i);
                    String string2 = StandardCharsets.UTF_8.decode(byteBufferSlice).toString();
                    if (string2.equals("__NULL__")) {
                        return null;
                    }
                    return string2;
                case 2:
                    return Integer.valueOf(byteBufferWrap.getInt());
                case 3:
                    return Long.valueOf(byteBufferWrap.getLong());
                case 4:
                    return Float.valueOf(byteBufferWrap.getFloat());
                case 5:
                    return Boolean.valueOf(byteBufferWrap.get() != 0);
                case 6:
                    androidx.b.b bVar = new androidx.b.b();
                    while (byteBufferWrap.hasRemaining()) {
                        int i2 = byteBufferWrap.getInt();
                        ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                        byteBufferSlice2.limit(i2);
                        byteBufferWrap.position(byteBufferWrap.position() + i2);
                        bVar.add(StandardCharsets.UTF_8.decode(byteBufferSlice2).toString());
                    }
                    if (bVar.size() == 1 && "__NULL__".equals(bVar.b(0))) {
                        return null;
                    }
                    return bVar;
                default:
                    return null;
            }
        } catch (GeneralSecurityException e) {
            throw new SecurityException("Could not decrypt value. " + e.getMessage(), e);
        }
    }

    /* JADX INFO: renamed from: androidx.l.a.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2608a;

        static {
            int[] iArr = new int[b.values().length];
            f2608a = iArr;
            try {
                iArr[b.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2608a[b.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2608a[b.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2608a[b.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2608a[b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2608a[b.STRING_SET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    String a(String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            return Base64.encode(this.f.encryptDeterministically(str.getBytes(StandardCharsets.UTF_8), this.f2606c.getBytes()));
        } catch (GeneralSecurityException e) {
            throw new SecurityException("Could not encrypt key. " + e.getMessage(), e);
        }
    }

    String b(String str) {
        try {
            String str2 = new String(this.f.decryptDeterministically(Base64.decode(str, 0), this.f2606c.getBytes()), StandardCharsets.UTF_8);
            if (str2.equals("__NULL__")) {
                return null;
            }
            return str2;
        } catch (GeneralSecurityException e) {
            throw new SecurityException("Could not decrypt key. " + e.getMessage(), e);
        }
    }

    boolean c(String str) {
        return "__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) || "__androidx_security_crypto_encrypted_prefs_value_keyset__".equals(str);
    }

    Pair<String, String> a(String str, byte[] bArr) throws GeneralSecurityException {
        String strA = a(str);
        return new Pair<>(strA, Base64.encode(this.e.encrypt(bArr, strA.getBytes(StandardCharsets.UTF_8))));
    }
}
