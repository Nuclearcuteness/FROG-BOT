package p408v0;

import p100L4.C2792A;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: v0.g */
/* loaded from: classes.dex */
public final class C11428g {

    /* renamed from: k */
    public static final C2792A f48530k = new C2792A(27);

    /* renamed from: l */
    public static int f48531l;

    /* renamed from: a */
    public final String f48532a;

    /* renamed from: b */
    public final float f48533b;

    /* renamed from: c */
    public final float f48534c;

    /* renamed from: d */
    public final float f48535d;

    /* renamed from: e */
    public final float f48536e;

    /* renamed from: f */
    public final C11417G f48537f;

    /* renamed from: g */
    public final long f48538g;

    /* renamed from: h */
    public final int f48539h;

    /* renamed from: i */
    public final boolean f48540i;

    /* renamed from: j */
    public final int f48541j;

    public C11428g(String str, float f8, float f9, float f10, float f11, C11417G c11417g, long j8, int i8, boolean z8) {
        int i9;
        synchronized (f48530k) {
            i9 = f48531l;
            f48531l = i9 + 1;
        }
        this.f48532a = str;
        this.f48533b = f8;
        this.f48534c = f9;
        this.f48535d = f10;
        this.f48536e = f11;
        this.f48537f = c11417g;
        this.f48538g = j8;
        this.f48539h = i8;
        this.f48540i = z8;
        this.f48541j = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11428g)) {
            return false;
        }
        C11428g c11428g = (C11428g) obj;
        return AbstractC5444k.m9023c(this.f48532a, c11428g.f48532a) && C6450e.m11067b(this.f48533b, c11428g.f48533b) && C6450e.m11067b(this.f48534c, c11428g.f48534c) && this.f48535d == c11428g.f48535d && this.f48536e == c11428g.f48536e && this.f48537f.equals(c11428g.f48537f) && C10548x.m17062d(this.f48538g, c11428g.f48538g) && this.f48539h == c11428g.f48539h && this.f48540i == c11428g.f48540i;
    }

    public final int hashCode() {
        int hashCode = (this.f48537f.hashCode() + AbstractC10980c.m17928j(this.f48536e, AbstractC10980c.m17928j(this.f48535d, AbstractC10980c.m17928j(this.f48534c, AbstractC10980c.m17928j(this.f48533b, this.f48532a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i8 = C10548x.f44722j;
        return AbstractC10980c.m17930l(this.f48540i) + ((AbstractC10980c.m17929k(hashCode, this.f48538g, 31) + this.f48539h) * 31);
    }
}
