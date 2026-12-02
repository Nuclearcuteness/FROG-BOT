package p257d5;

import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.AbstractC6201Y;
import java.util.List;
import p050F6.C1119A;
import p050F6.C1157z;
import p133P4.C3530u;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p304j$.time.LocalDate;
import p304j$.time.YearMonth;
import p304j$.time.ZoneId;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p437y4.C12221l1;

/* renamed from: d5.H */
/* loaded from: classes3.dex */
public final class C6862H extends AbstractC6201Y {

    /* renamed from: b */
    public final C12221l1 f27458b;

    /* renamed from: c */
    public final C9528m0 f27459c;

    /* renamed from: d */
    public final C9497U f27460d;

    /* renamed from: e */
    public final C9528m0 f27461e;

    /* renamed from: f */
    public final C9497U f27462f;

    /* renamed from: g */
    public final C5136g0 f27463g;

    /* renamed from: h */
    public final C5136g0 f27464h;

    /* renamed from: i */
    public final C9528m0 f27465i;

    /* renamed from: j */
    public final C9497U f27466j;

    /* renamed from: k */
    public final C9528m0 f27467k;

    /* renamed from: l */
    public final C9497U f27468l;

    /* renamed from: m */
    public C7636F0 f27469m;

    /* renamed from: n */
    public List f27470n;

    /* renamed from: o */
    public C7636F0 f27471o;

    public C6862H() {
        C12221l1 c12221l1 = AbstractC10102f.f43269a;
        if (c12221l1 == null) {
            AbstractC5444k.m9032l("repository");
            throw null;
        }
        this.f27458b = c12221l1;
        C9528m0 m15748b = AbstractC9502Z.m15748b(C3530u.f12819a);
        this.f27459c = m15748b;
        this.f27460d = new C9497U(m15748b);
        Boolean bool = Boolean.FALSE;
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(bool);
        this.f27461e = m15748b2;
        this.f27462f = new C9497U(m15748b2);
        LocalDate now = LocalDate.now(ZoneId.systemDefault());
        C5112U c5112u = C5112U.f20651r;
        this.f27463g = AbstractC5157r.m8564S(now, c5112u);
        this.f27464h = AbstractC5157r.m8564S(YearMonth.from(LocalDate.now(ZoneId.systemDefault())), c5112u);
        C9528m0 m15748b3 = AbstractC9502Z.m15748b(C1119A.f3913m);
        this.f27465i = m15748b3;
        this.f27466j = new C9497U(m15748b3);
        C9528m0 m15748b4 = AbstractC9502Z.m15748b(bool);
        this.f27467k = m15748b4;
        this.f27468l = new C9497U(m15748b4);
        this.f27470n = C1157z.f3959m;
        AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C6860F(false, this, null), 3);
    }

    /* renamed from: e */
    public final LocalDate m12182e() {
        return (LocalDate) this.f27463g.getValue();
    }

    /* renamed from: f */
    public final void m12183f(boolean z8, List list) {
        AbstractC5444k.m9028h(list, "days");
        if (list.isEmpty()) {
            return;
        }
        this.f27470n = list;
        C7636F0 c7636f0 = this.f27469m;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        this.f27469m = AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C6861G(this, list, z8, null), 3);
    }
}
