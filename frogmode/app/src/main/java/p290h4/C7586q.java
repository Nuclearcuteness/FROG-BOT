package p290h4;

import java.util.Arrays;
import p195W6.AbstractC5444k;
import p281g4.C7494k;
import p349o.AbstractC10303E;
import p363p4.C10615c;
import p380r4.C10781h;
import p395t2.AbstractC10980c;

/* renamed from: h4.q */
/* loaded from: classes.dex */
public final class C7586q {

    /* renamed from: a */
    public final Object f31324a;

    /* renamed from: b */
    public final C7593x f31325b;

    /* renamed from: c */
    public final C7494k f31326c;

    public C7586q(Object obj, C7593x c7593x, C7494k c7494k) {
        this.f31324a = obj;
        this.f31325b = c7593x;
        this.f31326c = c7494k;
    }

    public final boolean equals(Object obj) {
        boolean m9023c;
        if (this != obj) {
            if (obj instanceof C7586q) {
                C7586q c7586q = (C7586q) obj;
                Object obj2 = c7586q.f31324a;
                this.f31325b.getClass();
                Object obj3 = this.f31324a;
                if (obj3 != obj2) {
                    if ((obj3 instanceof C10781h) && (obj2 instanceof C10781h)) {
                        C10781h c10781h = (C10781h) obj3;
                        C10781h c10781h2 = (C10781h) obj2;
                        if (!AbstractC5444k.m9023c(c10781h.f45905a, c10781h2.f45905a) || !c10781h.f45906b.equals(c10781h2.f45906b) || !AbstractC5444k.m9023c(c10781h.f45908d, c10781h2.f45908d) || !AbstractC5444k.m9023c(c10781h.f45909e, c10781h2.f45909e) || c10781h.f45910f != c10781h2.f45910f || !AbstractC5444k.m9023c(c10781h.f45912h, c10781h2.f45912h) || !AbstractC5444k.m9023c(c10781h.f45914j, c10781h2.f45914j) || c10781h.f45916l != c10781h2.f45916l || c10781h.f45917m != c10781h2.f45917m || c10781h.f45918n != c10781h2.f45918n || c10781h.f45919o != c10781h2.f45919o || c10781h.f45920p != c10781h2.f45920p || c10781h.f45921q != c10781h2.f45921q || c10781h.f45922r != c10781h2.f45922r || !c10781h.f45928x.equals(c10781h2.f45928x) || c10781h.f45929y != c10781h2.f45929y || c10781h.f45911g != c10781h2.f45911g || !c10781h.f45930z.equals(c10781h2.f45930z)) {
                            m9023c = false;
                        }
                    } else {
                        m9023c = AbstractC5444k.m9023c(obj3, obj2);
                    }
                    if (m9023c || !this.f31326c.equals(c7586q.f31326c)) {
                    }
                }
                m9023c = true;
                if (m9023c) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        this.f31325b.getClass();
        Object obj = this.f31324a;
        if (obj instanceof C10781h) {
            C10781h c10781h = (C10781h) obj;
            int hashCode = (c10781h.f45906b.hashCode() + (c10781h.f45905a.hashCode() * 31)) * 961;
            C10615c c10615c = c10781h.f45908d;
            int hashCode2 = (hashCode + (c10615c != null ? c10615c.hashCode() : 0)) * 31;
            String str = c10781h.f45909e;
            r3 = c10781h.f45930z.f45950m.hashCode() + ((c10781h.f45911g.hashCode() + ((c10781h.f45929y.hashCode() + ((c10781h.f45928x.hashCode() + ((c10781h.f45922r.hashCode() + ((c10781h.f45921q.hashCode() + ((c10781h.f45920p.hashCode() + ((AbstractC10980c.m17930l(c10781h.f45919o) + ((AbstractC10980c.m17930l(c10781h.f45918n) + ((AbstractC10980c.m17930l(c10781h.f45917m) + ((AbstractC10980c.m17930l(c10781h.f45916l) + ((AbstractC10303E.m16462p((c10781h.f45910f.hashCode() + ((hashCode2 + (str != null ? str.hashCode() : 0)) * 31)) * 961, 31, c10781h.f45912h) + Arrays.hashCode(c10781h.f45914j.f52722m)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        } else if (obj != null) {
            r3 = obj.hashCode();
        }
        return this.f31326c.hashCode() + (r3 * 31);
    }
}
