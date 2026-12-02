package p159S4;

import java.util.List;
import p017C.C0396I;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p141Q4.C3699w;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p420w4.C11826u;

/* renamed from: S4.Q1 */
/* loaded from: classes3.dex */
public final class C4105Q1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f15094q;

    /* renamed from: r */
    public /* synthetic */ Object f15095r;

    /* renamed from: s */
    public final /* synthetic */ C0396I f15096s;

    /* renamed from: t */
    public final /* synthetic */ int f15097t;

    /* renamed from: u */
    public final /* synthetic */ int f15098u;

    /* renamed from: v */
    public final /* synthetic */ List f15099v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4105Q1(C0396I c0396i, int i8, int i9, List list, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f15096s = c0396i;
        this.f15097t = i8;
        this.f15098u = i9;
        this.f15099v = list;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4105Q1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4105Q1 c4105q1 = new C4105Q1(this.f15096s, this.f15097t, this.f15098u, this.f15099v, interfaceC2717d);
        c4105q1.f15095r = obj;
        return c4105q1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
    
        if (p188W.AbstractC5157r.m8557L(r1).mo3548O(r6, r5) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003b, code lost:
    
        if (p017C.C0396I.m958j(r6, r5.f15096s, r5) == r0) goto L15;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15094q;
        int i9 = this.f15097t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f15095r;
            int i10 = this.f15098u + i9;
            this.f15095r = interfaceC7631D;
            this.f15094q = 1;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                C3699w c3699w = (C3699w) AbstractC1147p.m2302N0(i9, this.f15099v);
                if (c3699w != null) {
                    if (!c3699w.m6868a()) {
                        c3699w = null;
                    }
                    if (c3699w != null) {
                        try {
                            c3699w.f13422a.m16366b();
                        } catch (Throwable th) {
                            AbstractC4759u.m7903z(th);
                        }
                    }
                }
                return C0900B.f3255a;
            }
            interfaceC7631D = (InterfaceC7631D) this.f15095r;
            AbstractC4759u.m7881Y(obj);
        }
        C11826u c11826u = new C11826u(4);
        this.f15095r = interfaceC7631D;
        this.f15094q = 2;
        InterfaceC2723j interfaceC2723j = this.f11112n;
        AbstractC5444k.m9025e(interfaceC2723j);
    }
}
