package p380r4;

import android.graphics.drawable.Drawable;
import p195W6.AbstractC5444k;
import p299i4.EnumC7783f;
import p363p4.C10615c;
import p395t2.AbstractC10980c;

/* renamed from: r4.p */
/* loaded from: classes.dex */
public final class C10789p extends AbstractC10782i {

    /* renamed from: a */
    public final Drawable f45951a;

    /* renamed from: b */
    public final C10781h f45952b;

    /* renamed from: c */
    public final EnumC7783f f45953c;

    /* renamed from: d */
    public final C10615c f45954d;

    /* renamed from: e */
    public final String f45955e;

    /* renamed from: f */
    public final boolean f45956f;

    /* renamed from: g */
    public final boolean f45957g;

    public C10789p(Drawable drawable, C10781h c10781h, EnumC7783f enumC7783f, C10615c c10615c, String str, boolean z8, boolean z9) {
        this.f45951a = drawable;
        this.f45952b = c10781h;
        this.f45953c = enumC7783f;
        this.f45954d = c10615c;
        this.f45955e = str;
        this.f45956f = z8;
        this.f45957g = z9;
    }

    @Override // p380r4.AbstractC10782i
    /* renamed from: a */
    public final Drawable mo17335a() {
        return this.f45951a;
    }

    @Override // p380r4.AbstractC10782i
    /* renamed from: b */
    public final C10781h mo17336b() {
        return this.f45952b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10789p)) {
            return false;
        }
        C10789p c10789p = (C10789p) obj;
        if (AbstractC5444k.m9023c(this.f45951a, c10789p.f45951a)) {
            return AbstractC5444k.m9023c(this.f45952b, c10789p.f45952b) && this.f45953c == c10789p.f45953c && AbstractC5444k.m9023c(this.f45954d, c10789p.f45954d) && AbstractC5444k.m9023c(this.f45955e, c10789p.f45955e) && this.f45956f == c10789p.f45956f && this.f45957g == c10789p.f45957g;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f45953c.hashCode() + ((this.f45952b.hashCode() + (this.f45951a.hashCode() * 31)) * 31)) * 31;
        C10615c c10615c = this.f45954d;
        int hashCode2 = (hashCode + (c10615c != null ? c10615c.hashCode() : 0)) * 31;
        String str = this.f45955e;
        return AbstractC10980c.m17930l(this.f45957g) + ((AbstractC10980c.m17930l(this.f45956f) + ((hashCode2 + (str != null ? str.hashCode() : 0)) * 31)) * 31);
    }
}
