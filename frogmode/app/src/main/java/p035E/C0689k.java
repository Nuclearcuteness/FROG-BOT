package p035E;

import p009B0.C0307x;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p062H0.C1353I;
import p162T.C4257I3;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p195W6.C5454u;
import p247c4.C6491A;
import p349o.AbstractC10303E;
import p359p0.C10532h;
import p359p0.C10539o;
import p377r0.C10740b;
import p407v.C11363c;
import p407v.C11379k;
import p432y.InterfaceC12023l0;

/* renamed from: E.k */
/* loaded from: classes3.dex */
public final class C0689k extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f2424n;

    /* renamed from: o */
    public final /* synthetic */ float f2425o;

    /* renamed from: p */
    public final /* synthetic */ Object f2426p;

    /* renamed from: q */
    public final /* synthetic */ Object f2427q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0689k(float f8, Object obj, Object obj2, int i8) {
        super(1);
        this.f2424n = i8;
        this.f2425o = f8;
        this.f2426p = obj;
        this.f2427q = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007b, code lost:
    
        if (r1 > r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007e, code lost:
    
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0093, code lost:
    
        if (r1 < r0) goto L24;
     */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        float floatValue;
        switch (this.f2424n) {
            case 0:
                C11379k c11379k = (C11379k) obj;
                float f8 = this.f2425o;
                float f9 = 0.0f;
                if (f8 <= 0.0f) {
                    if (f8 < 0.0f) {
                        floatValue = ((Number) c11379k.f48287e.getValue()).floatValue();
                        break;
                    }
                } else {
                    floatValue = ((Number) c11379k.f48287e.getValue()).floatValue();
                    break;
                }
                C5454u c5454u = (C5454u) this.f2426p;
                float f10 = f9 - c5454u.f22110m;
                if (f10 != ((InterfaceC12023l0) this.f2427q).mo19180a(f10) || f9 != ((Number) c11379k.f48287e.getValue()).floatValue()) {
                    c11379k.m18604a();
                }
                c5454u.f22110m += f10;
                return C0900B.f3255a;
            case 1:
                C1353I c1353i = (C1353I) obj;
                c1353i.m2900a();
                float f11 = this.f2425o;
                C10532h c10532h = (C10532h) this.f2426p;
                C10539o c10539o = (C10539o) this.f2427q;
                C10740b c10740b = c1353i.f4678m;
                C6491A c6491a = c10740b.f45701n;
                long m11270B = c6491a.m11270B();
                c6491a.m11306w().mo17011m();
                try {
                    C0307x c0307x = (C0307x) c6491a.f26214n;
                    c0307x.m724P(f11, 0.0f);
                    c0307x.m721M(45.0f, 0L);
                    c10740b.m17212e(c10532h, c10539o);
                    AbstractC10303E.m16438B(c6491a, m11270B);
                    return C0900B.f3255a;
                } catch (Throwable th) {
                    AbstractC10303E.m16438B(c6491a, m11270B);
                    throw th;
                }
            default:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                C11363c c11363c = ((C4257I3) this.f2427q).f16027C;
                AbstractC1006T.m2110f((int) (c11363c != null ? ((Number) c11363c.m18567d()).floatValue() : this.f2425o), 0, abstractC1006T, (AbstractC1007U) this.f2426p);
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0689k(AbstractC1007U abstractC1007U, C4257I3 c4257i3, float f8) {
        super(1);
        this.f2424n = 2;
        this.f2426p = abstractC1007U;
        this.f2427q = c4257i3;
        this.f2425o = f8;
    }
}
