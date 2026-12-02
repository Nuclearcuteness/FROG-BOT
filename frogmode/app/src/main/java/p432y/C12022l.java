package p432y;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p078J.C1889w;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5454u;
import p293h7.InterfaceC7631D;
import p407v.AbstractC11365d;
import p407v.C11383m;
import p407v.C11405x;

/* renamed from: y.l */
/* loaded from: classes3.dex */
public final class C12022l extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5454u f50754q;

    /* renamed from: r */
    public C11383m f50755r;

    /* renamed from: s */
    public int f50756s;

    /* renamed from: t */
    public final /* synthetic */ float f50757t;

    /* renamed from: u */
    public final /* synthetic */ C12025m f50758u;

    /* renamed from: v */
    public final /* synthetic */ C11949F0 f50759v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12022l(float f8, C12025m c12025m, C11949F0 c11949f0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50757t = f8;
        this.f50758u = c12025m;
        this.f50759v = c11949f0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12022l) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12022l(this.f50757t, this.f50758u, this.f50759v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        float f8;
        C11383m c11383m;
        C5454u c5454u;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50756s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            f8 = this.f50757t;
            if (Math.abs(f8) > 1.0f) {
                C5454u c5454u2 = new C5454u();
                c5454u2.f22110m = f8;
                C5454u c5454u3 = new C5454u();
                C11383m m18571b = AbstractC11365d.m18571b(0.0f, f8, 28);
                try {
                    C12025m c12025m = this.f50758u;
                    C11405x c11405x = c12025m.f50763a;
                    C1889w c1889w = new C1889w(c5454u3, this.f50759v, c5454u2, c12025m, 1);
                    this.f50754q = c5454u2;
                    this.f50755r = m18571b;
                    this.f50756s = 1;
                    if (AbstractC11365d.m18575f(m18571b, c11405x, false, c1889w, this) == enumC2975a) {
                        return enumC2975a;
                    }
                    c5454u = c5454u2;
                } catch (CancellationException unused) {
                    c11383m = m18571b;
                    c5454u = c5454u2;
                    c5454u.f22110m = ((Number) c11383m.m18605a()).floatValue();
                    f8 = c5454u.f22110m;
                    return new Float(f8);
                }
            }
            return new Float(f8);
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c11383m = this.f50755r;
        c5454u = this.f50754q;
        try {
            AbstractC4759u.m7881Y(obj);
        } catch (CancellationException unused2) {
            c5454u.f22110m = ((Number) c11383m.m18605a()).floatValue();
            f8 = c5454u.f22110m;
            return new Float(f8);
        }
        f8 = c5454u.f22110m;
        return new Float(f8);
    }
}
