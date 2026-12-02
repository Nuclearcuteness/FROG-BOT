package p137Q0;

import java.util.List;
import p180V0.InterfaceC4859h;
import p195W6.AbstractC5444k;
import p244c1.C6446a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p271f3.AbstractC7166j;
import p349o.AbstractC10303E;
import p395t2.AbstractC10980c;

/* renamed from: Q0.H */
/* loaded from: classes.dex */
public final class C3612H {

    /* renamed from: a */
    public final C3625f f13095a;

    /* renamed from: b */
    public final C3617M f13096b;

    /* renamed from: c */
    public final List f13097c;

    /* renamed from: d */
    public final int f13098d;

    /* renamed from: e */
    public final boolean f13099e;

    /* renamed from: f */
    public final int f13100f;

    /* renamed from: g */
    public final InterfaceC6447b f13101g;

    /* renamed from: h */
    public final EnumC6458m f13102h;

    /* renamed from: i */
    public final InterfaceC4859h f13103i;

    /* renamed from: j */
    public final long f13104j;

    public C3612H(C3625f c3625f, C3617M c3617m, List list, int i8, boolean z8, int i9, InterfaceC6447b interfaceC6447b, EnumC6458m enumC6458m, InterfaceC4859h interfaceC4859h, long j8) {
        this.f13095a = c3625f;
        this.f13096b = c3617m;
        this.f13097c = list;
        this.f13098d = i8;
        this.f13099e = z8;
        this.f13100f = i9;
        this.f13101g = interfaceC6447b;
        this.f13102h = enumC6458m;
        this.f13103i = interfaceC4859h;
        this.f13104j = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3612H)) {
            return false;
        }
        C3612H c3612h = (C3612H) obj;
        return AbstractC5444k.m9023c(this.f13095a, c3612h.f13095a) && AbstractC5444k.m9023c(this.f13096b, c3612h.f13096b) && AbstractC5444k.m9023c(this.f13097c, c3612h.f13097c) && this.f13098d == c3612h.f13098d && this.f13099e == c3612h.f13099e && this.f13100f == c3612h.f13100f && AbstractC5444k.m9023c(this.f13101g, c3612h.f13101g) && this.f13102h == c3612h.f13102h && AbstractC5444k.m9023c(this.f13103i, c3612h.f13103i) && C6446a.m11055b(this.f13104j, c3612h.f13104j);
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f13104j) + ((this.f13103i.hashCode() + ((this.f13102h.hashCode() + ((this.f13101g.hashCode() + ((((AbstractC10980c.m17930l(this.f13099e) + ((AbstractC10303E.m16462p((this.f13096b.hashCode() + (this.f13095a.hashCode() * 31)) * 31, 31, this.f13097c) + this.f13098d) * 31)) * 31) + this.f13100f) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextLayoutInput(text=");
        sb.append((Object) this.f13095a);
        sb.append(", style=");
        sb.append(this.f13096b);
        sb.append(", placeholders=");
        sb.append(this.f13097c);
        sb.append(", maxLines=");
        sb.append(this.f13098d);
        sb.append(", softWrap=");
        sb.append(this.f13099e);
        sb.append(", overflow=");
        int i8 = this.f13100f;
        sb.append((Object) (i8 == 1 ? "Clip" : i8 == 2 ? "Ellipsis" : i8 == 3 ? "Visible" : "Invalid"));
        sb.append(", density=");
        sb.append(this.f13101g);
        sb.append(", layoutDirection=");
        sb.append(this.f13102h);
        sb.append(", fontFamilyResolver=");
        sb.append(this.f13103i);
        sb.append(", constraints=");
        sb.append((Object) C6446a.m11065l(this.f13104j));
        sb.append(')');
        return sb.toString();
    }
}
