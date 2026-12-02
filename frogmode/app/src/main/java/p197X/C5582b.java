package p197X;

import java.util.ArrayList;
import p062H0.C1412v;
import p129P.AbstractC3487a;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5144k0;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: X.b */
/* loaded from: classes.dex */
public final class C5582b {

    /* renamed from: a */
    public final C5155q f22386a;

    /* renamed from: b */
    public C5581a f22387b;

    /* renamed from: c */
    public boolean f22388c;

    /* renamed from: f */
    public int f22391f;

    /* renamed from: g */
    public int f22392g;

    /* renamed from: l */
    public int f22397l;

    /* renamed from: d */
    public final C1412v f22389d = new C1412v();

    /* renamed from: e */
    public final boolean f22390e = true;

    /* renamed from: h */
    public final C5144k0 f22393h = new C5144k0(1);

    /* renamed from: i */
    public int f22394i = -1;

    /* renamed from: j */
    public int f22395j = -1;

    /* renamed from: k */
    public int f22396k = -1;

    public C5582b(C5155q c5155q, C5581a c5581a) {
        this.f22386a = c5155q;
        this.f22387b = c5581a;
    }

    /* renamed from: a */
    public final void m9231a() {
        m9233c();
        C5144k0 c5144k0 = this.f22393h;
        if (c5144k0.f20693a.isEmpty()) {
            this.f22392g++;
        } else {
            c5144k0.f20693a.remove(r0.size() - 1);
        }
    }

