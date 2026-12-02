package p415w;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: w.h0 */
/* loaded from: classes3.dex */
public final class C11671h0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f49407q;

    /* renamed from: r */
    public final /* synthetic */ C11673i0 f49408r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11671h0(C11673i0 c11673i0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49408r = c11673i0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C11671h0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11671h0(this.f49408r, interfaceC2717d);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0030 -> B:8:0x0021). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0048 -> B:6:0x004b). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object mo5p(java.lang.Object r7) {
        /*
            r6 = this;
            L6.a r0 = p102L6.EnumC2975a.f10724m
            int r1 = r6.f49407q
            r2 = 2
            r3 = 1
            w.i0 r4 = r6.f49408r
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p174U3.AbstractC4759u.m7881Y(r7)
            goto L4b
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            p174U3.AbstractC4759u.m7881Y(r7)
            goto L2e
        L1e:
            p174U3.AbstractC4759u.m7881Y(r7)
        L21:
            j7.e r7 = r4.f49419J
            if (r7 == 0) goto L2e
            r6.f49407q = r3
            java.lang.Object r7 = r7.mo14930d(r6)
            if (r7 != r0) goto L2e
            goto L4a
        L2e:
            w.t0 r7 = r4.f49414E
            if (r7 == 0) goto L21
            w.s r7 = p415w.C11692s.f49507p
            r6.f49407q = r2
            K6.j r1 = r6.f11112n
            p195W6.AbstractC5444k.m9025e(r1)
            W.V r1 = p188W.AbstractC5157r.m8557L(r1)
            B.P r5 = new B.P
            r5.<init>(r7)
            java.lang.Object r7 = r1.mo3548O(r5, r6)
            if (r7 != r0) goto L4b
        L4a:
            return r0
        L4b:
            w.t0 r7 = r4.f49414E
            if (r7 == 0) goto L21
            w.v0 r7 = (p415w.C11699v0) r7
            r7.m18918d()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: p415w.C11671h0.mo5p(java.lang.Object):java.lang.Object");
    }
}
