package p402u2;

import p008B.AbstractC0203L;
import p301i6.AbstractC8321U;
import p301i6.AbstractC8367u;
import p304j$.util.Objects;

/* renamed from: u2.c */
/* loaded from: classes3.dex */
public final class C11231c {

    /* renamed from: a */
    public final String f47724a;

    /* renamed from: b */
    public final int f47725b;

    /* renamed from: c */
    public final String f47726c;

    /* renamed from: d */
    public final int f47727d;

    /* renamed from: e */
    public final int f47728e;

    /* renamed from: f */
    public final String f47729f;

    /* renamed from: g */
    public final String f47730g;

    /* renamed from: h */
    public final String f47731h;

    /* renamed from: i */
    public final AbstractC8321U f47732i;

    /* renamed from: j */
    public final C11230b f47733j;

    public C11231c(C11229a c11229a, AbstractC8321U abstractC8321U, C11230b c11230b) {
        this.f47724a = c11229a.f47711a;
        this.f47725b = c11229a.f47712b;
        this.f47726c = c11229a.f47713c;
        this.f47727d = c11229a.f47714d;
        this.f47729f = c11229a.f47717g;
        this.f47730g = c11229a.f47718h;
        this.f47728e = c11229a.f47716f;
        this.f47731h = c11229a.f47719i;
        this.f47732i = abstractC8321U;
        this.f47733j = c11230b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C11231c.class == obj.getClass()) {
            C11231c c11231c = (C11231c) obj;
            if (this.f47724a.equals(c11231c.f47724a) && this.f47725b == c11231c.f47725b && this.f47726c.equals(c11231c.f47726c) && this.f47727d == c11231c.f47727d && this.f47728e == c11231c.f47728e) {
                AbstractC8321U abstractC8321U = this.f47732i;
                abstractC8321U.getClass();
                if (AbstractC8367u.m13982k(c11231c.f47732i, abstractC8321U) && this.f47733j.equals(c11231c.f47733j) && Objects.equals(this.f47729f, c11231c.f47729f) && Objects.equals(this.f47730g, c11231c.f47730g) && Objects.equals(this.f47731h, c11231c.f47731h)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f47733j.hashCode() + ((this.f47732i.hashCode() + ((((AbstractC0203L.m503d((AbstractC0203L.m503d(217, 31, this.f47724a) + this.f47725b) * 31, 31, this.f47726c) + this.f47727d) * 31) + this.f47728e) * 31)) * 31)) * 31;
        String str = this.f47729f;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f47730g;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f47731h;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }
}
