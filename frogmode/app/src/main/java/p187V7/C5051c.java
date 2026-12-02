package p187V7;

import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p169T7.AbstractC4587d;
import p169T7.C4588e;
import p178U7.AbstractC4814i;
import p178U7.C4806a;
import p304j$.util.Objects;

/* renamed from: V7.c */
/* loaded from: classes3.dex */
public final class C5051c implements Iterable, Cloneable {

    /* renamed from: m */
    public int f20461m = 0;

    /* renamed from: n */
    public String[] f20462n = new String[3];

    /* renamed from: o */
    public Object[] f20463o = new Object[3];

    /* renamed from: q */
    public static boolean m8224q(String str) {
        return str.length() > 1 && str.charAt(0) == '/';
    }

    /* renamed from: a */
    public final void m8225a(String str, Serializable serializable) {
        m8226b(this.f20461m + 1);
        String[] strArr = this.f20462n;
        int i8 = this.f20461m;
        strArr[i8] = str;
        this.f20463o[i8] = serializable;
        this.f20461m = i8 + 1;
    }

    /* renamed from: b */
    public final void m8226b(int i8) {
        AbstractC4587d.m7625C(i8 >= this.f20461m);
        String[] strArr = this.f20462n;
        int length = strArr.length;
        if (length >= i8) {
            return;
        }
        int i9 = length >= 3 ? this.f20461m * 2 : 3;
        if (i8 <= i9) {
            i8 = i9;
        }
        this.f20462n = (String[]) Arrays.copyOf(strArr, i8);
        this.f20463o = Arrays.copyOf(this.f20463o, i8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5051c.class != obj.getClass()) {
            return false;
        }
        C5051c c5051c = (C5051c) obj;
        if (this.f20461m != c5051c.f20461m) {
            return false;
        }
        for (int i8 = 0; i8 < this.f20461m; i8++) {
            int m8233o = c5051c.m8233o(this.f20462n[i8]);
            if (m8233o == -1 || !Objects.equals(this.f20463o[i8], c5051c.f20463o[m8233o])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final C5051c clone() {
        try {
            C5051c c5051c = (C5051c) super.clone();
            c5051c.f20461m = this.f20461m;
            c5051c.f20462n = (String[]) Arrays.copyOf(this.f20462n, this.f20461m);
            c5051c.f20463o = Arrays.copyOf(this.f20463o, this.f20461m);
            int m8233o = m8233o("/jsoup.userdata");
            if (m8233o != -1) {
                this.f20463o[m8233o] = new HashMap((Map) this.f20463o[m8233o]);
            }
            return c5051c;
        } catch (CloneNotSupportedException e3) {
            throw new RuntimeException(e3);
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f20463o) + (((this.f20461m * 31) + Arrays.hashCode(this.f20462n)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C5050b(this);
    }

    /* renamed from: j */
    public final String m8228j(String str) {
        Object obj;
        int m8233o = m8233o(str);
        return (m8233o == -1 || (obj = this.f20463o[m8233o]) == null) ? "" : (String) obj;
    }

    /* renamed from: k */
    public final String m8229k(String str) {
        Object obj;
        int m8234p = m8234p(str);
        return (m8234p == -1 || (obj = this.f20463o[m8234p]) == null) ? "" : (String) obj;
    }

    /* renamed from: l */
    public final boolean m8230l(String str) {
        return m8233o(str) != -1;
    }

    /* renamed from: m */
    public final boolean m8231m() {
        return m8230l("/jsoup.userdata");
    }

    /* renamed from: n */
    public final void m8232n(C4806a c4806a, C5055g c5055g) {
        String m8220a;
        int i8 = this.f20461m;
        for (int i9 = 0; i9 < i8; i9++) {
            String str = this.f20462n[i9];
            if (!m8224q(str) && (m8220a = C5049a.m8220a(c5055g.f20469r, str)) != null) {
                C5049a.m8221b(m8220a, (String) this.f20463o[i9], c4806a.m7964a(' '), c5055g);
            }
        }
    }

    /* renamed from: o */
    public final int m8233o(String str) {
        AbstractC4587d.m7631I(str);
        for (int i8 = 0; i8 < this.f20461m; i8++) {
            if (str.equals(this.f20462n[i8])) {
                return i8;
            }
        }
        return -1;
    }

    /* renamed from: p */
    public final int m8234p(String str) {
        AbstractC4587d.m7631I(str);
        for (int i8 = 0; i8 < this.f20461m; i8++) {
            if (str.equalsIgnoreCase(this.f20462n[i8])) {
                return i8;
            }
        }
        return -1;
    }

    /* renamed from: s */
    public final void m8235s(String str, String str2) {
        AbstractC4587d.m7631I(str);
        int m8233o = m8233o(str);
        if (m8233o != -1) {
            this.f20463o[m8233o] = str2;
        } else {
            m8225a(str, str2);
        }
    }

    public final int size() {
        if (this.f20461m == 0) {
            return 0;
        }
        int i8 = 0;
        for (int i9 = 0; i9 < this.f20461m; i9++) {
            if (!m8224q(this.f20462n[i9])) {
                i8++;
            }
        }
        return i8;
    }

    /* renamed from: t */
    public final void m8236t(int i8) {
        int i9 = this.f20461m;
        if (i8 >= i9) {
            throw new C4588e("Must be false");
        }
        int i10 = (i9 - i8) - 1;
        if (i10 > 0) {
            String[] strArr = this.f20462n;
            int i11 = i8 + 1;
            System.arraycopy(strArr, i11, strArr, i8, i10);
            Object[] objArr = this.f20463o;
            System.arraycopy(objArr, i11, objArr, i8, i10);
        }
        int i12 = this.f20461m - 1;
        this.f20461m = i12;
        this.f20462n[i12] = null;
        this.f20463o[i12] = null;
    }

    public final String toString() {
        StringBuilder m7970c = AbstractC4814i.m7970c();
        m8232n(C4806a.m7962e(m7970c), new C5055g());
        return AbstractC4814i.m7980m(m7970c);
    }

    /* renamed from: u */
    public final Map m8237u() {
        int m8233o = m8233o("/jsoup.userdata");
        if (m8233o != -1) {
            return (Map) this.f20463o[m8233o];
        }
        HashMap hashMap = new HashMap();
        m8225a("/jsoup.userdata", hashMap);
        return hashMap;
    }

    /* renamed from: v */
    public final void m8238v(Object obj, String str) {
        if (obj != null || m8230l("/jsoup.userdata")) {
            Map m8237u = m8237u();
            if (obj == null) {
                m8237u.remove(str);
            } else {
                m8237u.put(str, obj);
            }
        }
    }
}
