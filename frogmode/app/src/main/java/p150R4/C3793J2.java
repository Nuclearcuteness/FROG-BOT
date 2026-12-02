package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p359p0.C10516Y;
import p399u.C11191n;

/* renamed from: R4.J2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3793J2 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f13740m;

    /* renamed from: n */
    public final /* synthetic */ C3824R2 f13741n;

    public /* synthetic */ C3793J2(C3824R2 c3824r2, int i8) {
        this.f13740m = i8;
        this.f13741n = c3824r2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f13740m) {
            case 0:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                c10516y.m16936s(((Number) this.f13741n.f13881b.m18567d()).floatValue());
                return C0900B.f3255a;
            case 1:
                AbstractC5444k.m9028h((C11191n) obj, "$this$NavHost");
                C3824R2 c3824r2 = this.f13741n;
                return c3824r2 != null ? c3824r2.m7056b(AbstractC3821Q2.f13875b) : AbstractC3821Q2.f13875b;
            case 2:
                AbstractC5444k.m9028h((C11191n) obj, "$this$NavHost");
                C3824R2 c3824r22 = this.f13741n;
                return c3824r22 != null ? c3824r22.m7055a(AbstractC3821Q2.f13874a) : AbstractC3821Q2.f13874a;
            case 3:
                AbstractC5444k.m9028h((C11191n) obj, "$this$NavHost");
                C3824R2 c3824r23 = this.f13741n;
                return c3824r23 != null ? c3824r23.m7056b(AbstractC3821Q2.f13875b) : AbstractC3821Q2.f13875b;
            default:
                AbstractC5444k.m9028h((C11191n) obj, "$this$NavHost");
                C3824R2 c3824r24 = this.f13741n;
                return c3824r24 != null ? c3824r24.m7055a(AbstractC3821Q2.f13874a) : AbstractC3821Q2.f13874a;
        }
    }
}
