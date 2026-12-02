package p415w;

import p000A.C0013n;
import p000A.C0014o;
import p000A.C0015p;
import p000A.C0016q;
import p000A.InterfaceC0011l;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p432y.C12008g0;

/* renamed from: w.e */
/* loaded from: classes3.dex */
public final class C11664e extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public boolean f49390q;

    /* renamed from: r */
    public int f49391r;

    /* renamed from: s */
    public /* synthetic */ Object f49392s;

    /* renamed from: t */
    public final /* synthetic */ C12008g0 f49393t;

    /* renamed from: u */
    public final /* synthetic */ long f49394u;

    /* renamed from: v */
    public final /* synthetic */ C0013n f49395v;

    /* renamed from: w */
    public final /* synthetic */ AbstractC11676k f49396w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11664e(C12008g0 c12008g0, long j8, C0013n c0013n, AbstractC11676k abstractC11676k, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49393t = c12008g0;
        this.f49394u = j8;
        this.f49395v = c0013n;
        this.f49396w = abstractC11676k;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11664e) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11664e c11664e = new C11664e(this.f49393t, this.f49394u, this.f49395v, this.f49396w, interfaceC2717d);
        c11664e.f49392s = obj;
        return c11664e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a4, code lost:
    
        if (r10.m7b(r2, r17) != r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c0, code lost:
    
        if (r10.m7b(r3, r17) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0065, code lost:
    
        if (r9 == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0084  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7692l0 m13243x;
        Object m19204d;
        boolean z8;
        C0016q c0016q;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f49391r;
        AbstractC11676k abstractC11676k = this.f49396w;
        C0013n c0013n = this.f49395v;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            m13243x = AbstractC7635F.m13243x((InterfaceC7631D) this.f49392s, null, null, new C11662d(this.f49396w, this.f49394u, this.f49395v, null), 3);
            this.f49392s = m13243x;
            this.f49391r = 1;
            m19204d = this.f49393t.m19204d(this);
        } else if (i8 == 1) {
            m13243x = (InterfaceC7692l0) this.f49392s;
            AbstractC4759u.m7881Y(obj);
            m19204d = obj;
        } else {
            if (i8 == 2) {
                z8 = this.f49390q;
                AbstractC4759u.m7881Y(obj);
                if (z8) {
                    C0015p c0015p = new C0015p(this.f49394u);
                    C0016q c0016q2 = new C0016q(c0015p);
                    this.f49392s = c0016q2;
                    this.f49391r = 3;
                    if (c0013n.m7b(c0015p, this) != enumC2975a) {
                        c0016q = c0016q2;
                        this.f49392s = null;
                        this.f49391r = 4;
                    }
                    return enumC2975a;
                }
                abstractC11676k.f49436L = null;
                return C0900B.f3255a;
            }
            if (i8 != 3) {
                if (i8 != 4 && i8 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                abstractC11676k.f49436L = null;
                return C0900B.f3255a;
            }
            c0016q = (C0016q) this.f49392s;
            AbstractC4759u.m7881Y(obj);
            this.f49392s = null;
            this.f49391r = 4;
        }
        boolean booleanValue = ((Boolean) m19204d).booleanValue();
        if (!m13243x.mo13202b()) {
            C0015p c0015p2 = abstractC11676k.f49436L;
            if (c0015p2 != null) {
                InterfaceC0011l c0016q3 = booleanValue ? new C0016q(c0015p2) : new C0014o(c0015p2);
                this.f49392s = null;
                this.f49391r = 5;
            }
            abstractC11676k.f49436L = null;
            return C0900B.f3255a;
        }
        this.f49392s = null;
        this.f49390q = booleanValue;
        this.f49391r = 2;
        if (AbstractC7635F.m13229j(m13243x, this) != enumC2975a) {
            z8 = booleanValue;
            if (z8) {
            }
            abstractC11676k.f49436L = null;
            return C0900B.f3255a;
        }
        return enumC2975a;
    }
}
