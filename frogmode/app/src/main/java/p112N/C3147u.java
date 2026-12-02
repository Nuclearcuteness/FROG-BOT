package p112N;

import p003A2.C0047P;
import p009B0.C0281L;
import p009B0.C0293j;
import p009B0.C0305v;
import p020C2.C0445e;
import p041E6.C0900B;
import p078J.InterfaceC1886u0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5044e;

/* renamed from: N.u */
/* loaded from: classes3.dex */
public final class C3147u extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public int f11272o;

    /* renamed from: p */
    public /* synthetic */ Object f11273p;

    /* renamed from: q */
    public final /* synthetic */ C0445e f11274q;

    /* renamed from: r */
    public final /* synthetic */ C0047P f11275r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC1886u0 f11276s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3147u(C0445e c0445e, C0047P c0047p, InterfaceC1886u0 interfaceC1886u0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11274q = c0445e;
        this.f11275r = c0047p;
        this.f11276s = interfaceC1886u0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3147u) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3147u c3147u = new C3147u(this.f11274q, this.f11275r, this.f11276s, interfaceC2717d);
        c3147u.f11273p = obj;
        return c3147u;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        if (p181V1.AbstractC4881d.m8101e(r1, r9.f11274q, r9.f11275r, r10, r9) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
    
        if (p181V1.AbstractC4881d.m8102f(r1, r9.f11276s, r10, r9) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0034, code lost:
    
        if (r10 == r0) goto L32;
     */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, java.util.List] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0281L c0281l;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f11272o;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c0281l = (C0281L) this.f11273p;
            this.f11273p = c0281l;
            this.f11272o = 1;
            obj = AbstractC4881d.m8097c(c0281l, this);
        } else {
            if (i8 != 1) {
                if (i8 != 2 && i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return C0900B.f3255a;
            }
            c0281l = (C0281L) this.f11273p;
            AbstractC4759u.m7881Y(obj);
        }
        C0293j c0293j = (C0293j) obj;
        if (AbstractC4881d.m8080N(c0293j) && (c0293j.f955c & 33) != 0) {
            ?? r22 = c0293j.f953a;
            int size = r22.size();
            for (int i9 = 0; i9 < size; i9++) {
                if (!((C0305v) r22.get(i9)).m706m()) {
                }
            }
            this.f11273p = null;
            this.f11272o = 2;
        }
        if (!AbstractC4881d.m8080N(c0293j)) {
            this.f11273p = null;
            this.f11272o = 3;
        }
        return C0900B.f3255a;
    }
}
