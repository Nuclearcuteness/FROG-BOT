package p184V4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: V4.J0 */
/* loaded from: classes3.dex */
public final class C4927J0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f19780q;

    /* renamed from: r */
    public final /* synthetic */ C4954X0 f19781r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4927J0(C4954X0 c4954x0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19781r = c4954x0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C4927J0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4927J0(this.f19781r, interfaceC2717d);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0045  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x004c -> B:5:0x004f). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object mo5p(java.lang.Object r8) {
        /*
            r7 = this;
            L6.a r0 = p102L6.EnumC2975a.f10724m
            int r1 = r7.f19780q
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p174U3.AbstractC4759u.m7881Y(r8)
            goto L4f
        Ld:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L15:
            p174U3.AbstractC4759u.m7881Y(r8)
        L18:
            long r3 = java.lang.System.currentTimeMillis()
            j$.time.ZoneId r8 = p304j$.time.ZoneId.systemDefault()
            j$.time.Instant r1 = p304j$.time.Instant.ofEpochMilli(r3)
            j$.time.ZonedDateTime r1 = r1.atZone(r8)
            j$.time.LocalDate r1 = r1.mo14199c()
            r5 = 1
            j$.time.LocalDate r1 = r1.plusDays(r5)
            j$.time.ZonedDateTime r8 = r1.atStartOfDay(r8)
            j$.time.Instant r8 = r8.toInstant()
            long r5 = r8.toEpochMilli()
            long r5 = r5 - r3
            r3 = 1000(0x3e8, double:4.94E-321)
            int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r8 >= 0) goto L46
            r5 = r3
        L46:
            r7.f19780q = r2
            java.lang.Object r8 = p293h7.AbstractC7635F.m13231l(r5, r7)
            if (r8 != r0) goto L4f
            return r0
        L4f:
            V4.X0 r8 = r7.f19781r
            r1 = 0
            r8.m8206i(r1)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: p184V4.C4927J0.mo5p(java.lang.Object):java.lang.Object");
    }
}
