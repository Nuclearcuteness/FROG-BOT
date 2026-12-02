package p432y;

import p009B0.C0281L;
import p009B0.C0305v;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p111M6.AbstractC3102h;
import p186V6.InterfaceC5044e;

/* renamed from: y.M0 */
/* loaded from: classes3.dex */
public final class C11963M0 extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public long f50546o;

    /* renamed from: p */
    public int f50547p;

    /* renamed from: q */
    public /* synthetic */ Object f50548q;

    /* renamed from: r */
    public final /* synthetic */ C0305v f50549r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11963M0(C0305v c0305v, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50549r = c0305v;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11963M0) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11963M0 c11963m0 = new C11963M0(this.f50549r, interfaceC2717d);
        c11963m0.f50548q = obj;
        return c11963m0;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0048 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003f A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x003d -> B:5:0x0040). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object mo5p(java.lang.Object r9) {
        /*
            r8 = this;
            L6.a r0 = p102L6.EnumC2975a.f10724m
            int r1 = r8.f50547p
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            long r3 = r8.f50546o
            java.lang.Object r1 = r8.f50548q
            B0.L r1 = (p009B0.C0281L) r1
            p174U3.AbstractC4759u.m7881Y(r9)
            goto L40
        L13:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1b:
            p174U3.AbstractC4759u.m7881Y(r9)
            java.lang.Object r9 = r8.f50548q
            B0.L r9 = (p009B0.C0281L) r9
            B0.v r1 = r8.f50549r
            long r3 = r1.f974b
            I0.j1 r1 = r9.m618e()
            r1.getClass()
            r5 = 40
            long r5 = r5 + r3
            r1 = r9
            r3 = r5
        L32:
            r8.f50548q = r1
            r8.f50546o = r3
            r8.f50547p = r2
            r9 = 3
            java.lang.Object r9 = p432y.AbstractC12018j1.m19207c(r1, r8, r9)
            if (r9 != r0) goto L40
            return r0
        L40:
            B0.v r9 = (p009B0.C0305v) r9
            long r5 = r9.f974b
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 < 0) goto L32
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p432y.C11963M0.mo5p(java.lang.Object):java.lang.Object");
    }
}
