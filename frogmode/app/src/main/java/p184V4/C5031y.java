package p184V4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p407v.AbstractC11365d;
import p407v.C11363c;
import p407v.C11368e0;

/* renamed from: V4.y */
/* loaded from: classes3.dex */
public final class C5031y extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f20422q;

    /* renamed from: r */
    public final /* synthetic */ C4902B f20423r;

    /* renamed from: s */
    public final /* synthetic */ float f20424s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5031y(C4902B c4902b, float f8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20423r = c4902b;
        this.f20424s = f8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5031y) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5031y(this.f20423r, this.f20424s, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004f, code lost:
    
        if (p407v.C11363c.m18566c(r6, r7, r8, null, r12, 12) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        if (r13.m18568e(r12, r1) == r0) goto L15;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20422q;
        C4902B c4902b = this.f20423r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11363c c11363c = c4902b.f19627h;
            Float f8 = new Float(this.f20424s);
            this.f20422q = 1;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                c4902b.f19628i.setValue(Boolean.FALSE);
                c4902b.f19623d.setValue(null);
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        C11363c c11363c2 = c4902b.f19627h;
        Float f9 = new Float(0.0f);
        C11368e0 m18586q = AbstractC11365d.m18586q(0.75f, 400.0f, 4, null);
        this.f20422q = 2;
    }
}
