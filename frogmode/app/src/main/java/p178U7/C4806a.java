package p178U7;

import java.io.IOException;
import java.util.Locale;
import p041E6.C0899A;
import p187V7.C5049a;
import p188W.AbstractC5147m;

/* renamed from: U7.a */
/* loaded from: classes3.dex */
public final class C4806a {

    /* renamed from: c */
    public static final String[] f19062c = {"input", "keygen", "object", "select", "textarea"};

    /* renamed from: a */
    public final /* synthetic */ int f19063a;

    /* renamed from: b */
    public final StringBuilder f19064b;

    public /* synthetic */ C4806a(int i8, StringBuilder sb) {
        this.f19063a = i8;
        this.f19064b = sb;
    }

    /* renamed from: c */
    public static String m7960c(String str) {
        return str != null ? str.toLowerCase(Locale.ROOT) : "";
    }

    /* renamed from: d */
    public static String m7961d(String str) {
        return m7960c(str).trim();
    }

    /* renamed from: e */
    public static C4806a m7962e(StringBuilder sb) {
        return AbstractC5147m.m8426E(sb) ? new C4806a(1, sb) : new C4806a(0, sb);
    }

    /* renamed from: f */
    public static String m7963f(String str) {
        return C5049a.m8220a(2, str);
    }

    /* renamed from: a */
    public final C4806a m7964a(char c6) {
        switch (this.f19063a) {
            case 0:
                try {
                    this.f19064b.append(c6);
                    return this;
                } catch (IOException e3) {
                    throw new C0899A(e3);
                }
            default:
                this.f19064b.append(c6);
                return this;
        }
    }

    /* renamed from: b */
    public final C4806a m7965b(String str) {
        switch (this.f19063a) {
            case 0:
                try {
                    this.f19064b.append((CharSequence) str);
                    return this;
                } catch (IOException e3) {
                    throw new C0899A(e3);
                }
            default:
                this.f19064b.append((CharSequence) str);
                return this;
        }
    }

    public String toString() {
        switch (this.f19063a) {
            case 1:
                return this.f19064b.toString();
            default:
                return super.toString();
        }
    }
}
