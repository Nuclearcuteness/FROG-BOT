package p291h5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: h5.m */
/* loaded from: classes3.dex */
public final class C7608m extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public EnumC7597b f31393q;

    /* renamed from: r */
    public int f31394r;

    /* renamed from: s */
    public final /* synthetic */ C7596a f31395s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f31396t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7608m(C7596a c7596a, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31395s = c7596a;
        this.f31396t = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7608m) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7608m(this.f31395s, this.f31396t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005b, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(250, r6) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005d, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if (p293h7.AbstractC7635F.m13218J(1200, r7, r6) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003d, code lost:
    
        if (r7.mo3i(r1, r6) == r0) goto L25;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC7597b enumC7597b;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f31394r;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            enumC7597b = this.f31395s.f31354a;
            if (enumC7597b == null) {
                return c0900b;
            }
            C7601f c7601f = AbstractC7598c.f31367d;
            if (c7601f != null) {
                this.f31393q = enumC7597b;
                this.f31394r = 1;
            }
        } else if (i8 == 1) {
            enumC7597b = this.f31393q;
            AbstractC4759u.m7881Y(obj);
        } else {
            if (i8 != 2) {
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                this.f31396t.setValue(Boolean.TRUE);
                return c0900b;
            }
            AbstractC4759u.m7881Y(obj);
            this.f31394r = 3;
        }
        C7607l c7607l = new C7607l(enumC7597b, null);
        this.f31393q = null;
        this.f31394r = 2;
    }
}
