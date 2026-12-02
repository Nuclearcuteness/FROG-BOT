package p329l5;

import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9186V3;
import p320k5.C9245b7;
import p320k5.C9285f7;

/* renamed from: l5.R4 */
/* loaded from: classes3.dex */
public final class C9745R4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41200q;

    /* renamed from: r */
    public final /* synthetic */ C9181U7 f41201r;

    /* renamed from: s */
    public final /* synthetic */ int f41202s;

    /* renamed from: t */
    public final /* synthetic */ C9132P2 f41203t;

    /* renamed from: u */
    public final /* synthetic */ C9186V3 f41204u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f41205v;

    /* renamed from: w */
    public final /* synthetic */ C9285f7 f41206w;

    /* renamed from: x */
    public final /* synthetic */ C9245b7 f41207x;

    /* renamed from: y */
    public final /* synthetic */ C5130d0 f41208y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9745R4(C9181U7 c9181u7, int i8, C9132P2 c9132p2, C9186V3 c9186v3, InterfaceC5122Z interfaceC5122Z, C9285f7 c9285f7, C9245b7 c9245b7, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41201r = c9181u7;
        this.f41202s = i8;
        this.f41203t = c9132p2;
        this.f41204u = c9186v3;
        this.f41205v = interfaceC5122Z;
        this.f41206w = c9285f7;
        this.f41207x = c9245b7;
        this.f41208y = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9745R4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9745R4(this.f41201r, this.f41202s, this.f41203t, this.f41204u, this.f41205v, this.f41206w, this.f41207x, this.f41208y, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x007d, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(18000, r9) != r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x007f, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        if (r9.f41206w.m15445b(r9.f41207x, r10.f38675a, r9) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0042, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(2000, r9) == r0) goto L28;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41200q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC5122Z interfaceC5122Z = this.f41205v;
            Set set = AbstractC9790W4.f41535a;
            if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                return c0900b;
            }
            this.f41200q = 1;
        } else if (i8 == 1) {
            AbstractC4759u.m7881Y(obj);
        } else {
            if (i8 != 2) {
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                Set set2 = AbstractC9790W4.f41535a;
                this.f41208y.m8390g(0);
                return c0900b;
            }
            AbstractC4759u.m7881Y(obj);
            this.f41200q = 3;
        }
        C9181U7 c9181u7 = this.f41201r;
        if (c9181u7.f38641c.f37998f.get(new Integer(this.f41202s)) == null) {
            c9181u7.f38641c.m15212k(this.f41203t, 1, 0.01f, false);
        }
        C9186V3 c9186v3 = this.f41204u;
        if (c9186v3 != null) {
            this.f41200q = 2;
        }
        this.f41200q = 3;
    }
}
