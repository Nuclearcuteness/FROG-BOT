package p300i5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;

/* renamed from: i5.l5 */
/* loaded from: classes3.dex */
public final class C8156l5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f34760q;

    /* renamed from: r */
    public final /* synthetic */ boolean f34761r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f34762s;

    /* renamed from: t */
    public final /* synthetic */ C5130d0 f34763t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8156l5(boolean z8, InterfaceC5042c interfaceC5042c, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34761r = z8;
        this.f34762s = interfaceC5042c;
        this.f34763t = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8156l5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8156l5(this.f34761r, this.f34762s, this.f34763t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        if (r7.f34762s.mo350c(r7) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0038, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(64, r7) == r0) goto L20;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34760q;
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d0 = this.f34763t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            List list = AbstractC8276x5.f35673a;
            if (c5130d0.m8389f() != 0 && this.f34761r) {
                this.f34760q = 1;
            }
            return c0900b;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            C3057n0 c3057n0 = C3057n0.f11008a;
            List list2 = AbstractC8276x5.f35673a;
            AbstractC10303E.m16439C("PlayerSurface TV controls focus restored request=", c5130d0.m8389f(), c3057n0);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        this.f34760q = 2;
    }
}
