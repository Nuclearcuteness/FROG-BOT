package p184V4;

import p017C.C0396I;
import p041E6.C0900B;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p247c4.C6505n;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;
import p420w4.C11826u;

/* renamed from: V4.C1 */
/* loaded from: classes3.dex */
public final class C4907C1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f19655q;

    /* renamed from: r */
    public /* synthetic */ Object f19656r;

    /* renamed from: s */
    public final /* synthetic */ C0396I f19657s;

    /* renamed from: t */
    public final /* synthetic */ C10257p f19658t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4907C1(C0396I c0396i, C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19657s = c0396i;
        this.f19658t = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4907C1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4907C1 c4907c1 = new C4907C1(this.f19657s, this.f19658t, interfaceC2717d);
        c4907c1.f19656r = obj;
        return c4907c1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
    
        if (p188W.AbstractC5157r.m8557L(r2).mo3548O(r6, r5) == r1) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003b, code lost:
    
        if (r5.f19657s.m964f(0, 0, r5) == r1) goto L15;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        Object m7903z;
        C0900B c0900b = C0900B.f3255a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f19655q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f19656r;
            this.f19656r = interfaceC7631D;
            this.f19655q = 1;
            C6505n c6505n = C0396I.f1340x;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                try {
                    this.f19658t.m16366b();
                    m7903z = c0900b;
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t("TvHome hero unreachable from rail", m1988a);
                }
                return c0900b;
            }
            interfaceC7631D = (InterfaceC7631D) this.f19656r;
            AbstractC4759u.m7881Y(obj);
        }
        C11826u c11826u = new C11826u(4);
        this.f19656r = interfaceC7631D;
        this.f19655q = 2;
        InterfaceC2723j interfaceC2723j = this.f11112n;
        AbstractC5444k.m9025e(interfaceC2723j);
    }
}
