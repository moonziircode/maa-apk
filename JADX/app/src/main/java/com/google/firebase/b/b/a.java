package com.google.firebase.b.b;

import com.google.firebase.b.c;
import com.google.firebase.b.e;
import com.google.firebase.b.f;
import com.google.firebase.b.g;
import com.google.firebase.b.h;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class a implements com.google.firebase.b.a.b<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e<Object> f9567a = new e() { // from class: com.google.firebase.b.b.-$$Lambda$a$XNVn6kXEfC2gKs1Zemi9x46kHe0
        @Override // com.google.firebase.b.b
        public final void encode(Object obj, f fVar) throws IOException {
            a.a(obj, fVar);
        }
    };
    private static final g<String> f = new g() { // from class: com.google.firebase.b.b.-$$Lambda$a$6CbdUrcrqlq0WtEmh-k6siVObB8
        @Override // com.google.firebase.b.b
        public final void encode(Object obj, h hVar) throws IOException {
            hVar.a((String) obj);
        }
    };
    private static final g<Boolean> g = new g() { // from class: com.google.firebase.b.b.-$$Lambda$a$CsgjzJEkB68W1E4cYppAVsKYNy8
        @Override // com.google.firebase.b.b
        public final void encode(Object obj, h hVar) throws IOException {
            a.a((Boolean) obj, hVar);
        }
    };
    private static final C0198a h = new C0198a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, e<?>> f9568b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, g<?>> f9569c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e<Object> f9570d = f9567a;
    private boolean e = false;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Object obj, f fVar) throws IOException {
        throw new c("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    /* JADX INFO: renamed from: com.google.firebase.b.b.a$a, reason: collision with other inner class name */
    private static final class C0198a implements g<Date> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final DateFormat f9572a;

        private C0198a() {
        }

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f9572a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(Date date, h hVar) throws IOException {
            hVar.a(f9572a.format(date));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Boolean bool, h hVar) throws IOException {
        hVar.a(bool.booleanValue());
    }

    public a() {
        a(String.class, f);
        a(Boolean.class, g);
        a(Date.class, h);
    }

    @Override // com.google.firebase.b.a.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public <T> a a(Class<T> cls, e<? super T> eVar) {
        this.f9568b.put(cls, eVar);
        this.f9569c.remove(cls);
        return this;
    }

    public <T> a a(Class<T> cls, g<? super T> gVar) {
        this.f9569c.put(cls, gVar);
        this.f9568b.remove(cls);
        return this;
    }

    public a a(com.google.firebase.b.a.a aVar) {
        aVar.a(this);
        return this;
    }

    public a a(boolean z) {
        this.e = z;
        return this;
    }

    public com.google.firebase.b.a a() {
        return new com.google.firebase.b.a() { // from class: com.google.firebase.b.b.a.1
            @Override // com.google.firebase.b.a
            public void a(Object obj, Writer writer) throws IOException {
                b bVar = new b(writer, a.this.f9568b, a.this.f9569c, a.this.f9570d, a.this.e);
                bVar.a(obj, false);
                bVar.a();
            }

            @Override // com.google.firebase.b.a
            public String a(Object obj) {
                StringWriter stringWriter = new StringWriter();
                try {
                    a(obj, stringWriter);
                } catch (IOException unused) {
                }
                return stringWriter.toString();
            }
        };
    }
}
