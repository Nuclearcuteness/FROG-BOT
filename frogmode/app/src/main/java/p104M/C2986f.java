package p104M;

import p137Q0.C3625f;
import p195W6.AbstractC5444k;
import p395t2.AbstractC10980c;

/* renamed from: M.f */
/* loaded from: classes.dex */
public final class C2986f {

    /* renamed from: a */
    public final C3625f f10781a;

    /* renamed from: b */
    public C3625f f10782b;

    /* renamed from: c */
    public boolean f10783c = false;

    /* renamed from: d */
    public C2984d f10784d = null;

    public C2986f(C3625f c3625f, C3625f c3625f2) {
        this.f10781a = c3625f;
        this.f10782b = c3625f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2986f)) {
            return false;
        }
        C2986f c2986f = (C2986f) obj;
        return AbstractC5444k.m9023c(this.f10781a, c2986f.f10781a) && AbstractC5444k.m9023c(this.f10782b, c2986f.f10782b) && this.f10783c == c2986f.f10783c && AbstractC5444k.m9023c(this.f10784d, c2986f.f10784d);
    }

    public final int hashCode() {
        int m17930l = (AbstractC10980c.m17930l(this.f10783c) + ((this.f10782b.hashCode() + (this.f10781a.hashCode() * 31)) * 31)) * 31;
        C2984d c2984d = this.f10784d;
        return m17930l + (c2984d == null ? 0 : c2984d.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.f10781a) + ", substitution=" + ((Object) this.f10782b) + ", isShowingSubstitution=" + this.f10783c + ", layoutCache=" + this.f10784d + ')';
    }
}
