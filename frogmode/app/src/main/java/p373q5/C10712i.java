package p373q5;

import android.util.Base64;
import java.util.Arrays;
import p335m2.C10127h;
import p347n5.EnumC10297c;

/* renamed from: q5.i */
/* loaded from: classes3.dex */
public final class C10712i {

    /* renamed from: a */
    public final String f45627a;

    /* renamed from: b */
    public final byte[] f45628b;

    /* renamed from: c */
    public final EnumC10297c f45629c;

    public C10712i(String str, byte[] bArr, EnumC10297c enumC10297c) {
        this.f45627a = str;
        this.f45628b = bArr;
        this.f45629c = enumC10297c;
    }

    /* renamed from: a */
    public static C10127h m17192a() {
        C10127h c10127h = new C10127h(6);
        c10127h.f43376p = EnumC10297c.f43957m;
        return c10127h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C10712i) {
            C10712i c10712i = (C10712i) obj;
            if (this.f45627a.equals(c10712i.f45627a) && Arrays.equals(this.f45628b, c10712i.f45628b) && this.f45629c.equals(c10712i.f45629c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f45627a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f45628b)) * 1000003) ^ this.f45629c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.f45628b;
        return "TransportContext(" + this.f45627a + ", " + this.f45629c + ", " + (bArr == null ? "" : Base64.encodeToString(bArr, 2)) + ")";
    }
}
