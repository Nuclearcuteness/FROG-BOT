package p322k7;

import java.io.Serializable;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p331l7.C10067F;

/* renamed from: k7.K */
/* loaded from: classes.dex */
public final class C9488K extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40041q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC9510d0 f40042r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC9517h f40043s;

    /* renamed from: t */
    public final /* synthetic */ C9528m0 f40044t;

    /* renamed from: u */
    public final /* synthetic */ Serializable f40045u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9488K(InterfaceC9510d0 interfaceC9510d0, InterfaceC9517h interfaceC9517h, C9528m0 c9528m0, Serializable serializable, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40042r = interfaceC9510d0;
        this.f40043s = interfaceC9517h;
        this.f40044t = c9528m0;
        this.f40045u = serializable;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9488K) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9488K(this.f40042r, this.f40043s, this.f40044t, this.f40045u, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0055, code lost:
    
        if (r2.mo5838b(r3, r8) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0036, code lost:
    
        if (r2.mo5838b(r3, r8) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        if (p322k7.AbstractC9502Z.m15757k(r9, r1, r8) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        if (p322k7.AbstractC9502Z.m15753g(r9, r1, r8) == r0) goto L28;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40041q;
        InterfaceC9517h interfaceC9517h = this.f40043s;
        C9528m0 c9528m0 = this.f40044t;
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 == 2) {
                    AbstractC4759u.m7881Y(obj);
                    this.f40041q = 3;
                } else if (i8 != 3 && i8 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            AbstractC4759u.m7881Y(obj);
            return C0900B.f3255a;
        }
        AbstractC4759u.m7881Y(obj);
        C9512e0 c9512e0 = C9508c0.f40102a;
        InterfaceC9510d0 interfaceC9510d0 = this.f40042r;
        if (interfaceC9510d0 == c9512e0) {
            this.f40041q = 1;
        } else if (interfaceC9510d0 == C9508c0.f40103b) {
            C10067F m16024g = c9528m0.m16024g();
            C9486I c9486i = new C9486I();
            this.f40041q = 2;
        } else {
            InterfaceC9517h m15754h = AbstractC9502Z.m15754h(interfaceC9510d0.mo15770a(c9528m0.m16024g()));
            C9487J c9487j = new C9487J(interfaceC9517h, c9528m0, this.f40045u, null);
            this.f40041q = 4;
        }
        return enumC2975a;
    }
}
