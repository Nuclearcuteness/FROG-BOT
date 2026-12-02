package p402u2;

import java.util.regex.Pattern;
import p008B.AbstractC0203L;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p199X1.AbstractC5617G;

/* renamed from: u2.b */
/* loaded from: classes3.dex */
public final class C11230b {

    /* renamed from: a */
    public final int f47720a;

    /* renamed from: b */
    public final String f47721b;

    /* renamed from: c */
    public final int f47722c;

    /* renamed from: d */
    public final int f47723d;

    public C11230b(int i8, int i9, int i10, String str) {
        this.f47720a = i8;
        this.f47721b = str;
        this.f47722c = i9;
        this.f47723d = i10;
    }

    /* renamed from: a */
    public static C11230b m18445a(String str) {
        String str2 = AbstractC5617G.f22445a;
        String[] split = str.split(" ", 2);
        AbstractC3489c.m6489z(split.length == 2);
        String str3 = split[0];
        Pattern pattern = AbstractC11253y.f47865a;
        try {
            int parseInt = Integer.parseInt(str3);
            int i8 = -1;
            String[] split2 = split[1].trim().split("/", -1);
            AbstractC3489c.m6489z(split2.length >= 2);
            String str4 = split2[1];
            try {
                int parseInt2 = Integer.parseInt(str4);
                if (split2.length == 3) {
                    String str5 = split2[2];
                    try {
                        i8 = Integer.parseInt(str5);
                    } catch (NumberFormatException e3) {
                        throw C4670V.m7744b(str5, e3);
                    }
                }
                return new C11230b(parseInt, parseInt2, i8, split2[0]);
            } catch (NumberFormatException e8) {
                throw C4670V.m7744b(str4, e8);
            }
        } catch (NumberFormatException e9) {
            throw C4670V.m7744b(str3, e9);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C11230b.class == obj.getClass()) {
            C11230b c11230b = (C11230b) obj;
            if (this.f47720a == c11230b.f47720a && this.f47721b.equals(c11230b.f47721b) && this.f47722c == c11230b.f47722c && this.f47723d == c11230b.f47723d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((AbstractC0203L.m503d((217 + this.f47720a) * 31, 31, this.f47721b) + this.f47722c) * 31) + this.f47723d;
    }
}
