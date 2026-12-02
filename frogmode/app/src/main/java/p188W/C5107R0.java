package p188W;

import p041E6.C0900B;
import p070I0.C1656x1;
import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p322k7.InterfaceC9517h;

/* renamed from: W.R0 */
/* loaded from: classes.dex */
public final class C5107R0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f20630q;

    /* renamed from: r */
    public /* synthetic */ Object f20631r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC2723j f20632s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC9517h f20633t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5107R0(InterfaceC2723j interfaceC2723j, InterfaceC9517h interfaceC9517h, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20632s = interfaceC2723j;
        this.f20633t = interfaceC9517h;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5107R0) mo4m((InterfaceC2717d) obj2, (C5146l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5107R0 c5107r0 = new C5107R0(this.f20632s, this.f20633t, interfaceC2717d);
        c5107r0.f20631r = obj;
        return c5107r0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r5.mo5838b(r1, r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        if (p293h7.AbstractC7635F.m13216H(r4, r1, r6) == r0) goto L17;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20630q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5146l0 c5146l0 = (C5146l0) this.f20631r;
            C2724k c2724k = C2724k.f9706m;
            InterfaceC2723j interfaceC2723j = this.f20632s;
            boolean m9023c = AbstractC5444k.m9023c(interfaceC2723j, c2724k);
            InterfaceC9517h interfaceC9517h = this.f20633t;
            if (m9023c) {
                C1656x1 c1656x1 = new C1656x1(3, c5146l0);
                this.f20630q = 1;
            } else {
                C5106Q0 c5106q0 = new C5106Q0(interfaceC9517h, c5146l0, null);
                this.f20630q = 2;
            }
        } else {
            if (i8 != 1 && i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
