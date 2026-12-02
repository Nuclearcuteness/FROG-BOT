package p329l5;

import java.util.List;
import p017C.C0396I;
import p041E6.C0900B;
import p041E6.C0907f;
import p043F.C0966e;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.EnumC9469z4;

/* renamed from: l5.q5 */
/* loaded from: classes3.dex */
public final class C9975q5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42662q;

    /* renamed from: r */
    public int f42663r;

    /* renamed from: s */
    public final /* synthetic */ Integer f42664s;

    /* renamed from: t */
    public final /* synthetic */ C0396I f42665t;

    /* renamed from: u */
    public final /* synthetic */ C0396I f42666u;

    /* renamed from: v */
    public final /* synthetic */ C0966e f42667v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5040a f42668w;

    /* renamed from: x */
    public final /* synthetic */ List f42669x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f42670y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f42671z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9975q5(Integer num, C0396I c0396i, C0396I c0396i2, C0966e c0966e, InterfaceC5040a interfaceC5040a, List list, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42664s = num;
        this.f42665t = c0396i;
        this.f42666u = c0396i2;
        this.f42667v = c0966e;
        this.f42668w = interfaceC5040a;
        this.f42669x = list;
        this.f42670y = interfaceC5122Z;
        this.f42671z = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9975q5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f42670y;
        InterfaceC5122Z interfaceC5122Z2 = this.f42671z;
        return new C9975q5(this.f42664s, this.f42665t, this.f42666u, this.f42667v, this.f42668w, this.f42669x, interfaceC5122Z, interfaceC5122Z2, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
    
        if (p017C.C0396I.m958j(r8, r7.f42666u, r7) == r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        r0 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        if (p043F.AbstractC0954J.m2046t(r7.f42667v, r8, r7) == r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007d, code lost:
    
        if (p017C.C0396I.m958j(r8, r7.f42665t, r7) == r0) goto L35;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f42663r;
        C0900B c0900b = C0900B.f3255a;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            Integer num = this.f42664s;
            if (num != null) {
                int intValue = num.intValue();
                if (intValue < 0 || intValue >= this.f42669x.size()) {
                    num = null;
                }
                if (num != null) {
                    int intValue2 = num.intValue();
                    int ordinal = ((EnumC9469z4) this.f42670y.getValue()).ordinal();
                    if (ordinal == 0) {
                        this.f42662q = intValue2;
                        this.f42663r = 1;
                    } else if (ordinal == 1) {
                        this.f42662q = intValue2;
                        this.f42663r = 3;
                    } else {
                        if (ordinal != 2) {
                            throw new C0907f();
                        }
                        this.f42662q = intValue2;
                        this.f42663r = 2;
                    }
                }
            }
            return c0900b;
        }
        if (i9 != 1 && i9 != 2 && i9 != 3) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i8 = this.f42662q;
        AbstractC4759u.m7881Y(obj);
        ((InterfaceC5042c) this.f42671z.getValue()).mo350c(new Integer(i8));
        this.f42668w.mo15a();
        return c0900b;
    }
}
