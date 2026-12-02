package p015B6;

import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5136g0;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p350o0.C10333c;
import p350o0.C10334d;
import p350o0.C10336f;
import p385s0.C10849c;

/* renamed from: B6.b */
/* loaded from: classes3.dex */
public final class C0364b {

    /* renamed from: a */
    public final C5136g0 f1246a;

    /* renamed from: b */
    public final C5136g0 f1247b;

    /* renamed from: c */
    public final C5128c0 f1248c;

    /* renamed from: d */
    public final C5136g0 f1249d;

    /* renamed from: e */
    public boolean f1250e;

    public C0364b() {
        C10333c c10333c = new C10333c(9205357640488583168L);
        C5112U c5112u = C5112U.f20651r;
        this.f1246a = AbstractC5157r.m8564S(c10333c, c5112u);
        this.f1247b = AbstractC5157r.m8564S(new C10336f(9205357640488583168L), c5112u);
        this.f1248c = AbstractC5157r.m8561P(0.0f);
        this.f1249d = AbstractC5157r.m8564S(null, c5112u);
    }

    /* renamed from: a */
    public final C10334d m867a() {
        C5136g0 c5136g0 = this.f1247b;
        if (((C10336f) c5136g0.getValue()).f44147a == 9205357640488583168L || !AbstractC10102f.m16064l0(m869c())) {
            return null;
        }
        return AbstractC10108l.m16111N(m869c(), ((C10336f) c5136g0.getValue()).f44147a);
    }

    /* renamed from: b */
    public final C10849c m868b() {
        return (C10849c) this.f1249d.getValue();
    }

    /* renamed from: c */
    public final long m869c() {
        return ((C10333c) this.f1246a.getValue()).f44133a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HazeArea(");
        sb.append("positionOnScreen=" + C10333c.m16539l(m869c()) + ", ");
        sb.append("size=" + C10336f.m16558h(((C10336f) this.f1247b.getValue()).f44147a) + ", ");
        sb.append("zIndex=" + this.f1248c.m8386f() + ", ");
        sb.append("contentLayer=" + m868b() + ", ");
        sb.append("contentDrawing=" + this.f1250e);
        sb.append(")");
        return sb.toString();
    }
}
