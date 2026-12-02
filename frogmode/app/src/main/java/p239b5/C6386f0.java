package p239b5;

import p009B0.C0281L;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p186V6.InterfaceC5044e;

/* renamed from: b5.f0 */
/* loaded from: classes3.dex */
public final class C6386f0 extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public int f25804o;

    /* renamed from: p */
    public /* synthetic */ Object f25805p;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C6386f0) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6386f0 c6386f0 = new C6386f0(2, interfaceC2717d);
        c6386f0.f25805p = obj;
        return c6386f0;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003c A[LOOP:0: B:6:0x0036->B:8:0x003c, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0029 -> B:5:0x002c). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object mo5p(java.lang.Object r5) {
        /*
            r4 = this;
            L6.a r0 = p102L6.EnumC2975a.f10724m
            int r1 = r4.f25804o
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r4.f25805p
            B0.L r1 = (p009B0.C0281L) r1
            p174U3.AbstractC4759u.m7881Y(r5)
            goto L2c
        L11:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L19:
            p174U3.AbstractC4759u.m7881Y(r5)
            java.lang.Object r5 = r4.f25805p
            B0.L r5 = (p009B0.C0281L) r5
            r1 = r5
        L21:
            r4.f25805p = r1
            r4.f25804o = r2
            java.lang.Object r5 = p005A4.AbstractC0165m.m408t(r1, r4)
            if (r5 != r0) goto L2c
            return r0
        L2c:
            B0.j r5 = (p009B0.C0293j) r5
            java.lang.Object r5 = r5.f953a
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L36:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto L21
            java.lang.Object r3 = r5.next()
            B0.v r3 = (p009B0.C0305v) r3
            r3.m695a()
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: p239b5.C6386f0.mo5p(java.lang.Object):java.lang.Object");
    }
}
