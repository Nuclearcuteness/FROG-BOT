package p248c5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p407v.AbstractC11323A;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11363c;
import p407v.C11368e0;

/* renamed from: c5.H */
/* loaded from: classes3.dex */
public final class C6525H extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f26353q;

    /* renamed from: r */
    public final /* synthetic */ boolean f26354r;

    /* renamed from: s */
    public final /* synthetic */ C11363c f26355s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6525H(InterfaceC2717d interfaceC2717d, C11363c c11363c, boolean z8) {
        super(2, interfaceC2717d);
        this.f26354r = z8;
        this.f26355s = c11363c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6525H) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6525H(interfaceC2717d, this.f26355s, this.f26354r);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
    
        if (p407v.C11363c.m18566c(r0, r1, r0, null, r10, 12) != r6) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x007e, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007c, code lost:
    
        if (p407v.C11363c.m18566c(r10.f26355s, r1, r2, null, r10, 12) == r6) goto L18;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0050 -> B:12:0x0053). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f26353q;
        C11363c c11363c = this.f26355s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!this.f26354r) {
                Float f8 = new Float(((float) Math.ceil(((Number) c11363c.m18567d()).floatValue() / 360.0f)) * 360.0f);
                C11368e0 c11368e0 = AbstractC6526I.f26362g;
                this.f26353q = 2;
            }
            C11363c c11363c2 = c11363c;
            Float f9 = new Float(((Number) c11363c.m18567d()).floatValue() + 360.0f);
            C11326B0 m18587r = AbstractC11365d.m18587r(420, 0, AbstractC11323A.f48061d, 2);
            this.f26353q = 1;
            r0 = c11363c2;
        } else if (i8 == 1) {
            AbstractC4759u.m7881Y(obj);
            C11363c c11363c3 = c11363c;
            c11363c = c11363c3;
            C11363c c11363c22 = c11363c;
            Float f92 = new Float(((Number) c11363c.m18567d()).floatValue() + 360.0f);
            C11326B0 m18587r2 = AbstractC11365d.m18587r(420, 0, AbstractC11323A.f48061d, 2);
            this.f26353q = 1;
            c11363c3 = c11363c22;
        } else {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
