package p104M;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p395t2.AbstractC10980c;

/* renamed from: M.i */
/* loaded from: classes.dex */
public final class C2989i {

    /* renamed from: a */
    public final String f10802a;

    /* renamed from: b */
    public String f10803b;

    /* renamed from: c */
    public boolean f10804c = false;

    /* renamed from: d */
    public C2985e f10805d = null;

    public C2989i(String str, String str2) {
        this.f10802a = str;
        this.f10803b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2989i)) {
            return false;
        }
        C2989i c2989i = (C2989i) obj;
        return AbstractC5444k.m9023c(this.f10802a, c2989i.f10802a) && AbstractC5444k.m9023c(this.f10803b, c2989i.f10803b) && this.f10804c == c2989i.f10804c && AbstractC5444k.m9023c(this.f10805d, c2989i.f10805d);
    }

    public final int hashCode() {
        int m17930l = (AbstractC10980c.m17930l(this.f10804c) + AbstractC0203L.m503d(this.f10802a.hashCode() * 31, 31, this.f10803b)) * 31;
        C2985e c2985e = this.f10805d;
        return m17930l + (c2985e == null ? 0 : c2985e.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.f10805d + ", isShowingSubstitution=" + this.f10804c + ')';
    }
}
