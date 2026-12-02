package p029D2;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import p172U1.C4710r0;
import p172U1.C4716u0;
import p172U1.C4718v0;

/* renamed from: D2.l */
/* loaded from: classes3.dex */
public final class C0571l extends C4716u0 {

    /* renamed from: F */
    public final boolean f2009F;

    /* renamed from: G */
    public final boolean f2010G;

    /* renamed from: H */
    public final boolean f2011H;

    /* renamed from: I */
    public final boolean f2012I;

    /* renamed from: J */
    public boolean f2013J;

    /* renamed from: K */
    public final boolean f2014K;

    /* renamed from: L */
    public final boolean f2015L;

    /* renamed from: M */
    public final SparseArray f2016M;

    /* renamed from: N */
    public final SparseBooleanArray f2017N;

    public C0571l(C0572m c0572m) {
        m7815f(c0572m);
        this.f2009F = c0572m.f2038o0;
        this.f2010G = c0572m.f2039p0;
        this.f2011H = c0572m.f2040q0;
        this.f2012I = c0572m.f2041r0;
        this.f2013J = c0572m.f2042s0;
        this.f2014K = c0572m.f2043t0;
        this.f2015L = c0572m.f2044u0;
        SparseArray sparseArray = new SparseArray();
        int i8 = 0;
        while (true) {
            SparseArray sparseArray2 = c0572m.f2045v0;
            if (i8 >= sparseArray2.size()) {
                this.f2016M = sparseArray;
                this.f2017N = c0572m.f2046w0.clone();
                return;
            } else {
                sparseArray.put(sparseArray2.keyAt(i8), new HashMap((Map) sparseArray2.valueAt(i8)));
                i8++;
            }
        }
    }

    @Override // p172U1.C4716u0
    /* renamed from: a */
    public final void mo1390a(C4710r0 c4710r0) {
        this.f18594D.put(c4710r0.f18496a, c4710r0);
    }

    @Override // p172U1.C4716u0
    /* renamed from: b */
    public final C4718v0 mo1391b() {
        return new C0572m(this);
    }

    @Override // p172U1.C4716u0
    /* renamed from: c */
    public final C4716u0 mo1392c() {
        super.mo1392c();
        return this;
    }

    @Override // p172U1.C4716u0
    /* renamed from: d */
    public final C4716u0 mo1393d(int i8) {
        super.mo1393d(i8);
        return this;
    }

    @Override // p172U1.C4716u0
    /* renamed from: e */
    public final C4716u0 mo1394e() {
        super.mo1394e();
        return this;
    }

    @Override // p172U1.C4716u0
    /* renamed from: h */
    public final C4716u0 mo1395h(Set set) {
        super.mo1395h(set);
        return this;
    }

    @Override // p172U1.C4716u0
    /* renamed from: i */
    public final C4716u0 mo1396i() {
        this.f18620y = -3;
        return this;
    }

    @Override // p172U1.C4716u0
    /* renamed from: j */
    public final C4716u0 mo1397j(int i8, int i9) {
        this.f18596a = i8;
        this.f18597b = i9;
        return this;
    }

    @Override // p172U1.C4716u0
    /* renamed from: k */
    public final C4716u0 mo1398k(C4710r0 c4710r0) {
        super.mo1398k(c4710r0);
        return this;
    }

    @Override // p172U1.C4716u0
    /* renamed from: l */
    public final C4716u0 mo1399l(String[] strArr) {
        super.mo1399l(strArr);
        return this;
    }

    @Override // p172U1.C4716u0
    /* renamed from: m */
    public final C4716u0 mo1400m() {
        super.mo1400m();
        return this;
    }

    @Override // p172U1.C4716u0
    /* renamed from: n */
    public final C4716u0 mo1401n(String[] strArr) {
        super.mo1401n(strArr);
        return this;
    }

    @Override // p172U1.C4716u0
    /* renamed from: o */
    public final C4716u0 mo1402o() {
        super.mo1402o();
        return this;
    }

    @Override // p172U1.C4716u0
    /* renamed from: p */
    public final C4716u0 mo1403p(int i8, boolean z8) {
        super.mo1403p(i8, z8);
        return this;
    }

    public C0571l() {
        this.f2016M = new SparseArray();
        this.f2017N = new SparseBooleanArray();
        this.f2009F = true;
        this.f2010G = true;
        this.f2011H = true;
        this.f2012I = true;
        this.f2013J = true;
        this.f2014K = true;
        this.f2015L = true;
    }
}
