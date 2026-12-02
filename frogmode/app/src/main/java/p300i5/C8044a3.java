package p300i5;

import android.media.AudioManager;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p186V6.InterfaceC5044e;
import p188W.C5128c0;
import p188W.C5132e0;
import p293h7.InterfaceC7631D;

/* renamed from: i5.a3 */
/* loaded from: classes3.dex */
public final class C8044a3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f33834q;

    /* renamed from: r */
    public final /* synthetic */ AudioManager f33835r;

    /* renamed from: s */
    public final /* synthetic */ C5132e0 f33836s;

    /* renamed from: t */
    public final /* synthetic */ C5128c0 f33837t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8044a3(AudioManager audioManager, C5132e0 c5132e0, C5128c0 c5128c0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33835r = audioManager;
        this.f33836s = c5132e0;
        this.f33837t = c5128c0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C8044a3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8044a3(this.f33835r, this.f33836s, this.f33837t, interfaceC2717d);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0020 -> B:5:0x0023). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object mo5p(java.lang.Object r8) {
        /*
            r7 = this;
            L6.a r0 = p102L6.EnumC2975a.f10724m
            int r1 = r7.f33834q
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p174U3.AbstractC4759u.m7881Y(r8)
            goto L23
        Ld:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L15:
            p174U3.AbstractC4759u.m7881Y(r8)
        L18:
            r7.f33834q = r2
            r3 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r8 = p293h7.AbstractC7635F.m13231l(r3, r7)
            if (r8 != r0) goto L23
            return r0
        L23:
            long r3 = java.lang.System.currentTimeMillis()
            float r8 = p300i5.AbstractC8134j3.f34648a
            W.e0 r8 = r7.f33836s
            long r5 = r8.m8391f()
            long r3 = r3 - r5
            r5 = 700(0x2bc, double:3.46E-321)
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 <= 0) goto L18
            android.media.AudioManager r8 = r7.f33835r
            float r8 = p300i5.AbstractC8134j3.m13769i(r8)
            W.c0 r1 = r7.f33837t
            p300i5.AbstractC8134j3.m13763c(r1, r8)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: p300i5.C8044a3.mo5p(java.lang.Object):java.lang.Object");
    }
}
