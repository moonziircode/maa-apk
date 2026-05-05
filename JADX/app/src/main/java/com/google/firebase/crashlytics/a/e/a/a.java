package com.google.firebase.crashlytics.a.e.a;

import android.util.Base64;
import android.util.JsonReader;
import com.google.firebase.crashlytics.a.e.aa;
import com.google.firebase.crashlytics.a.e.ab;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.b.a f9868a = new com.google.firebase.b.b.a().a(com.google.firebase.crashlytics.a.e.a.f9792a).a(true).a();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.a.a$a, reason: collision with other inner class name */
    interface InterfaceC0204a<T> {
        T parse(JsonReader jsonReader) throws IOException;
    }

    public String a(aa aaVar) {
        return f9868a.a(aaVar);
    }

    public String a(aa.e.d dVar) {
        return f9868a.a(dVar);
    }

    public aa a(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                aa aaVarA = a(jsonReader);
                jsonReader.close();
                return aaVarA;
            } finally {
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    public aa.e.d b(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                aa.e.d dVarJ = j(jsonReader);
                jsonReader.close();
                return dVarJ;
            } finally {
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    private static aa a(JsonReader jsonReader) throws IOException {
        aa.b bVarJ = aa.j();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "ndkPayload":
                    bVarJ.a(c(jsonReader));
                    break;
                case "sdkVersion":
                    bVarJ.a(jsonReader.nextString());
                    break;
                case "buildVersion":
                    bVarJ.d(jsonReader.nextString());
                    break;
                case "gmpAppId":
                    bVarJ.b(jsonReader.nextString());
                    break;
                case "installationUuid":
                    bVarJ.c(jsonReader.nextString());
                    break;
                case "platform":
                    bVarJ.a(jsonReader.nextInt());
                    break;
                case "displayVersion":
                    bVarJ.e(jsonReader.nextString());
                    break;
                case "session":
                    bVarJ.a(b(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarJ.a();
    }

    private static aa.e b(JsonReader jsonReader) throws IOException {
        aa.e.b bVarM = aa.e.m();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "startedAt":
                    bVarM.a(jsonReader.nextLong());
                    break;
                case "identifier":
                    bVarM.a(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "endedAt":
                    bVarM.a(Long.valueOf(jsonReader.nextLong()));
                    break;
                case "device":
                    bVarM.a(i(jsonReader));
                    break;
                case "events":
                    bVarM.a(a(jsonReader, new InterfaceC0204a() { // from class: com.google.firebase.crashlytics.a.e.a.-$$Lambda$a$cV8rJLayfZdFTaoWrxvFRdMJCWE
                        @Override // com.google.firebase.crashlytics.a.e.a.a.InterfaceC0204a
                        public final Object parse(JsonReader jsonReader2) {
                            return a.j(jsonReader2);
                        }
                    }));
                    break;
                case "os":
                    bVarM.a(h(jsonReader));
                    break;
                case "app":
                    bVarM.a(g(jsonReader));
                    break;
                case "user":
                    bVarM.a(f(jsonReader));
                    break;
                case "generator":
                    bVarM.a(jsonReader.nextString());
                    break;
                case "crashed":
                    bVarM.a(jsonReader.nextBoolean());
                    break;
                case "generatorType":
                    bVarM.a(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarM.a();
    }

    private static aa.d c(JsonReader jsonReader) throws IOException {
        aa.d.a aVarC = aa.d.c();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("files")) {
                aVarC.a(a(jsonReader, new InterfaceC0204a() { // from class: com.google.firebase.crashlytics.a.e.a.-$$Lambda$a$D235Oi7UPanJy6mlHw0I641Q84s
                    @Override // com.google.firebase.crashlytics.a.e.a.a.InterfaceC0204a
                    public final Object parse(JsonReader jsonReader2) {
                        return a.e(jsonReader2);
                    }
                }));
            } else if (strNextName.equals("orgId")) {
                aVarC.a(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarC.a();
    }

    private static aa.a d(JsonReader jsonReader) throws IOException {
        aa.a.AbstractC0205a abstractC0205aI = aa.a.i();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "pid":
                    abstractC0205aI.a(jsonReader.nextInt());
                    break;
                case "pss":
                    abstractC0205aI.a(jsonReader.nextLong());
                    break;
                case "rss":
                    abstractC0205aI.b(jsonReader.nextLong());
                    break;
                case "timestamp":
                    abstractC0205aI.c(jsonReader.nextLong());
                    break;
                case "processName":
                    abstractC0205aI.a(jsonReader.nextString());
                    break;
                case "reasonCode":
                    abstractC0205aI.b(jsonReader.nextInt());
                    break;
                case "traceFile":
                    abstractC0205aI.b(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0205aI.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0205aI.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static aa.d.b e(JsonReader jsonReader) throws IOException {
        aa.d.b.a aVarC = aa.d.b.c();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("filename")) {
                aVarC.a(jsonReader.nextString());
            } else if (strNextName.equals("contents")) {
                aVarC.a(Base64.decode(jsonReader.nextString(), 2));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarC.a();
    }

    private static aa.e.f f(JsonReader jsonReader) throws IOException {
        aa.e.f.a aVarB = aa.e.f.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("identifier")) {
                aVarB.a(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarB.a();
    }

    private static aa.e.a g(JsonReader jsonReader) throws IOException {
        aa.e.a.AbstractC0206a abstractC0206aH = aa.e.a.h();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "identifier":
                    abstractC0206aH.a(jsonReader.nextString());
                    break;
                case "developmentPlatform":
                    abstractC0206aH.e(jsonReader.nextString());
                    break;
                case "developmentPlatformVersion":
                    abstractC0206aH.f(jsonReader.nextString());
                    break;
                case "version":
                    abstractC0206aH.b(jsonReader.nextString());
                    break;
                case "installationUuid":
                    abstractC0206aH.d(jsonReader.nextString());
                    break;
                case "displayVersion":
                    abstractC0206aH.c(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0206aH.a();
    }

    private static aa.e.AbstractC0219e h(JsonReader jsonReader) throws IOException {
        aa.e.AbstractC0219e.a aVarE = aa.e.AbstractC0219e.e();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "buildVersion":
                    aVarE.b(jsonReader.nextString());
                    break;
                case "jailbroken":
                    aVarE.a(jsonReader.nextBoolean());
                    break;
                case "version":
                    aVarE.a(jsonReader.nextString());
                    break;
                case "platform":
                    aVarE.a(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarE.a();
    }

    private static aa.e.c i(JsonReader jsonReader) throws IOException {
        aa.e.c.a aVarJ = aa.e.c.j();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "simulator":
                    aVarJ.a(jsonReader.nextBoolean());
                    break;
                case "manufacturer":
                    aVarJ.b(jsonReader.nextString());
                    break;
                case "ram":
                    aVarJ.a(jsonReader.nextLong());
                    break;
                case "arch":
                    aVarJ.a(jsonReader.nextInt());
                    break;
                case "diskSpace":
                    aVarJ.b(jsonReader.nextLong());
                    break;
                case "cores":
                    aVarJ.b(jsonReader.nextInt());
                    break;
                case "model":
                    aVarJ.a(jsonReader.nextString());
                    break;
                case "state":
                    aVarJ.c(jsonReader.nextInt());
                    break;
                case "modelClass":
                    aVarJ.c(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarJ.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static aa.e.d j(JsonReader jsonReader) throws IOException {
        aa.e.d.b bVarG = aa.e.d.g();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "device":
                    bVarG.a(r(jsonReader));
                    break;
                case "app":
                    bVarG.a(k(jsonReader));
                    break;
                case "log":
                    bVarG.a(s(jsonReader));
                    break;
                case "type":
                    bVarG.a(jsonReader.nextString());
                    break;
                case "timestamp":
                    bVarG.a(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarG.a();
    }

    private static aa.e.d.a k(JsonReader jsonReader) throws IOException {
        aa.e.d.a.AbstractC0207a abstractC0207aG = aa.e.d.a.g();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "background":
                    abstractC0207aG.a(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case "execution":
                    abstractC0207aG.a(l(jsonReader));
                    break;
                case "internalKeys":
                    abstractC0207aG.b(a(jsonReader, new InterfaceC0204a() { // from class: com.google.firebase.crashlytics.a.e.a.-$$Lambda$a$_FGJOxZaES8P9AOVm3NHCt0Dv_Q
                        @Override // com.google.firebase.crashlytics.a.e.a.a.InterfaceC0204a
                        public final Object parse(JsonReader jsonReader2) {
                            return a.t(jsonReader2);
                        }
                    }));
                    break;
                case "customAttributes":
                    abstractC0207aG.a(a(jsonReader, new InterfaceC0204a() { // from class: com.google.firebase.crashlytics.a.e.a.-$$Lambda$a$_FGJOxZaES8P9AOVm3NHCt0Dv_Q
                        @Override // com.google.firebase.crashlytics.a.e.a.a.InterfaceC0204a
                        public final Object parse(JsonReader jsonReader2) {
                            return a.t(jsonReader2);
                        }
                    }));
                    break;
                case "uiOrientation":
                    abstractC0207aG.a(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0207aG.a();
    }

    private static aa.e.d.a.b l(JsonReader jsonReader) throws IOException {
        aa.e.d.a.b.AbstractC0210b abstractC0210bF = aa.e.d.a.b.f();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "appExitInfo":
                    abstractC0210bF.a(d(jsonReader));
                    break;
                case "threads":
                    abstractC0210bF.a(a(jsonReader, new InterfaceC0204a() { // from class: com.google.firebase.crashlytics.a.e.a.-$$Lambda$a$I0oKpoG5f-paCyNMZSRrG8Gpe9U
                        @Override // com.google.firebase.crashlytics.a.e.a.a.InterfaceC0204a
                        public final Object parse(JsonReader jsonReader2) {
                            return a.p(jsonReader2);
                        }
                    }));
                    break;
                case "signal":
                    abstractC0210bF.a(n(jsonReader));
                    break;
                case "binaries":
                    abstractC0210bF.b(a(jsonReader, new InterfaceC0204a() { // from class: com.google.firebase.crashlytics.a.e.a.-$$Lambda$a$A9QVNvGiwOsX9OcfsQk9B2nF-yc
                        @Override // com.google.firebase.crashlytics.a.e.a.a.InterfaceC0204a
                        public final Object parse(JsonReader jsonReader2) {
                            return a.o(jsonReader2);
                        }
                    }));
                    break;
                case "exception":
                    abstractC0210bF.a(m(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0210bF.a();
    }

    private static aa.e.d.a.b.c m(JsonReader jsonReader) throws IOException {
        aa.e.d.a.b.c.AbstractC0211a abstractC0211aF = aa.e.d.a.b.c.f();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "frames":
                    abstractC0211aF.a(a(jsonReader, $$Lambda$a$IvyXWqCvg186wlqRpuvmklMVOA.INSTANCE));
                    break;
                case "reason":
                    abstractC0211aF.b(jsonReader.nextString());
                    break;
                case "type":
                    abstractC0211aF.a(jsonReader.nextString());
                    break;
                case "causedBy":
                    abstractC0211aF.a(m(jsonReader));
                    break;
                case "overflowCount":
                    abstractC0211aF.a(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0211aF.a();
    }

    private static aa.e.d.a.b.AbstractC0212d n(JsonReader jsonReader) throws IOException {
        aa.e.d.a.b.AbstractC0212d.AbstractC0213a abstractC0213aD = aa.e.d.a.b.AbstractC0212d.d();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "address":
                    abstractC0213aD.a(jsonReader.nextLong());
                    break;
                case "code":
                    abstractC0213aD.b(jsonReader.nextString());
                    break;
                case "name":
                    abstractC0213aD.a(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0213aD.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static aa.e.d.a.b.AbstractC0208a o(JsonReader jsonReader) throws IOException {
        aa.e.d.a.b.AbstractC0208a.AbstractC0209a abstractC0209aE = aa.e.d.a.b.AbstractC0208a.e();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "name":
                    abstractC0209aE.a(jsonReader.nextString());
                    break;
                case "size":
                    abstractC0209aE.b(jsonReader.nextLong());
                    break;
                case "uuid":
                    abstractC0209aE.a(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "baseAddress":
                    abstractC0209aE.a(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0209aE.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static aa.e.d.a.b.AbstractC0214e p(JsonReader jsonReader) throws IOException {
        aa.e.d.a.b.AbstractC0214e.AbstractC0215a abstractC0215aD = aa.e.d.a.b.AbstractC0214e.d();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "frames":
                    abstractC0215aD.a(a(jsonReader, $$Lambda$a$IvyXWqCvg186wlqRpuvmklMVOA.INSTANCE));
                    break;
                case "name":
                    abstractC0215aD.a(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0215aD.a(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0215aD.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static aa.e.d.a.b.AbstractC0214e.AbstractC0216b q(JsonReader jsonReader) throws IOException {
        aa.e.d.a.b.AbstractC0214e.AbstractC0216b.AbstractC0217a abstractC0217aF = aa.e.d.a.b.AbstractC0214e.AbstractC0216b.f();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "offset":
                    abstractC0217aF.b(jsonReader.nextLong());
                    break;
                case "symbol":
                    abstractC0217aF.a(jsonReader.nextString());
                    break;
                case "pc":
                    abstractC0217aF.a(jsonReader.nextLong());
                    break;
                case "file":
                    abstractC0217aF.b(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0217aF.a(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0217aF.a();
    }

    private static aa.e.d.c r(JsonReader jsonReader) throws IOException {
        aa.e.d.c.a aVarG = aa.e.d.c.g();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "batteryLevel":
                    aVarG.a(Double.valueOf(jsonReader.nextDouble()));
                    break;
                case "batteryVelocity":
                    aVarG.a(jsonReader.nextInt());
                    break;
                case "orientation":
                    aVarG.b(jsonReader.nextInt());
                    break;
                case "diskUsed":
                    aVarG.b(jsonReader.nextLong());
                    break;
                case "ramUsed":
                    aVarG.a(jsonReader.nextLong());
                    break;
                case "proximityOn":
                    aVarG.a(jsonReader.nextBoolean());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarG.a();
    }

    private static aa.e.d.AbstractC0218d s(JsonReader jsonReader) throws IOException {
        aa.e.d.AbstractC0218d.a aVarB = aa.e.d.AbstractC0218d.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("content")) {
                aVarB.a(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarB.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static aa.c t(JsonReader jsonReader) throws IOException {
        aa.c.a aVarC = aa.c.c();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("key")) {
                aVarC.a(jsonReader.nextString());
            } else if (strNextName.equals("value")) {
                aVarC.b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarC.a();
    }

    private static <T> ab<T> a(JsonReader jsonReader, InterfaceC0204a<T> interfaceC0204a) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(interfaceC0204a.parse(jsonReader));
        }
        jsonReader.endArray();
        return ab.a(arrayList);
    }
}