    /* renamed from: b */
    public final void m9232b() {
        Throwable th;
        int i8;
        C5582b c5582b = this;
        int i9 = c5582b.f22392g;
        int i10 = 0;
        if (i9 > 0) {
            C5581a c5581a = c5582b.f22387b;
            c5581a.getClass();
            C5576A c5576a = C5576A.f22369c;
            C5580E c5580e = c5581a.f22385e;
            c5580e.m9230q0(c5576a);
            AbstractC3487a.m6327d0(c5580e, 0, i9);
            int i11 = c5580e.f22383k;
            int i12 = c5576a.f22371a;
            th = null;
            int m9223j0 = C5580E.m9223j0(c5580e, i12);
            i8 = 1;
            int i13 = c5576a.f22372b;
            if (i11 != m9223j0 || c5580e.f22384l != C5580E.m9223j0(c5580e, i13)) {
                StringBuilder sb = new StringBuilder();
                int i14 = 0;
                while (i14 < i12) {
                    int i15 = i12;
                    if (((1 << i14) & c5580e.f22383k) != 0) {
                        if (i10 > 0) {
                            sb.append(", ");
                        }
                        sb.append(c5576a.mo9193b(i14));
                        i10++;
                    }
                    i14++;
                    i12 = i15;
                }
                String sb2 = sb.toString();
                StringBuilder m8451v = AbstractC5147m.m8451v(sb2, "StringBuilder().apply(builderAction).toString()");
                int i16 = 0;
                int i17 = 0;
                while (i17 < i13) {
                    int i18 = i13;
                    if (((1 << i17) & c5580e.f22384l) != 0) {
                        if (i10 > 0) {
                            m8451v.append(", ");
                        }
                        m8451v.append(c5576a.mo9194c(i17));
                        i16++;
                    }
                    i17++;
                    i13 = i18;
                }
                String sb3 = m8451v.toString();
                AbstractC5444k.m9027g(sb3, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb4 = new StringBuilder("Error while pushing ");
                sb4.append(c5576a);
                sb4.append(". Not all arguments were provided. Missing ");
                AbstractC5147m.m8425D(sb4, i10, " int arguments (", sb2, ") and ");
                AbstractC5147m.m8429H(sb4, i16, " object arguments (", sb3, ").");
                throw null;
            }
            c5582b.f22392g = 0;
        } else {
            th = null;
            i8 = 1;
            c5582b = this;
        }
        C5144k0 c5144k0 = c5582b.f22393h;
        if (c5144k0.f20693a.isEmpty()) {
            return;
        }
        C5581a c5581a2 = c5582b.f22387b;
        ArrayList arrayList = c5144k0.f20693a;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i19 = 0; i19 < size; i19++) {
            objArr[i19] = arrayList.get(i19);
        }
        c5581a2.getClass();
        if (size != 0) {
            C5587g c5587g = C5587g.f22403c;
            C5580E c5580e2 = c5581a2.f22385e;
            c5580e2.m9230q0(c5587g);
            AbstractC3487a.m6329e0(c5580e2, 0, objArr);
            int i20 = c5580e2.f22383k;
            int i21 = c5587g.f22371a;
            int m9223j02 = C5580E.m9223j0(c5580e2, i21);
            int i22 = c5587g.f22372b;
            if (i20 != m9223j02 || c5580e2.f22384l != C5580E.m9223j0(c5580e2, i22)) {
                StringBuilder sb5 = new StringBuilder();
                int i23 = 0;
                for (int i24 = 0; i24 < i21; i24++) {
                    if (((i8 << i24) & c5580e2.f22383k) != 0) {
                        if (i23 > 0) {
                            sb5.append(", ");
                        }
                        sb5.append(c5587g.mo9193b(i24));
                        i23++;
                    }
                }
                String sb6 = sb5.toString();
                StringBuilder m8451v2 = AbstractC5147m.m8451v(sb6, "StringBuilder().apply(builderAction).toString()");
                int i25 = 0;
                int i26 = 0;
                while (i25 < i22) {
                    int i27 = i22;
                    if (((i8 << i25) & c5580e2.f22384l) != 0) {
                        if (i23 > 0) {
                            m8451v2.append(", ");
                        }
                        m8451v2.append(c5587g.mo9194c(i25));
                        i26++;
                    }
                    i25++;
                    i22 = i27;
                }
                String sb7 = m8451v2.toString();
                AbstractC5444k.m9027g(sb7, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb8 = new StringBuilder("Error while pushing ");
                sb8.append(c5587g);
                sb8.append(". Not all arguments were provided. Missing ");
                AbstractC5147m.m8425D(sb8, i23, " int arguments (", sb6, ") and ");
                AbstractC5147m.m8429H(sb8, i26, " object arguments (", sb7, ").");
                throw th;
            }
        }
        arrayList.clear();
    }

    /* renamed from: c */
    public final void m9233c() {
        int i8 = this.f22397l;
        if (i8 > 0) {
            int i9 = this.f22394i;
            if (i9 >= 0) {
                m9232b();
                C5581a c5581a = this.f22387b;
                c5581a.getClass();
                C5600t c5600t = C5600t.f22420c;
                C5580E c5580e = c5581a.f22385e;
                c5580e.m9230q0(c5600t);
                AbstractC3487a.m6327d0(c5580e, 0, i9);
                AbstractC3487a.m6327d0(c5580e, 1, i8);
                int i10 = c5580e.f22383k;
                int i11 = c5600t.f22371a;
                int m9223j0 = C5580E.m9223j0(c5580e, i11);
                int i12 = c5600t.f22372b;
                if (i10 != m9223j0 || c5580e.f22384l != C5580E.m9223j0(c5580e, i12)) {
                    StringBuilder sb = new StringBuilder();
                    int i13 = 0;
                    int i14 = 0;
                    while (i13 < i11) {
                        int i15 = i11;
                        if (((1 << i13) & c5580e.f22383k) != 0) {
                            if (i14 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c5600t.mo9193b(i13));
                            i14++;
                        }
                        i13++;
                        i11 = i15;
                    }
                    String sb2 = sb.toString();
                    StringBuilder m8451v = AbstractC5147m.m8451v(sb2, "StringBuilder().apply(builderAction).toString()");
                    int i16 = 0;
                    int i17 = 0;
                    while (i17 < i12) {
                        int i18 = i12;
                        if (((1 << i17) & c5580e.f22384l) != 0) {
                            if (i14 > 0) {
                                m8451v.append(", ");
                            }
                            m8451v.append(c5600t.mo9194c(i17));
                            i16++;
                        }
                        i17++;
                        i12 = i18;
                    }
                    String sb3 = m8451v.toString();
                    AbstractC5444k.m9027g(sb3, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                    sb4.append(c5600t);
                    sb4.append(". Not all arguments were provided. Missing ");
                    AbstractC5147m.m8425D(sb4, i14, " int arguments (", sb2, ") and ");
                    AbstractC5147m.m8429H(sb4, i16, " object arguments (", sb3, ").");
                    throw null;
                }
                this.f22394i = -1;
            } else {
                int i19 = this.f22396k;
                int i20 = this.f22395j;
                m9232b();
                C5581a c5581a2 = this.f22387b;
                c5581a2.getClass();
                C5597q c5597q = C5597q.f22417c;
                C5580E c5580e2 = c5581a2.f22385e;
                c5580e2.m9230q0(c5597q);
                AbstractC3487a.m6327d0(c5580e2, 1, i19);
                AbstractC3487a.m6327d0(c5580e2, 0, i20);
                AbstractC3487a.m6327d0(c5580e2, 2, i8);
                int i21 = c5580e2.f22383k;
                int i22 = c5597q.f22371a;
                int m9223j02 = C5580E.m9223j0(c5580e2, i22);
                int i23 = c5597q.f22372b;
                if (i21 != m9223j02 || c5580e2.f22384l != C5580E.m9223j0(c5580e2, i23)) {
                    int i24 = 0;
                    StringBuilder sb5 = new StringBuilder();
                    for (int i25 = 0; i25 < i22; i25++) {
                        if (((1 << i25) & c5580e2.f22383k) != 0) {
                            if (i24 > 0) {
                                sb5.append(", ");
                            }
                            sb5.append(c5597q.mo9193b(i25));
                            i24++;
                        }
                    }
                    String sb6 = sb5.toString();
                    StringBuilder m8451v2 = AbstractC5147m.m8451v(sb6, "StringBuilder().apply(builderAction).toString()");
                    int i26 = 0;
                    int i27 = 0;
                    while (i26 < i23) {
                        int i28 = i23;
                        if (((1 << i26) & c5580e2.f22384l) != 0) {
                            if (i24 > 0) {
                                m8451v2.append(", ");
                            }
                            m8451v2.append(c5597q.mo9194c(i26));
                            i27++;
                        }
                        i26++;
                        i23 = i28;
                    }
                    String sb7 = m8451v2.toString();
                    AbstractC5444k.m9027g(sb7, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb8 = new StringBuilder("Error while pushing ");
                    sb8.append(c5597q);
                    sb8.append(". Not all arguments were provided. Missing ");
                    AbstractC5147m.m8425D(sb8, i24, " int arguments (", sb6, ") and ");
                    AbstractC5147m.m8429H(sb8, i27, " object arguments (", sb7, ").");
                    throw null;
                }
                this.f22395j = -1;
                this.f22396k = -1;
            }
            this.f22397l = 0;
        }
    }

    /* renamed from: d */
    public final void m9234d(boolean z8) {
        C5155q c5155q = this.f22386a;
        int i8 = z8 ? c5155q.f20730F.f20527i : c5155q.f20730F.f20525g;
        int i9 = i8 - this.f22391f;
        if (!(i9 >= 0)) {
            AbstractC5157r.m8546A("Tried to seek backward");
            throw null;
        }
        if (i9 > 0) {
            C5581a c5581a = this.f22387b;
            c5581a.getClass();
            C5584d c5584d = C5584d.f22400c;
            C5580E c5580e = c5581a.f22385e;
            c5580e.m9230q0(c5584d);
            AbstractC3487a.m6327d0(c5580e, 0, i9);
            int i10 = c5580e.f22383k;
            int i11 = c5584d.f22371a;
            int m9223j0 = C5580E.m9223j0(c5580e, i11);
            int i12 = c5584d.f22372b;
            if (i10 == m9223j0 && c5580e.f22384l == C5580E.m9223j0(c5580e, i12)) {
                this.f22391f = i8;
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i13 = 0;
            for (int i14 = 0; i14 < i11; i14++) {
                if (((1 << i14) & c5580e.f22383k) != 0) {
                    if (i13 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c5584d.mo9193b(i14));
                    i13++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder m8451v = AbstractC5147m.m8451v(sb2, "StringBuilder().apply(builderAction).toString()");
            int i15 = 0;
            for (int i16 = 0; i16 < i12; i16++) {
                if (((1 << i16) & c5580e.f22384l) != 0) {
                    if (i13 > 0) {
                        m8451v.append(", ");
                    }
                    m8451v.append(c5584d.mo9194c(i16));
                    i15++;
                }
            }
            String sb3 = m8451v.toString();
            AbstractC5444k.m9027g(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(c5584d);
            sb4.append(". Not all arguments were provided. Missing ");
            AbstractC5147m.m8425D(sb4, i13, " int arguments (", sb2, ") and ");
            AbstractC5147m.m8429H(sb4, i15, " object arguments (", sb3, ").");
            throw null;
        }
    }

    /* renamed from: e */
    public final void m9235e(int i8, int i9) {
        if (i9 > 0) {
            if (!(i8 >= 0)) {
                AbstractC5157r.m8546A("Invalid remove index " + i8);
                throw null;
            }
            if (this.f22394i == i8) {
                this.f22397l += i9;
                return;
            }
            m9233c();
            this.f22394i = i8;
            this.f22397l = i9;
        }
    }
}
