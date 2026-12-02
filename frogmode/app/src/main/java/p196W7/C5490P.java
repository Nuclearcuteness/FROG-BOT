package p196W7;

import p187V7.C5051c;

/* renamed from: W7.P */
/* loaded from: classes3.dex */
public final class C5490P extends AbstractC5492Q {
    @Override // p196W7.AbstractC5492Q, p196W7.AbstractC5497T
    /* renamed from: m */
    public final AbstractC5492Q mo9077f() {
        super.mo9077f();
        this.f22211g = null;
        return this;
    }

    public final String toString() {
        String str = this.f22210f ? "/>" : ">";
        C5051c c5051c = this.f22211g;
        if (!(c5051c != null) || c5051c.size() <= 0) {
            return "<" + m9086n() + str;
        }
        return "<" + m9086n() + " " + this.f22211g.toString() + str;
    }
}
