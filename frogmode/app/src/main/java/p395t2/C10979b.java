package p395t2;

import p129P.AbstractC3489c;

/* renamed from: t2.b */
/* loaded from: classes3.dex */
public final class C10979b {

    /* renamed from: a */
    public final C10994q f46637a;

    /* renamed from: b */
    public final int f46638b;

    /* renamed from: c */
    public final long f46639c;

    /* renamed from: d */
    public final long f46640d;

    /* renamed from: e */
    public final long f46641e;

    /* renamed from: f */
    public final int f46642f;

    /* renamed from: g */
    public final int f46643g;

    /* renamed from: h */
    public final C10991n f46644h;

    public C10979b(C10994q c10994q, int i8, long j8, long j9, int i9) {
        this(c10994q, i8, j8, j9, -1L, i9, 0, new C10991n());
    }

    /* renamed from: a */
    public final long m17917a() {
        return this.f46644h.f46714a;
    }

    /* renamed from: b */
    public final float m17918b() {
        return this.f46644h.f46715b;
    }

    /* renamed from: c */
    public final boolean m17919c() {
        int i8 = this.f46638b;
        return i8 == 3 || i8 == 4;
    }

    public C10979b(C10994q c10994q, int i8, long j8, long j9, long j10, int i9, int i10, C10991n c10991n) {
        c10991n.getClass();
        boolean z8 = false;
        AbstractC3489c.m6489z((i10 == 0) == (i8 != 4));
        if (i9 != 0) {
            if (i8 != 2 && i8 != 0) {
                z8 = true;
            }
            AbstractC3489c.m6489z(z8);
        }
        this.f46637a = c10994q;
        this.f46638b = i8;
        this.f46639c = j8;
        this.f46640d = j9;
        this.f46641e = j10;
        this.f46642f = i9;
        this.f46643g = i10;
        this.f46644h = c10991n;
    }
}
