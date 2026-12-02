package p003A2;

import p172U1.AbstractC4706p0;
import p172U1.C4700m0;
import p172U1.C4704o0;
import p304j$.util.Objects;

/* renamed from: A2.A */
/* loaded from: classes3.dex */
public final class C0028A extends AbstractC0101w {

    /* renamed from: h */
    public static final Object f50h = new Object();

    /* renamed from: f */
    public final Object f51f;

    /* renamed from: g */
    public final Object f52g;

    public C0028A(AbstractC4706p0 abstractC4706p0, Object obj, Object obj2) {
        super(abstractC4706p0);
        this.f51f = obj;
        this.f52g = obj2;
    }

    @Override // p003A2.AbstractC0101w, p172U1.AbstractC4706p0
    /* renamed from: b */
    public final int mo37b(Object obj) {
        Object obj2;
        if (f50h.equals(obj) && (obj2 = this.f52g) != null) {
            obj = obj2;
        }
        return this.f377e.mo37b(obj);
    }

    @Override // p003A2.AbstractC0101w, p172U1.AbstractC4706p0
    /* renamed from: f */
    public final C4700m0 mo38f(int i8, C4700m0 c4700m0, boolean z8) {
        this.f377e.mo38f(i8, c4700m0, z8);
        if (Objects.equals(c4700m0.f18396b, this.f52g) && z8) {
            c4700m0.f18396b = f50h;
        }
        return c4700m0;
    }

    @Override // p003A2.AbstractC0101w, p172U1.AbstractC4706p0
    /* renamed from: l */
    public final Object mo39l(int i8) {
        Object mo39l = this.f377e.mo39l(i8);
        return Objects.equals(mo39l, this.f52g) ? f50h : mo39l;
    }

    @Override // p003A2.AbstractC0101w, p172U1.AbstractC4706p0
    /* renamed from: m */
    public final C4704o0 mo40m(int i8, C4704o0 c4704o0, long j8) {
        this.f377e.mo40m(i8, c4704o0, j8);
        if (Objects.equals(c4704o0.f18426a, this.f51f)) {
            c4704o0.f18426a = C4704o0.f18416q;
        }
        return c4704o0;
    }
}
