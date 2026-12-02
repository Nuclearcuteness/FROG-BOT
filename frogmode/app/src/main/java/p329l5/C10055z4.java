package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: l5.z4 */
/* loaded from: classes3.dex */
public final class C10055z4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f43159q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f43160r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10055z4(InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43160r = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C10055z4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10055z4(this.f43160r, interfaceC2717d);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:7:0x0020 -> B:5:0x0023). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object mo5p(java.lang.Object r6) {
        /*
            r5 = this;
            L6.a r0 = p102L6.EnumC2975a.f10724m
            int r1 = r5.f43159q
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p174U3.AbstractC4759u.m7881Y(r6)
            goto L23
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L15:
            p174U3.AbstractC4759u.m7881Y(r6)
        L18:
            r5.f43159q = r2
            r3 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r6 = p293h7.AbstractC7635F.m13231l(r3, r5)
            if (r6 != r0) goto L23
            return r0
        L23:
            j$.time.LocalDate r6 = p304j$.time.LocalDate.now()
            java.util.List r1 = p329l5.AbstractC9674J4.f40847a
            W.Z r1 = r5.f43160r
            r1.setValue(r6)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: p329l5.C10055z4.mo5p(java.lang.Object):java.lang.Object");
    }
}
