package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7701q;
import p357o7.C10363e;
import p359p0.C10532h;
import p385s0.C10849c;

/* renamed from: l5.l3 */
/* loaded from: classes3.dex */
public final class C9928l3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f42418q;

    /* renamed from: r */
    public int f42419r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC7701q f42420s;

    /* renamed from: t */
    public final /* synthetic */ C10849c f42421t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f42422u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9928l3(InterfaceC7701q interfaceC7701q, C10849c c10849c, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42420s = interfaceC7701q;
        this.f42421t = c10849c;
        this.f42422u = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9928l3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9928l3(this.f42420s, this.f42421t, this.f42422u, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        if (r6 == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0032, code lost:
    
        if (((p293h7.C7703r) r5.f42420s).m13329C(r5) == r0) goto L20;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42419r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f42419r = 1;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC5122Z = this.f42418q;
                    AbstractC4759u.m7881Y(obj);
                    interfaceC5122Z.setValue((C10532h) obj);
                    return C0900B.f3255a;
                }
                AbstractC4759u.m7881Y(obj);
                C10363e c10363e = AbstractC7655P.f31475a;
                C9919k3 c9919k3 = new C9919k3((C10532h) obj, null);
                InterfaceC5122Z interfaceC5122Z2 = this.f42422u;
                this.f42418q = interfaceC5122Z2;
                this.f42419r = 3;
                Object m13216H = AbstractC7635F.m13216H(c10363e, c9919k3, this);
                if (m13216H != enumC2975a) {
                    interfaceC5122Z = interfaceC5122Z2;
                    obj = m13216H;
                    interfaceC5122Z.setValue((C10532h) obj);
                    return C0900B.f3255a;
                }
                return enumC2975a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        this.f42419r = 2;
        obj = this.f42421t.m17480j(this);
    }
}
