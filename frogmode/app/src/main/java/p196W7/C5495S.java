package p196W7;

import p187V7.C5051c;

/* renamed from: W7.S */
/* loaded from: classes3.dex */
public final class C5495S extends AbstractC5492Q {

    /* renamed from: k */
    public boolean f22215k;

    @Override // p196W7.AbstractC5492Q
    /* renamed from: m */
    public final /* bridge */ /* synthetic */ AbstractC5492Q mo9077f() {
        mo9077f();
        return this;
    }

    @Override // p196W7.AbstractC5492Q, p196W7.AbstractC5497T
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void mo9077f() {
        super.mo9077f();
        this.f22215k = true;
    }

    public final String toString() {
        boolean z8 = this.f22215k;
        String str = z8 ? "<!" : "<?";
        String str2 = z8 ? ">" : "?>";
        C5051c c5051c = this.f22211g;
        if (c5051c == null || c5051c.size() <= 0) {
            return str + m9086n() + str2;
        }
        return str + m9086n() + " " + this.f22211g.toString() + str2;
    }
}
