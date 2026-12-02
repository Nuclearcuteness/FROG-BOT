package p078J;

import p129P.AbstractC3489c;
import p189W0.C5199m;
import p189W0.C5201o;

/* renamed from: J.g0 */
/* loaded from: classes3.dex */
public final class C1858g0 {

    /* renamed from: c */
    public static final C1858g0 f6627c = new C1858g0(0, 127);

    /* renamed from: a */
    public final int f6628a;

    /* renamed from: b */
    public final int f6629b;

    public C1858g0(int i8, int i9) {
        int i10 = (i9 & 1) != 0 ? -1 : 3;
        i8 = (i9 & 8) != 0 ? -1 : i8;
        this.f6628a = i10;
        this.f6629b = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1858g0)) {
            return false;
        }
        C1858g0 c1858g0 = (C1858g0) obj;
        return this.f6628a == c1858g0.f6628a && this.f6629b == c1858g0.f6629b;
    }

    public final int hashCode() {
        return ((this.f6628a * 29791) + this.f6629b) * 29791;
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) C5201o.m8688a(this.f6628a)) + ", autoCorrectEnabled=null, keyboardType=" + ((Object) AbstractC3489c.m6479q0(0)) + ", imeAction=" + ((Object) C5199m.m8687a(this.f6629b)) + ", platformImeOptions=nullshowKeyboardOnFocus=null, hintLocales=null)";
    }
}
