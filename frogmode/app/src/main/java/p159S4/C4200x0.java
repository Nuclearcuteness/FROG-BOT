package p159S4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p437y4.C12221l1;

/* renamed from: S4.x0 */
/* loaded from: classes.dex */
public final class C4200x0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f15750q;

    /* renamed from: r */
    public final /* synthetic */ C4077H0 f15751r;

    /* renamed from: s */
    public final /* synthetic */ int f15752s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4200x0(C4077H0 c4077h0, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f15751r = c4077h0;
        this.f15752s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4200x0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4200x0(this.f15751r, this.f15752s, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x003e, code lost:
    
        if (r2 == r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0040, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0031, code lost:
    
        if (r2 == r1) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m19417V;
        String str;
        Object m7242f;
        C3531v c3531v;
        C4148g c4148g;
        String str2;
        String str3;
        String str4;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15750q;
        int i9 = this.f15752s;
        C4077H0 c4077h0 = this.f15751r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C12221l1 c12221l1 = c4077h0.f14936b;
            this.f15750q = 1;
            m19417V = c12221l1.m19417V(i9, this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m7242f = obj;
                str = (String) m7242f;
                Object value = c4077h0.f14939e.getValue();
                c3531v = !(value instanceof C3531v) ? (C3531v) value : null;
                C0900B c0900b = C0900B.f3255a;
                if (c3531v != null && (c4148g = (C4148g) c3531v.f12820a) != null) {
                    int id = c4148g.f15380a.getId();
                    str2 = c4148g.f15390k;
                    str3 = (i9 == id || str == null) ? str2 : str;
                    int i10 = c4148g.f15387h;
                    String str5 = c4148g.f15389j;
                    str4 = i10 != i9 ? str : str5;
                    if (AbstractC5444k.m9023c(str3, str2) || !AbstractC5444k.m9023c(str4, str5)) {
                        C3531v c3531v2 = new C3531v(C4148g.m7332a(c4148g, null, null, null, null, 0, false, str4, str3, 511));
                        C9528m0 c9528m0 = c4077h0.f14939e;
                        c9528m0.getClass();
                        c9528m0.m15773k(null, c3531v2);
                    }
                }
                return c0900b;
            }
            AbstractC4759u.m7881Y(obj);
            m19417V = obj;
        }
        str = (String) m19417V;
        if (str == null) {
            this.f15750q = 2;
            m7242f = C4077H0.m7242f(c4077h0, i9, this);
        }
        Object value2 = c4077h0.f14939e.getValue();
        if (!(value2 instanceof C3531v)) {
        }
        C0900B c0900b2 = C0900B.f3255a;
        if (c3531v != null) {
            int id2 = c4148g.f15380a.getId();
            str2 = c4148g.f15390k;
            if (i9 == id2) {
            }
            int i102 = c4148g.f15387h;
            String str52 = c4148g.f15389j;
            if (i102 != i9) {
            }
            if (AbstractC5444k.m9023c(str3, str2)) {
            }
            C3531v c3531v22 = new C3531v(C4148g.m7332a(c4148g, null, null, null, null, 0, false, str4, str3, 511));
            C9528m0 c9528m02 = c4077h0.f14939e;
            c9528m02.getClass();
            c9528m02.m15773k(null, c3531v22);
        }
        return c0900b2;
    }
}
