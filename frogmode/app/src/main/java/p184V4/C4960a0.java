package p184V4;

import java.util.List;
import p041E6.C0900B;
import p043F.C0966e;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p359p0.C10505M;
import p407v.AbstractC11365d;

/* renamed from: V4.a0 */
/* loaded from: classes.dex */
public final class C4960a0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f19945q;

    /* renamed from: r */
    public final /* synthetic */ List f19946r;

    /* renamed from: s */
    public final /* synthetic */ C0966e f19947s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f19948t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4960a0(List list, C0966e c0966e, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19946r = list;
        this.f19947s = c0966e;
        this.f19948t = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4960a0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4960a0(this.f19946r, this.f19947s, this.f19948t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(7000, r7) == r0) goto L21;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m2047f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f19945q;
        C0900B c0900b = C0900B.f3255a;
        List list = this.f19946r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (list.size() > 1) {
                InterfaceC5122Z interfaceC5122Z = this.f19948t;
                C10505M c10505m = AbstractC4912E0.f19679a;
                if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    this.f19945q = 1;
                }
            }
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        C0966e c0966e = this.f19947s;
        int m8178o = AbstractC4912E0.m8178o(c0966e.m2055o(), list.size());
        this.f19945q = 2;
        m2047f = c0966e.m2047f(m8178o, AbstractC11365d.m18586q(0.0f, 0.0f, 7, null), this);
        return m2047f == enumC2975a ? enumC2975a : c0900b;
    }
}
