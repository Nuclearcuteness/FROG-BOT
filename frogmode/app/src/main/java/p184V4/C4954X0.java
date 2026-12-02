package p184V4;

import android.os.SystemClock;
import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.C6184G;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import p039E4.C0812O;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p050F6.C1120B;
import p050F6.C1134c;
import p050F6.C1157z;
import p100L4.C2880c2;
import p119N6.C3208b;
import p133P4.C3530u;
import p133P4.C3531v;
import p140Q3.AbstractC3656a;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6453h;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p304j$.time.LocalDate;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9508c0;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p437y4.C12221l1;

/* renamed from: V4.X0 */
/* loaded from: classes.dex */
public final class C4954X0 extends AbstractC6201Y {

    /* renamed from: b */
    public final C12221l1 f19908b;

    /* renamed from: c */
    public final C9528m0 f19909c;

    /* renamed from: d */
    public final C9497U f19910d;

    /* renamed from: e */
    public final C9528m0 f19911e;

    /* renamed from: f */
    public final C9497U f19912f;

    /* renamed from: g */
    public C7636F0 f19913g;

    /* renamed from: h */
    public long f19914h;

    /* renamed from: i */
    public final C9528m0 f19915i;

    /* renamed from: j */
    public final C9497U f19916j;

    /* renamed from: k */
    public C7636F0 f19917k;

    /* renamed from: l */
    public int f19918l;

    /* renamed from: m */
    public final LinkedHashMap f19919m;

    /* renamed from: n */
    public final C9528m0 f19920n;

    /* renamed from: o */
    public final C9497U f19921o;

    /* renamed from: p */
    public final C9528m0 f19922p;

    /* renamed from: q */
    public final C9497U f19923q;

    /* renamed from: r */
    public final C9528m0 f19924r;

    /* renamed from: s */
    public LocalDate f19925s;

    /* renamed from: t */
    public C7636F0 f19926t;

    /* renamed from: u */
    public final C9528m0 f19927u;

    /* renamed from: v */
    public final C9497U f19928v;

    /* renamed from: w */
    public int f19929w;

    /* renamed from: x */
    public C7636F0 f19930x;

    /* renamed from: y */
    public final C4933M0 f19931y;

    public C4954X0() {
        C12221l1 c12221l1 = AbstractC10102f.f43269a;
        if (c12221l1 == null) {
            AbstractC5444k.m9032l("repository");
            throw null;
        }
        this.f19908b = c12221l1;
        C9528m0 m15748b = AbstractC9502Z.m15748b(C3530u.f12819a);
        this.f19909c = m15748b;
        this.f19910d = new C9497U(m15748b);
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(new C4956Y0());
        this.f19911e = m15748b2;
        this.f19912f = new C9497U(m15748b2);
        C9528m0 m15748b3 = AbstractC9502Z.m15748b(Boolean.FALSE);
        this.f19915i = m15748b3;
        this.f19916j = new C9497U(m15748b3);
        C3208b c3208b = EnumC4915F0.f19697t;
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(c3208b, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0 < 16 ? 16 : m2224c0);
        C1134c c1134c = new C1134c(0, c3208b);
        while (c1134c.hasNext()) {
            Object next = c1134c.next();
            C4931L0 c4931l0 = new C4931L0();
            c4931l0.f19794a = 1;
            c4931l0.f19796c = true;
            linkedHashMap.put(next, c4931l0);
        }
        this.f19919m = linkedHashMap;
        C1120B c1120b = C1120B.f3914m;
        C9528m0 m15748b4 = AbstractC9502Z.m15748b(c1120b);
        this.f19920n = m15748b4;
        this.f19921o = new C9497U(m15748b4);
        C9528m0 m15748b5 = AbstractC9502Z.m15748b(c1120b);
        this.f19922p = m15748b5;
        this.f19923q = new C9497U(m15748b5);
        C9528m0 m15748b6 = AbstractC9502Z.m15748b(C1119A.f3913m);
        this.f19924r = m15748b6;
        C9528m0 m15748b7 = AbstractC9502Z.m15748b(Long.valueOf(AbstractC3656a.m6805l()));
        this.f19927u = m15748b7;
        this.f19928v = AbstractC9502Z.m15762p(AbstractC6453h.m11094n(C0812O.f2922j, m15748b6, C2880c2.f10155P, m15748b7, new C4918G0()), AbstractC6195S.m10581j(this), C9508c0.f40102a, C1157z.f3959m);
        C4933M0 c4933m0 = new C4933M0(0, this);
        this.f19931y = c4933m0;
        m8203f(false);
        m8206i(false);
        C6184G.f24785u.f24791r.mo5282a(c4933m0);
        AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C4924I0(this, null), 3);
        AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C4927J0(this, null), 3);
        AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C4929K0(this, null), 3);
    }

    @Override // androidx.lifecycle.AbstractC6201Y
    /* renamed from: d */
    public final void mo359d() {
        C6184G c6184g = C6184G.f24785u;
        C6184G.f24785u.f24791r.mo5286e(this.f19931y);
    }

    /* renamed from: e */
    public final void m8202e() {
        C7636F0 c7636f0 = this.f19930x;
        if ((c7636f0 == null || !c7636f0.mo13202b()) && (this.f19909c.getValue() instanceof C3531v)) {
            this.f19930x = AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C4937O0(this, null), 3);
        }
    }

    /* renamed from: f */
    public final void m8203f(boolean z8) {
        int i8 = this.f19918l + 1;
        this.f19918l = i8;
        C7636F0 c7636f0 = this.f19917k;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        this.f19917k = AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C4946T0(z8, this, i8, null), 3);
    }

    /* renamed from: g */
    public final void m8204g(EnumC4915F0 enumC4915F0) {
        AbstractC5444k.m9028h(enumC4915F0, "section");
        C4931L0 c4931l0 = (C4931L0) AbstractC1125G.m2222a0(enumC4915F0, this.f19919m);
        if (!c4931l0.f19795b && c4931l0.f19796c && (this.f19909c.getValue() instanceof C3531v)) {
            c4931l0.f19795b = true;
            C9528m0 c9528m0 = this.f19920n;
            LinkedHashSet m2243V = AbstractC1130L.m2243V((Set) c9528m0.getValue(), enumC4915F0);
            c9528m0.getClass();
            c9528m0.m15773k(null, m2243V);
            AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C4948U0(this, c4931l0, enumC4915F0, null), 3);
        }
    }

    /* renamed from: h */
    public final void m8205h(boolean z8) {
        C7636F0 c7636f0 = this.f19913g;
        if (c7636f0 == null || !c7636f0.mo13202b()) {
            if (!z8) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j8 = this.f19914h;
                if (elapsedRealtime - j8 < 300000 && j8 != 0) {
                    return;
                }
            }
            this.f19913g = AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C4950V0(this, null), 3);
        }
    }

    /* renamed from: i */
    public final void m8206i(boolean z8) {
        C7636F0 c7636f0;
        Long valueOf = Long.valueOf(AbstractC3656a.m6805l());
        C9528m0 c9528m0 = this.f19927u;
        c9528m0.getClass();
        c9528m0.m15773k(null, valueOf);
        LocalDate now = LocalDate.now();
        if (z8 && (c7636f0 = this.f19926t) != null) {
            c7636f0.mo13203c(null);
        }
        if (z8 || !AbstractC5444k.m9023c(this.f19925s, now)) {
            C7636F0 c7636f02 = this.f19926t;
            if (c7636f02 == null || !c7636f02.mo13202b()) {
                this.f19926t = AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C4952W0(now, this, z8, null), 3);
            }
        }
    }
}
