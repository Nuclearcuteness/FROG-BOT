package p189W0;

import p129P.AbstractC3489c;
import p195W6.AbstractC5444k;
import p198X0.C5608b;
import p395t2.AbstractC10980c;

/* renamed from: W0.n */
/* loaded from: classes.dex */
public final class C5200n {

    /* renamed from: g */
    public static final C5200n f20940g = new C5200n(false, 0, true, 1, 1, C5608b.f22428o);

    /* renamed from: a */
    public final boolean f20941a;

    /* renamed from: b */
    public final int f20942b;

    /* renamed from: c */
    public final boolean f20943c;

    /* renamed from: d */
    public final int f20944d;

    /* renamed from: e */
    public final int f20945e;

    /* renamed from: f */
    public final C5608b f20946f;

    public C5200n(boolean z8, int i8, boolean z9, int i9, int i10, C5608b c5608b) {
        this.f20941a = z8;
        this.f20942b = i8;
        this.f20943c = z9;
        this.f20944d = i9;
        this.f20945e = i10;
        this.f20946f = c5608b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5200n)) {
            return false;
        }
        C5200n c5200n = (C5200n) obj;
        return this.f20941a == c5200n.f20941a && this.f20942b == c5200n.f20942b && this.f20943c == c5200n.f20943c && this.f20944d == c5200n.f20944d && this.f20945e == c5200n.f20945e && AbstractC5444k.m9023c(this.f20946f, c5200n.f20946f);
    }

    public final int hashCode() {
        return this.f20946f.f22429m.hashCode() + ((((((AbstractC10980c.m17930l(this.f20943c) + (((AbstractC10980c.m17930l(this.f20941a) * 31) + this.f20942b) * 31)) * 31) + this.f20944d) * 31) + this.f20945e) * 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.f20941a + ", capitalization=" + ((Object) C5201o.m8688a(this.f20942b)) + ", autoCorrect=" + this.f20943c + ", keyboardType=" + ((Object) AbstractC3489c.m6479q0(this.f20944d)) + ", imeAction=" + ((Object) C5199m.m8687a(this.f20945e)) + ", platformImeOptions=null, hintLocales=" + this.f20946f + ')';
    }
}
