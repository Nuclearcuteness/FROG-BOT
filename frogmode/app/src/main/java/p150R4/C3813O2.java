package p150R4;

import java.util.Iterator;
import p009B0.AbstractC0277H;
import p009B0.C0281L;
import p009B0.C0293j;
import p009B0.C0304u;
import p009B0.C0305v;
import p009B0.EnumC0294k;
import p018C0.C0430d;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p129P.AbstractC3487a;
import p169T7.AbstractC4587d;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5454u;
import p244c1.AbstractC6463r;
import p244c1.C6462q;
import p293h7.AbstractC7635F;
import p340m7.C10207e;
import p350o0.C10333c;
import p432y.AbstractC11956J;
import p432y.AbstractC12018j1;

/* renamed from: R4.O2 */
/* loaded from: classes3.dex */
public final class C3813O2 extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public Object f13825o;

    /* renamed from: p */
    public C0430d f13826p;

    /* renamed from: q */
    public float f13827q;

    /* renamed from: r */
    public int f13828r;

    /* renamed from: s */
    public int f13829s;

    /* renamed from: t */
    public /* synthetic */ Object f13830t;

    /* renamed from: u */
    public final /* synthetic */ C3824R2 f13831u;

    /* renamed from: v */
    public final /* synthetic */ boolean f13832v;

    /* renamed from: w */
    public final /* synthetic */ boolean f13833w;

    /* renamed from: x */
    public final /* synthetic */ float f13834x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3813O2(C3824R2 c3824r2, boolean z8, boolean z9, float f8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f13831u = c3824r2;
        this.f13832v = z8;
        this.f13833w = z9;
        this.f13834x = f8;
    }

    /* renamed from: s */
    public static final void m7050s(C3824R2 c3824r2, boolean z8, boolean z9, float f8, float f9) {
        float floatValue = ((Number) c3824r2.f13881b.m18567d()).floatValue();
        if (floatValue + f9 >= 0.0f) {
            z8 = z9;
        }
        AbstractC7635F.m13243x(c3824r2.f13880a, null, null, new C3809N2(c3824r2, AbstractC3487a.m6300D((f9 * (z8 ? 0.6f : 0.2f)) + floatValue, -f8, f8), null), 3);
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3813O2) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3813O2 c3813o2 = new C3813O2(this.f13831u, this.f13832v, this.f13833w, this.f13834x, interfaceC2717d);
        c3813o2.f13830t = obj;
        return c3813o2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b3, code lost:
    
        if (r14 != r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x014d, code lost:
    
        if ((r2 < 0.0f) == (r6 == 1)) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x005e, code lost:
    
        if (r11 == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0084  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00b3 -> B:7:0x00b6). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0281L c0281l;
        Object m19206b;
        Object m19183c;
        C0281L c0281l2;
        C5454u c5454u;
        C0305v c0305v;
        C0305v c0305v2;
        float f8;
        C0281L c0281l3;
        C0430d c0430d;
        int i8;
        Object m614a;
        C3824R2 c3824r2;
        C0430d c0430d2;
        Object obj2;
        float f9;
        boolean z8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f13829s;
        C0900B c0900b = C0900B.f3255a;
        int i10 = 3;
        boolean z9 = this.f13833w;
        boolean z10 = this.f13832v;
        C3824R2 c3824r22 = this.f13831u;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            c0281l = (C0281L) this.f13830t;
            this.f13830t = c0281l;
            this.f13829s = 1;
            m19206b = AbstractC12018j1.m19206b(c0281l, (r3 & 1) != 0, EnumC0294k.f958n, this);
        } else if (i9 == 1) {
            c0281l = (C0281L) this.f13830t;
            AbstractC4759u.m7881Y(obj);
            m19206b = obj;
        } else {
            if (i9 != 2) {
                if (i9 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i8 = this.f13828r;
                f8 = this.f13827q;
                c0430d = this.f13826p;
                c0305v2 = (C0305v) this.f13825o;
                c0281l3 = (C0281L) this.f13830t;
                AbstractC4759u.m7881Y(obj);
                m614a = obj;
                Iterator it = ((Iterable) ((C0293j) m614a).f953a).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        c3824r2 = c3824r22;
                        c0430d2 = c0430d;
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    c0430d2 = c0430d;
                    c3824r2 = c3824r22;
                    if (C0304u.m692a(((C0305v) obj2).f973a, c0305v2.f973a)) {
                        break;
                    }
                    c0430d = c0430d2;
                    c3824r22 = c3824r2;
                }
                C0305v c0305v3 = (C0305v) obj2;
                if (c0305v3 != null) {
                    if (c0305v3.f976d) {
                        c0430d = c0430d2;
                        AbstractC4587d.m7640b(c0430d, c0305v3);
                        m7050s(c3824r2, z10, z9, f8, C10333c.m16533f(AbstractC0277H.m607l(c0305v3, false)));
                        c0305v3.m695a();
                        c3824r22 = c3824r2;
                        i10 = 3;
                        EnumC0294k enumC0294k = EnumC0294k.f957m;
                        this.f13830t = c0281l3;
                        this.f13825o = c0305v2;
                        this.f13826p = c0430d;
                        this.f13827q = f8;
                        this.f13828r = i8;
                        this.f13829s = i10;
                        m614a = c0281l3.m614a(enumC0294k, this);
                    } else {
                        i8 = 1;
                    }
                }
                float floatValue = ((Number) c3824r2.f13881b.m18567d()).floatValue();
                if (i8 != 0) {
                    c0430d2.getClass();
                    f9 = C6462q.m11160d(c0430d2.m1029b(AbstractC6463r.m11197q(Float.MAX_VALUE, Float.MAX_VALUE)));
                } else {
                    f9 = 0.0f;
                }
                int i11 = (floatValue >= 0.0f || !z10) ? (floatValue <= 0.0f || !z9) ? 0 : -1 : 1;
                boolean z11 = Math.abs(floatValue) > f8 * 0.18f;
                if (Math.abs(f9) > this.f13834x) {
                    z8 = true;
                }
                z8 = false;
                C10207e c10207e = c3824r2.f13880a;
                if (i11 == 0 || !(z11 || z8)) {
                    AbstractC7635F.m13243x(c10207e, null, null, new C3805M2(c3824r2, null), 3);
                    return c0900b;
                }
                c3824r2.f13882c.m8390g(i11);
                c3824r2.f13883d.mo350c(new Integer(i11));
                AbstractC7635F.m13243x(c10207e, null, null, new C3801L2(c3824r2, null), 3);
                return c0900b;
            }
            c5454u = (C5454u) this.f13825o;
            C0281L c0281l4 = (C0281L) this.f13830t;
            AbstractC4759u.m7881Y(obj);
            c0281l2 = c0281l4;
            m19183c = obj;
            c0305v = (C0305v) m19183c;
            if (c0305v != null) {
                return c0900b;
            }
            float f10 = (int) (c0281l2.f916q.f927I >> 32);
            C0430d c0430d3 = new C0430d();
            AbstractC4587d.m7640b(c0430d3, c0305v);
            m7050s(c3824r22, z10, z9, f10, c5454u.f22110m);
            c0305v2 = c0305v;
            f8 = f10;
            c0281l3 = c0281l2;
            c0430d = c0430d3;
            i8 = 0;
            EnumC0294k enumC0294k2 = EnumC0294k.f957m;
            this.f13830t = c0281l3;
            this.f13825o = c0305v2;
            this.f13826p = c0430d;
            this.f13827q = f8;
            this.f13828r = i8;
            this.f13829s = i10;
            m614a = c0281l3.m614a(enumC0294k2, this);
        }
        C5454u c5454u2 = new C5454u();
        long j8 = ((C0305v) m19206b).f973a;
        C3797K2 c3797k2 = new C3797K2(0, c5454u2);
        this.f13830t = c0281l;
        this.f13825o = c5454u2;
        this.f13829s = 2;
        m19183c = AbstractC11956J.m19183c(c0281l, j8, c3797k2, this);
        if (m19183c != enumC2975a) {
            c0281l2 = c0281l;
            c5454u = c5454u2;
            c0305v = (C0305v) m19183c;
            if (c0305v != null) {
            }
        }
        return enumC2975a;
    }
}
