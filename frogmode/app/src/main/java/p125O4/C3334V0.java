package p125O4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p172U1.C4679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p411v3.C11507i0;

/* renamed from: O4.V0 */
/* loaded from: classes3.dex */
public final class C3334V0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C4679c f11982q;

    /* renamed from: r */
    public int f11983r;

    /* renamed from: s */
    public /* synthetic */ Object f11984s;

    /* renamed from: t */
    public final /* synthetic */ C11507i0 f11985t;

    /* renamed from: u */
    public final /* synthetic */ C3307O0 f11986u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3334V0(C11507i0 c11507i0, C3307O0 c3307o0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11985t = c11507i0;
        this.f11986u = c3307o0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3334V0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3334V0 c3334v0 = new C3334V0(this.f11985t, this.f11986u, interfaceC2717d);
        c3334v0.f11984s = obj;
        return c3334v0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0066, code lost:
    
        if (r6.f11986u.mo3i(r5, r6) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0068, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0048, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(700, r6) == r0) goto L20;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0051 -> B:6:0x0036). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0066 -> B:6:0x0036). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        C4679c c4679c;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f11983r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f11984s;
            c4679c = new C4679c();
        } else if (i8 == 1) {
            c4679c = this.f11982q;
            InterfaceC7631D interfaceC7631D2 = (InterfaceC7631D) this.f11984s;
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = interfaceC7631D2;
            if (this.f11985t.m18767d(c4679c) == 2) {
                Integer num = new Integer(c4679c.f18300a);
                this.f11984s = interfaceC7631D;
                this.f11982q = c4679c;
                this.f11983r = 2;
            }
        } else {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4679c = this.f11982q;
            InterfaceC7631D interfaceC7631D3 = (InterfaceC7631D) this.f11984s;
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = interfaceC7631D3;
        }
        if (!AbstractC7635F.m13242w(interfaceC7631D)) {
            return C0900B.f3255a;
        }
        this.f11984s = interfaceC7631D;
        this.f11982q = c4679c;
        this.f11983r = 1;
    }
}
