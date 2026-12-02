package p097L1;

import p041E6.C0900B;
import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5146l0;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p322k7.InterfaceC9524k0;

/* renamed from: L1.c */
/* loaded from: classes3.dex */
public final class C2786c extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f9833q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC2723j f9834r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC9524k0 f9835s;

    /* renamed from: t */
    public final /* synthetic */ C5146l0 f9836t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2786c(InterfaceC2723j interfaceC2723j, InterfaceC9524k0 interfaceC9524k0, C5146l0 c5146l0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9834r = interfaceC2723j;
        this.f9835s = interfaceC9524k0;
        this.f9836t = c5146l0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2786c) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2786c(this.f9834r, this.f9835s, this.f9836t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r5.mo5838b(r7, r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
    
        if (p293h7.AbstractC7635F.m13216H(r1, r7, r6) == r0) goto L17;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f9833q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C2724k c2724k = C2724k.f9706m;
            InterfaceC2723j interfaceC2723j = this.f9834r;
            boolean m9023c = AbstractC5444k.m9023c(interfaceC2723j, c2724k);
            C5146l0 c5146l0 = this.f9836t;
            InterfaceC9524k0 interfaceC9524k0 = this.f9835s;
            if (m9023c) {
                C2784a c2784a = new C2784a(c5146l0, 0);
                this.f9833q = 1;
            } else {
                C2785b c2785b = new C2785b(interfaceC9524k0, c5146l0, null);
                this.f9833q = 2;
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
