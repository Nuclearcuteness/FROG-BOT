package p264e5;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p091K4.C1995A1;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p228a5.C5963W;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p437y4.C12221l1;

/* renamed from: e5.H0 */
/* loaded from: classes3.dex */
public final class C6959H0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f27886q;

    /* renamed from: r */
    public /* synthetic */ Object f27887r;

    /* renamed from: s */
    public final /* synthetic */ C6961I0 f27888s;

    /* renamed from: t */
    public final /* synthetic */ String f27889t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6959H0(InterfaceC2717d interfaceC2717d, C6961I0 c6961i0, String str) {
        super(2, interfaceC2717d);
        this.f27888s = c6961i0;
        this.f27889t = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6959H0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6959H0 c6959h0 = new C6959H0(interfaceC2717d, this.f27888s, this.f27889t);
        c6959h0.f27887r = obj;
        return c6959h0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007b, code lost:
    
        if (r9 == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0037, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(90, r8) == r0) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00aa  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        List list;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f27886q;
        String str = this.f27889t;
        C6961I0 c6961i0 = this.f27888s;
        try {
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f27887r = (InterfaceC7631D) this.f27887r;
            this.f27886q = 1;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m7903z = (List) obj;
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    if (m1988a instanceof CancellationException) {
                        throw m1988a;
                    }
                    m7903z = C1157z.f3959m;
                }
                list = (List) m7903z;
                if (AbstractC5444k.m9023c(AbstractC7049p.m12333E1(c6961i0.m12260k().getQuery()).toString(), str)) {
                    c6961i0.f27928h.m15772i(list);
                }
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        if (c6961i0.f27922b) {
            Collection values = c6961i0.f27924d.values();
            AbstractC5444k.m9027g(values, "<get-values>(...)");
            list = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(AbstractC6904o.m12198A0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(values), new C1995A1(str, 16)), 8), new C5963W(29)));
            if (AbstractC5444k.m9023c(AbstractC7049p.m12333E1(c6961i0.m12260k().getQuery()).toString(), str)) {
            }
            return C0900B.f3255a;
        }
        C12221l1 c12221l1 = c6961i0.f27923c;
        this.f27887r = null;
        this.f27886q = 2;
        obj = c12221l1.m19427d0(str, this);
    }
}
