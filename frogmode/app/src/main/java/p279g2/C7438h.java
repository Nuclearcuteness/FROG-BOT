package p279g2;

import android.text.TextUtils;
import p008B.AbstractC0203L;
import p129P.AbstractC3489c;
import p172U1.C4711s;

/* renamed from: g2.h */
/* loaded from: classes3.dex */
public final class C7438h {

    /* renamed from: a */
    public final String f30620a;

    /* renamed from: b */
    public final C4711s f30621b;

    /* renamed from: c */
    public final C4711s f30622c;

    /* renamed from: d */
    public final int f30623d;

    /* renamed from: e */
    public final int f30624e;

    public C7438h(String str, C4711s c4711s, C4711s c4711s2, int i8, int i9) {
        AbstractC3489c.m6489z(i8 == 0 || i9 == 0);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.f30620a = str;
        c4711s.getClass();
        this.f30621b = c4711s;
        c4711s2.getClass();
        this.f30622c = c4711s2;
        this.f30623d = i8;
        this.f30624e = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7438h.class == obj.getClass()) {
            C7438h c7438h = (C7438h) obj;
            if (this.f30623d == c7438h.f30623d && this.f30624e == c7438h.f30624e && this.f30620a.equals(c7438h.f30620a) && this.f30621b.equals(c7438h.f30621b) && this.f30622c.equals(c7438h.f30622c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f30622c.hashCode() + ((this.f30621b.hashCode() + AbstractC0203L.m503d((((527 + this.f30623d) * 31) + this.f30624e) * 31, 31, this.f30620a)) * 31);
    }
}
