package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzrb;
import com.google.android.libraries.places.internal.zzrb.zzb;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzrb<MessageType extends zzrb<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzpu<MessageType, BuilderType> {
    private static Map<Object, zzrb<?, ?>> zzd = new ConcurrentHashMap();
    protected zztu zzb = zztu.zza();
    private int zzc = -1;

    public static class zza<T extends zzrb<T, ?>> extends zzpw<T> {
        private final T zza;

        public zza(T t) {
            this.zza = t;
        }
    }

    public enum zzc {
        public static final int zza = 1;
        public static final int zzb = 2;
        public static final int zzc = 3;
        public static final int zzd = 4;
        public static final int zze = 5;
        public static final int zzf = 6;
        public static final int zzg = 7;
        public static final int zzh = 1;
        public static final int zzi = 2;
        public static final int zzj = 1;
        public static final int zzk = 2;
        private static final /* synthetic */ int[] zzl = {1, 2, 3, 4, 5, 6, 7};
        private static final /* synthetic */ int[] zzm = {1, 2};
        private static final /* synthetic */ int[] zzn = {1, 2};

        public static int[] zza() {
            return (int[]) zzl.clone();
        }
    }

    public static abstract class zzd<MessageType extends zzd<MessageType, BuilderType>, BuilderType> extends zzrb<MessageType, BuilderType> implements zzso {
        protected zzqw<Object> zzc = zzqw.zza();
    }

    protected abstract Object zza(int i, Object obj, Object obj2);

    public String toString() {
        return zzsn.zza(this, super.toString());
    }

    public int hashCode() {
        if (this.zza != 0) {
            return this.zza;
        }
        this.zza = zzsy.zza().zza(this).zza(this);
        return this.zza;
    }

    public static abstract class zzb<MessageType extends zzrb<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzpt<MessageType, BuilderType> {
        protected MessageType zza;
        private final MessageType zzb;
        private boolean zzc = false;

        protected zzb(MessageType messagetype) {
            this.zzb = messagetype;
            this.zza = (MessageType) messagetype.zza(zzc.zzd, null, null);
        }

        protected final void zzb() {
            if (this.zzc) {
                MessageType messagetype = (MessageType) this.zza.zza(zzc.zzd, null, null);
                zza(messagetype, this.zza);
                this.zza = messagetype;
                this.zzc = false;
            }
        }

        @Override // com.google.android.libraries.places.internal.zzso
        public final boolean zzg() {
            return zzrb.zza(this.zza, false);
        }

        @Override // com.google.android.libraries.places.internal.zzsl
        /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
        public MessageType zze() {
            if (this.zzc) {
                return this.zza;
            }
            MessageType messagetype = this.zza;
            zzsy.zza().zza(messagetype).zzb(messagetype);
            this.zzc = true;
            return this.zza;
        }

        @Override // com.google.android.libraries.places.internal.zzsl
        /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
        public final MessageType zzf() {
            MessageType messagetype = (MessageType) zze();
            if (messagetype.zzg()) {
                return messagetype;
            }
            throw new zzts(messagetype);
        }

        @Override // com.google.android.libraries.places.internal.zzpt
        public final BuilderType zza(MessageType messagetype) {
            zzb();
            zza(this.zza, messagetype);
            return this;
        }

        private static void zza(MessageType messagetype, MessageType messagetype2) {
            zzsy.zza().zza(messagetype).zzb(messagetype, messagetype2);
        }

        @Override // com.google.android.libraries.places.internal.zzpt
        /* JADX INFO: renamed from: zza */
        public final /* synthetic */ zzpt clone() {
            return (zzb) clone();
        }

        @Override // com.google.android.libraries.places.internal.zzso
        public final /* synthetic */ zzsm zzm() {
            return this.zzb;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.libraries.places.internal.zzpt
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            zzb zzbVar = (zzb) this.zzb.zza(zzc.zze, null, null);
            zzbVar.zza((zzrb) zze());
            return zzbVar;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (((zzrb) zza(zzc.zzf, (Object) null, (Object) null)).getClass().isInstance(obj)) {
            return zzsy.zza().zza(this).zza(this, (zzrb) obj);
        }
        return false;
    }

    protected final <MessageType extends zzrb<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> BuilderType zzf() {
        return (BuilderType) zza(zzc.zze, (Object) null, (Object) null);
    }

    @Override // com.google.android.libraries.places.internal.zzso
    public final boolean zzg() {
        Boolean bool = Boolean.TRUE;
        return zza(this, true);
    }

    @Override // com.google.android.libraries.places.internal.zzpu
    final int zze() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzpu
    final void zza(int i) {
        this.zzc = i;
    }

    @Override // com.google.android.libraries.places.internal.zzsm
    public final void zza(zzqn zzqnVar) throws IOException {
        zzsy.zza().zza(this).zza(this, zzqq.zza(zzqnVar));
    }

    @Override // com.google.android.libraries.places.internal.zzsm
    public final int zzh() {
        if (this.zzc == -1) {
            this.zzc = zzsy.zza().zza(this).zzd(this);
        }
        return this.zzc;
    }

    static <T extends zzrb<?, ?>> T zza(Class<T> cls) {
        zzrb<?, ?> zzrbVar = zzd.get(cls);
        if (zzrbVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzrbVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzrbVar == null) {
            zzrbVar = (T) ((zzrb) zztx.zza(cls)).zza(zzc.zzf, (Object) null, (Object) null);
            if (zzrbVar == null) {
                throw new IllegalStateException();
            }
            zzd.put(cls, zzrbVar);
        }
        return (T) zzrbVar;
    }

    protected static <T extends zzrb<?, ?>> void zza(Class<T> cls, T t) {
        zzd.put(cls, t);
    }

    protected static Object zza(zzsm zzsmVar, String str, Object[] objArr) {
        return new zzta(zzsmVar, str, objArr);
    }

    static Object zza(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static final <T extends zzrb<T, ?>> boolean zza(T t, boolean z) {
        byte bByteValue = ((Byte) t.zza(zzc.zza, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzc = zzsy.zza().zza(t).zzc(t);
        if (z) {
            t.zza(zzc.zzb, zZzc ? t : null, null);
        }
        return zZzc;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.libraries.places.internal.zzre, com.google.android.libraries.places.internal.zzrh] */
    protected static zzrh zzi() {
        return zzre.zzd();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.libraries.places.internal.zzrj, com.google.android.libraries.places.internal.zzrz] */
    protected static zzrj zzj() {
        return zzrz.zzd();
    }

    protected static <E> zzrm<E> zzk() {
        return zzsx.zzd();
    }

    protected static <E> zzrm<E> zza(zzrm<E> zzrmVar) {
        int size = zzrmVar.size();
        return zzrmVar.zzb(size == 0 ? 10 : size << 1);
    }

    @Override // com.google.android.libraries.places.internal.zzsm
    public final /* synthetic */ zzsl zzl() {
        zzb zzbVar = (zzb) zza(zzc.zze, (Object) null, (Object) null);
        zzbVar.zza(this);
        return zzbVar;
    }

    @Override // com.google.android.libraries.places.internal.zzso
    public final /* synthetic */ zzsm zzm() {
        return (zzrb) zza(zzc.zzf, (Object) null, (Object) null);
    }
}
