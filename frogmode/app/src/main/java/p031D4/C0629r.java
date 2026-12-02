package p031D4;

import p128O7.C3483h;
import p313j7.C8947e;
import p449z7.AbstractC12474H;
import p449z7.C12476J;

/* renamed from: D4.r */
/* loaded from: classes3.dex */
public final class C0629r extends AbstractC12474H {

    /* renamed from: a */
    public final /* synthetic */ C0633v f2232a;

    public C0629r(C0633v c0633v) {
        this.f2232a = c0633v;
    }

    /* renamed from: o */
    public final void m1482o(C3483h c3483h, int i8, String str) {
        this.f2232a.f2246c.mo14943s(new C0625n(i8, str));
    }

    /* renamed from: p */
    public final void m1483p(C3483h c3483h, int i8, String str) {
        this.f2232a.f2246c.mo14943s(new C0625n(i8, str));
    }

    /* renamed from: q */
    public final void m1484q(C3483h c3483h, Exception exc, C12476J c12476j) {
        if (c12476j != null) {
            c12476j.close();
        }
        C8947e c8947e = this.f2232a.f2246c;
        int i8 = c12476j != null ? c12476j.f52603p : 4000;
        String message = exc.getMessage();
        if (message == null) {
            message = "failure";
        }
        c8947e.mo14943s(new C0625n(i8, message));
    }

    /* renamed from: r */
    public final void m1485r(C3483h c3483h, String str) {
        this.f2232a.f2246c.mo14943s(new C0626o(str));
    }
}
