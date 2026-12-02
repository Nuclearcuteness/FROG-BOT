package p415w;

import android.view.ViewGroup;
import android.view.ViewParent;
import p000A.C0013n;
import p000A.C0015p;
import p041E6.C0900B;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1398o;
import p062H0.C1351G;
import p062H0.C1373b0;
import p062H0.C1411u0;
import p062H0.InterfaceC1415w0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p206Y.C5707d;
import p293h7.InterfaceC7631D;
import p295i0.AbstractC7737p;
import p432y.C11989a;
import p432y.C12026m0;

/* renamed from: w.d */
/* loaded from: classes3.dex */
public final class C11662d extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C0015p f49384q;

    /* renamed from: r */
    public int f49385r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC11676k f49386s;

    /* renamed from: t */
    public final /* synthetic */ long f49387t;

    /* renamed from: u */
    public final /* synthetic */ C0013n f49388u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11662d(AbstractC11676k abstractC11676k, long j8, C0013n c0013n, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49386s = abstractC11676k;
        this.f49387t = j8;
        this.f49388u = c0013n;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11662d) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11662d(this.f49386s, this.f49387t, this.f49388u, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x010d, code lost:
    
        if (r16.f49388u.m7b(r1, r16) == r2) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x010f, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00f9, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(r6, r16) == r2) goto L82;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f1  */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        boolean z8;
        boolean z9;
        C1373b0 c1373b0;
        boolean z10;
        C0015p c0015p;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f49385r;
        AbstractC11676k abstractC11676k = this.f49386s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            abstractC11676k.getClass();
            C11989a c11989a = C12026m0.f50765A;
            AbstractC7737p abstractC7737p = abstractC11676k.f31625m;
            if (!abstractC7737p.f31637y) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            AbstractC7737p abstractC7737p2 = abstractC7737p.f31629q;
            C1351G m3016q = AbstractC1382g.m3016q(abstractC11676k);
            boolean z11 = false;
            loop0: while (m3016q != null) {
                if ((((AbstractC7737p) m3016q.f4651J.f4811f).f31628p & 262144) != 0) {
                    while (abstractC7737p2 != null) {
                        if ((abstractC7737p2.f31627o & 262144) != 0) {
                            AbstractC1398o abstractC1398o = abstractC7737p2;
                            ?? r13 = 0;
                            while (abstractC1398o != 0) {
                                if (abstractC1398o instanceof InterfaceC1415w0) {
                                    InterfaceC1415w0 interfaceC1415w0 = (InterfaceC1415w0) abstractC1398o;
                                    if (c11989a.equals(interfaceC1415w0.mo19q())) {
                                        z11 = z11 || ((C12026m0) interfaceC1415w0).f50766z;
                                        z10 = !z11;
                                    } else {
                                        z10 = true;
                                    }
                                    if (!z10) {
                                        break loop0;
                                    }
                                } else if ((abstractC1398o.f31627o & 262144) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                                    AbstractC7737p abstractC7737p3 = abstractC1398o.f4900A;
                                    int i9 = 0;
                                    abstractC1398o = abstractC1398o;
                                    r13 = r13;
                                    while (abstractC7737p3 != null) {
                                        if ((abstractC7737p3.f31627o & 262144) != 0) {
                                            i9++;
                                            r13 = r13;
                                            if (i9 == 1) {
                                                abstractC1398o = abstractC7737p3;
                                            } else {
                                                if (r13 == 0) {
                                                    r13 = new C5707d(new AbstractC7737p[16]);
                                                }
                                                if (abstractC1398o != 0) {
                                                    r13.m9502b(abstractC1398o);
                                                    abstractC1398o = 0;
                                                }
                                                r13.m9502b(abstractC7737p3);
                                            }
                                        }
                                        abstractC7737p3 = abstractC7737p3.f31630r;
                                        abstractC1398o = abstractC1398o;
                                        r13 = r13;
                                    }
                                    if (i9 == 1) {
                                    }
                                }
                                abstractC1398o = AbstractC1382g.m3003d(r13);
                            }
                        }
                        abstractC7737p2 = abstractC7737p2.f31629q;
                    }
                }
                m3016q = m3016q.m2879s();
                abstractC7737p2 = (m3016q == null || (c1373b0 = m3016q.f4651J) == null) ? null : (C1411u0) c1373b0.f4810e;
            }
            if (!z11) {
                int i10 = AbstractC11706z.f49542b;
                ViewParent parent = AbstractC1382g.m3018s(abstractC11676k).getParent();
                while (parent != null && (parent instanceof ViewGroup)) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    if (viewGroup.shouldDelayChildPressedState()) {
                        z9 = true;
                        break;
                    }
                    parent = viewGroup.getParent();
                }
                z9 = false;
                if (!z9) {
                    z8 = false;
                    if (z8) {
                        long j8 = AbstractC11706z.f49541a;
                        this.f49385r = 1;
                    }
                }
            }
            z8 = true;
            if (z8) {
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0015p = this.f49384q;
                AbstractC4759u.m7881Y(obj);
                abstractC11676k.f49436L = c0015p;
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        c0015p = new C0015p(this.f49387t);
        this.f49384q = c0015p;
        this.f49385r = 2;
    }
}
