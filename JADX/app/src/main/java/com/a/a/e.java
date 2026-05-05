package com.a.a;

/* JADX INFO: loaded from: classes.dex */
public class e implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f3621d;

    public e() {
        this(2500, 1, 1.0f);
    }

    public e(int i, int i2, float f) {
        this.f3618a = i;
        this.f3620c = i2;
        this.f3621d = f;
    }

    @Override // com.a.a.r
    public int a() {
        return this.f3618a;
    }

    @Override // com.a.a.r
    public int b() {
        return this.f3619b;
    }

    @Override // com.a.a.r
    public void a(u uVar) throws u {
        this.f3619b++;
        int i = this.f3618a;
        this.f3618a = i + ((int) (i * this.f3621d));
        if (!c()) {
            throw uVar;
        }
    }

    protected boolean c() {
        return this.f3619b <= this.f3620c;
    }
}
