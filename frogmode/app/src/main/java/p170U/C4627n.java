package p170U;

import p041E6.C0911j;
import p186V6.InterfaceC5040a;
import p188W.C5136g0;
import p195W6.AbstractC5445l;

/* renamed from: U.n */
/* loaded from: classes3.dex */
public final class C4627n extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f17934n;

    /* renamed from: o */
    public final /* synthetic */ C4632s f17935o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4627n(C4632s c4632s, int i8) {
        super(0);
        this.f17934n = i8;
        this.f17935o = c4632s;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f17934n) {
            case 0:
                return this.f17935o.m7678d();
            case 1:
                C4632s c4632s = this.f17935o;
                return new C0911j(c4632s.m7678d(), c4632s.f17956h.getValue());
            case 2:
                C4632s c4632s2 = this.f17935o;
                Object value = c4632s2.f17960l.getValue();
                if (value != null) {
                    return value;
                }
                float m8386f = c4632s2.f17958j.m8386f();
                boolean isNaN = Float.isNaN(m8386f);
                C5136g0 c5136g0 = c4632s2.f17955g;
                if (isNaN) {
                    return c5136g0.getValue();
                }
                Object value2 = c5136g0.getValue();
                C4590B m7678d = c4632s2.m7678d();
                float m7668d = m7678d.m7668d(value2);
                if (m7668d != m8386f && !Float.isNaN(m7668d)) {
                    if (m7668d < m8386f) {
                        Object m7666b = m7678d.m7666b(m8386f, true);
                        if (m7666b != null) {
                            return m7666b;
                        }
                    } else {
                        Object m7666b2 = m7678d.m7666b(m8386f, false);
                        if (m7666b2 != null) {
                            return m7666b2;
                        }
                    }
                }
                return value2;
            case 3:
                C4632s c4632s3 = this.f17935o;
                float m7668d2 = c4632s3.m7678d().m7668d(c4632s3.f17955g.getValue());
                float m7668d3 = c4632s3.m7678d().m7668d(c4632s3.f17957i.getValue()) - m7668d2;
                float abs = Math.abs(m7668d3);
                float f8 = 1.0f;
                if (!Float.isNaN(abs) && abs > 1.0E-6f) {
                    float m7680f = (c4632s3.m7680f() - m7668d2) / m7668d3;
                    if (m7680f < 1.0E-6f) {
                        f8 = 0.0f;
                    } else if (m7680f <= 0.999999f) {
                        f8 = m7680f;
                    }
                }
                return Float.valueOf(f8);
            default:
                C4632s c4632s4 = this.f17935o;
                Object value3 = c4632s4.f17960l.getValue();
                if (value3 != null) {
                    return value3;
                }
                float m8386f2 = c4632s4.f17958j.m8386f();
                boolean isNaN2 = Float.isNaN(m8386f2);
                C5136g0 c5136g02 = c4632s4.f17955g;
                return !isNaN2 ? c4632s4.m7677c(m8386f2, 0.0f, c5136g02.getValue()) : c5136g02.getValue();
        }
    }
}
