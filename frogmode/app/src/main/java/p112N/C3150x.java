package p112N;

import p009B0.C0281L;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;

/* renamed from: N.x */
/* loaded from: classes3.dex */
public final class C3150x extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public int f11286o;

    /* renamed from: p */
    public /* synthetic */ Object f11287p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5042c f11288q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3150x(InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11288q = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C3150x) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3150x c3150x = new C3150x(this.f11288q, interfaceC2717d);
        c3150x.f11287p = obj;
        return c3150x;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:7:0x002b -> B:5:0x002e). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object mo5p(java.lang.Object r5) {
        /*
            r4 = this;
            L6.a r0 = p102L6.EnumC2975a.f10724m
            int r1 = r4.f11286o
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r4.f11287p
            B0.L r1 = (p009B0.C0281L) r1
            p174U3.AbstractC4759u.m7881Y(r5)
            goto L2e
        L11:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L19:
            p174U3.AbstractC4759u.m7881Y(r5)
            java.lang.Object r5 = r4.f11287p
            B0.L r5 = (p009B0.C0281L) r5
            r1 = r5
        L21:
            B0.k r5 = p009B0.EnumC0294k.f957m
            r4.f11287p = r1
            r4.f11286o = r2
            java.lang.Object r5 = r1.m614a(r5, r4)
            if (r5 != r0) goto L2e
            return r0
        L2e:
            B0.j r5 = (p009B0.C0293j) r5
            boolean r5 = p181V1.AbstractC4881d.m8080N(r5)
            r5 = r5 ^ r2
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            V6.c r3 = r4.f11288q
            r3.mo350c(r5)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: p112N.C3150x.mo5p(java.lang.Object):java.lang.Object");
    }
}
