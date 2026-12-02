package p137Q0;

import p180V0.AbstractC4860i;
import p180V0.C4867p;
import p180V0.C4868q;
import p180V0.C4871t;
import p195W6.AbstractC5444k;
import p198X0.C5608b;
import p235b1.C6299a;
import p235b1.C6312n;
import p244c1.C6446a;
import p244c1.C6460o;
import p244c1.C6461p;
import p271f3.AbstractC7166j;
import p349o.AbstractC10303E;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: Q0.i */
/* loaded from: classes3.dex */
public final class C3628i {

    /* renamed from: a */
    public final C3612H f13160a;

    public C3628i(C3612H c3612h) {
        this.f13160a = c3612h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3628i)) {
            return false;
        }
        C3612H c3612h = this.f13160a;
        C3628i c3628i = (C3628i) obj;
        if (!AbstractC5444k.m9023c(c3612h.f13095a, c3628i.f13160a.f13095a)) {
            return false;
        }
        C3612H c3612h2 = c3628i.f13160a;
        if (!c3612h.f13096b.m6726c(c3612h2.f13096b) || !AbstractC5444k.m9023c(c3612h.f13097c, c3612h2.f13097c) || c3612h.f13098d != c3612h2.f13098d || c3612h.f13099e != c3612h2.f13099e || c3612h.f13100f != c3612h2.f13100f || !AbstractC5444k.m9023c(c3612h.f13101g, c3612h2.f13101g) || c3612h.f13102h != c3612h2.f13102h || c3612h.f13103i != c3612h2.f13103i) {
            return false;
        }
        long j8 = c3612h.f13104j;
        return C6446a.m11061h(j8) == C6446a.m11061h(c3612h2.f13104j) && C6446a.m11060g(j8) == C6446a.m11060g(c3612h2.f13104j);
    }

    public final int hashCode() {
        C3612H c3612h = this.f13160a;
        int hashCode = c3612h.f13095a.hashCode() * 31;
        C3617M c3617m = c3612h.f13096b;
        C3608D c3608d = c3617m.f13123a;
        c3608d.getClass();
        C6461p[] c6461pArr = C6460o.f26003b;
        int m12518l = AbstractC7166j.m12518l(c3608d.f13073b) * 31;
        C4871t c4871t = c3608d.f13074c;
        int i8 = (m12518l + (c4871t != null ? c4871t.f19477m : 0)) * 31;
        C4867p c4867p = c3608d.f13075d;
        int i9 = (i8 + (c4867p != null ? c4867p.f19464a : 0)) * 31;
        C4868q c4868q = c3608d.f13076e;
        int i10 = (i9 + (c4868q != null ? c4868q.f19465a : 0)) * 31;
        AbstractC4860i abstractC4860i = c3608d.f13077f;
        int hashCode2 = (i10 + (abstractC4860i != null ? abstractC4860i.hashCode() : 0)) * 31;
        String str = c3608d.f13078g;
        int m12518l2 = (AbstractC7166j.m12518l(c3608d.f13079h) + ((hashCode2 + (str != null ? str.hashCode() : 0)) * 31)) * 31;
        C6299a c6299a = c3608d.f13080i;
        int floatToIntBits = (m12518l2 + (c6299a != null ? Float.floatToIntBits(c6299a.f25474a) : 0)) * 31;
        C6312n c6312n = c3608d.f13081j;
        int hashCode3 = (floatToIntBits + (c6312n != null ? c6312n.hashCode() : 0)) * 31;
        C5608b c5608b = c3608d.f13082k;
        int hashCode4 = (hashCode3 + (c5608b != null ? c5608b.f22429m.hashCode() : 0)) * 31;
        int i11 = C10548x.f44722j;
        int m17929k = AbstractC10980c.m17929k(hashCode4, c3608d.f13083l, 31);
        C3643x c3643x = c3608d.f13086o;
        int hashCode5 = (c3617m.f13124b.hashCode() + ((m17929k + (c3643x != null ? c3643x.hashCode() : 0)) * 31)) * 31;
        C3644y c3644y = c3617m.f13125c;
        int hashCode6 = (c3612h.f13103i.hashCode() + ((c3612h.f13102h.hashCode() + ((c3612h.f13101g.hashCode() + ((((((AbstractC10303E.m16462p((hashCode5 + (c3644y != null ? c3644y.hashCode() : 0) + hashCode) * 31, 31, c3612h.f13097c) + c3612h.f13098d) * 31) + (c3612h.f13099e ? 1231 : 1237)) * 31) + c3612h.f13100f) * 31)) * 31)) * 31)) * 31;
        long j8 = c3612h.f13104j;
        return C6446a.m11060g(j8) + ((C6446a.m11061h(j8) + hashCode6) * 31);
    }
}
