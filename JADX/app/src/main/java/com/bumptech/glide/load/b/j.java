package com.bumptech.glide.load.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f4101a = new j() { // from class: com.bumptech.glide.load.b.j.1
        @Override // com.bumptech.glide.load.b.j
        public boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.b.j
        public boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.b.j
        public boolean a(com.bumptech.glide.load.a aVar) {
            return aVar == com.bumptech.glide.load.a.REMOTE;
        }

        @Override // com.bumptech.glide.load.b.j
        public boolean a(boolean z, com.bumptech.glide.load.a aVar, com.bumptech.glide.load.c cVar) {
            return (aVar == com.bumptech.glide.load.a.RESOURCE_DISK_CACHE || aVar == com.bumptech.glide.load.a.MEMORY_CACHE) ? false : true;
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f4102b = new j() { // from class: com.bumptech.glide.load.b.j.2
        @Override // com.bumptech.glide.load.b.j
        public boolean a() {
            return false;
        }

        @Override // com.bumptech.glide.load.b.j
        public boolean a(com.bumptech.glide.load.a aVar) {
            return false;
        }

        @Override // com.bumptech.glide.load.b.j
        public boolean a(boolean z, com.bumptech.glide.load.a aVar, com.bumptech.glide.load.c cVar) {
            return false;
        }

        @Override // com.bumptech.glide.load.b.j
        public boolean b() {
            return false;
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f4103c = new j() { // from class: com.bumptech.glide.load.b.j.3
        @Override // com.bumptech.glide.load.b.j
        public boolean a() {
            return false;
        }

        @Override // com.bumptech.glide.load.b.j
        public boolean a(boolean z, com.bumptech.glide.load.a aVar, com.bumptech.glide.load.c cVar) {
            return false;
        }

        @Override // com.bumptech.glide.load.b.j
        public boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.b.j
        public boolean a(com.bumptech.glide.load.a aVar) {
            return (aVar == com.bumptech.glide.load.a.DATA_DISK_CACHE || aVar == com.bumptech.glide.load.a.MEMORY_CACHE) ? false : true;
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f4104d = new j() { // from class: com.bumptech.glide.load.b.j.4
        @Override // com.bumptech.glide.load.b.j
        public boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.b.j
        public boolean a(com.bumptech.glide.load.a aVar) {
            return false;
        }

        @Override // com.bumptech.glide.load.b.j
        public boolean b() {
            return false;
        }

        @Override // com.bumptech.glide.load.b.j
        public boolean a(boolean z, com.bumptech.glide.load.a aVar, com.bumptech.glide.load.c cVar) {
            return (aVar == com.bumptech.glide.load.a.RESOURCE_DISK_CACHE || aVar == com.bumptech.glide.load.a.MEMORY_CACHE) ? false : true;
        }
    };
    public static final j e = new j() { // from class: com.bumptech.glide.load.b.j.5
        @Override // com.bumptech.glide.load.b.j
        public boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.b.j
        public boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.b.j
        public boolean a(com.bumptech.glide.load.a aVar) {
            return aVar == com.bumptech.glide.load.a.REMOTE;
        }

        @Override // com.bumptech.glide.load.b.j
        public boolean a(boolean z, com.bumptech.glide.load.a aVar, com.bumptech.glide.load.c cVar) {
            return ((z && aVar == com.bumptech.glide.load.a.DATA_DISK_CACHE) || aVar == com.bumptech.glide.load.a.LOCAL) && cVar == com.bumptech.glide.load.c.TRANSFORMED;
        }
    };

    public abstract boolean a();

    public abstract boolean a(com.bumptech.glide.load.a aVar);

    public abstract boolean a(boolean z, com.bumptech.glide.load.a aVar, com.bumptech.glide.load.c cVar);

    public abstract boolean b();
}
