package p187V7;

import android.support.v4.media.session.C6062z;
import p153R7.AbstractC4002a;
import p159S4.AbstractC4069E1;
import p178U7.AbstractC4814i;
import p178U7.C4806a;
import p196W7.C5470F;
import p196W7.C5472G;
import p196W7.C5514b;

/* renamed from: V7.h */
/* loaded from: classes3.dex */
public final class C5056h extends C5060l {

    /* renamed from: v */
    public C5055g f20470v;

    /* renamed from: w */
    public C5470F f20471w;

    /* renamed from: x */
    public int f20472x;

    public C5056h(String str, String str2, C5470F c5470f) {
        super(new C5472G("#root", C4806a.m7961d("#root"), str), str2, null);
        this.f20470v = new C5055g();
        this.f20472x = 1;
        this.f20471w = c5470f;
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: C */
    public final String mo8245C() {
        StringBuilder m7970c = AbstractC4814i.m7970c();
        AbstractC5065q m8296s = m8296s();
        if (m8296s != null) {
            C6062z m10066U = C6062z.m10066U(m8296s, C4806a.m7962e(m7970c));
            while (m8296s != null) {
                AbstractC4069E1.m7223i(m10066U, m8296s);
                m8296s = m8296s.m8300x();
            }
        }
        String m7980m = AbstractC4814i.m7980m(m7970c);
        return AbstractC4002a.m7183y(this).f20466o ? m7980m.trim() : m7980m;
    }

    /* renamed from: d0 */
    public final C5060l m8247d0() {
        C5060l m8263Y = m8263Y();
        while (true) {
            if (m8263Y == null) {
                m8263Y = m8258R("html");
                break;
            }
            if (m8263Y.m8298v("html")) {
                break;
            }
            m8263Y = m8263Y.m8299w();
        }
        for (C5060l m8263Y2 = m8263Y.m8263Y(); m8263Y2 != null; m8263Y2 = m8263Y2.m8299w()) {
            if (m8263Y2.m8298v("body") || m8263Y2.m8298v("frameset")) {
                return m8263Y2;
            }
        }
        return m8263Y.m8258R("body");
    }

    @Override // p187V7.C5060l, p187V7.AbstractC5065q
    /* renamed from: e0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C5056h mo8241n() {
        C5056h c5056h = (C5056h) super.mo8241n();
        C5051c c5051c = this.f20480r;
        if (c5051c != null) {
            c5056h.f20480r = c5051c.clone();
        }
        c5056h.f20470v = this.f20470v.clone();
        return c5056h;
    }

    @Override // p187V7.C5060l, p187V7.AbstractC5065q
    /* renamed from: y */
    public final String mo8242y() {
        return "#document";
    }

    public C5056h() {
        this("");
    }

    public C5056h(String str) {
        this("http://www.w3.org/1999/xhtml", str, new C5470F(new C5514b()));
    }
}
