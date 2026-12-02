package p441z;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p195W6.C5454u;

/* renamed from: z.e */
/* loaded from: classes3.dex */
public final class C12282e extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f51882n;

    /* renamed from: o */
    public final /* synthetic */ C5454u f51883o;

    /* renamed from: p */
    public final /* synthetic */ AbstractC5445l f51884p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C12282e(C5454u c5454u, InterfaceC5042c interfaceC5042c, int i8) {
        super(1);
        this.f51882n = i8;
        switch (i8) {
            case 1:
                this.f51883o = c5454u;
                this.f51884p = (AbstractC5445l) interfaceC5042c;
                super(1);
                break;
            default:
                this.f51883o = c5454u;
                this.f51884p = (AbstractC5445l) interfaceC5042c;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r0v4, types: [V6.c, W6.l] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f51882n) {
            case 0:
                float floatValue = ((Number) obj).floatValue();
                C5454u c5454u = this.f51883o;
                float f8 = c5454u.f22110m - floatValue;
                c5454u.f22110m = f8;
                this.f51884p.mo350c(Float.valueOf(f8));
                break;
            default:
                float floatValue2 = ((Number) obj).floatValue();
                C5454u c5454u2 = this.f51883o;
                float f9 = c5454u2.f22110m - floatValue2;
                c5454u2.f22110m = f9;
                this.f51884p.mo350c(Float.valueOf(f9));
                break;
        }
        return C0900B.f3255a;
    }
}
