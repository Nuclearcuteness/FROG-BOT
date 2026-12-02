package p362p3;

import p008B.AbstractC0203L;

/* renamed from: p3.F */
/* loaded from: classes3.dex */
public final class C10585F {

    /* renamed from: a */
    public final String f44973a;

    /* renamed from: b */
    public final int f44974b;

    /* renamed from: c */
    public final int f44975c;

    /* renamed from: d */
    public int f44976d;

    /* renamed from: e */
    public String f44977e;

    public C10585F(int i8, int i9) {
        this(Integer.MIN_VALUE, i8, i9);
    }

    /* renamed from: a */
    public final void m17104a() {
        int i8 = this.f44976d;
        this.f44976d = i8 == Integer.MIN_VALUE ? this.f44974b : i8 + this.f44975c;
        this.f44977e = this.f44973a + this.f44976d;
    }

    /* renamed from: b */
    public final void m17105b() {
        if (this.f44976d == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }

    public C10585F(int i8, int i9, int i10) {
        this.f44973a = i8 != Integer.MIN_VALUE ? AbstractC0203L.m511l(i8, "/") : "";
        this.f44974b = i9;
        this.f44975c = i10;
        this.f44976d = Integer.MIN_VALUE;
        this.f44977e = "";
    }
}
