package p091K4;

import p391s6.AbstractC10900k;

/* renamed from: K4.Z6 */
/* loaded from: classes3.dex */
public final class C2343Z6 {

    /* renamed from: a */
    public final /* synthetic */ int f8440a;

    /* renamed from: b */
    public final String f8441b;

    /* renamed from: c */
    public int f8442c;

    public C2343Z6(String str, int i8) {
        this.f8440a = 1;
        this.f8441b = str;
        this.f8442c = i8;
    }

    /* renamed from: a */
    public int m4482a(int i8) {
        String str = this.f8441b;
        return AbstractC10900k.m17725a((i8 <= 0 || i8 > str.length()) ? -1 : Character.codePointBefore(str, i8), i8 < str.length() ? Character.codePointAt(str, i8) : -1);
    }

    /* renamed from: b */
    public String m4483b(int i8) {
        return this.f8441b.substring(i8, this.f8442c);
    }

    /* renamed from: c */
    public boolean m4484c(char c6) {
        return this.f8441b.charAt(this.f8442c) == c6;
    }

    /* renamed from: d */
    public boolean m4485d(String str) {
        return m4489h().startsWith(str);
    }

    /* renamed from: e */
    public boolean m4486e() {
        return this.f8442c < this.f8441b.length();
    }

    /* renamed from: f */
    public int m4487f() {
        return this.f8441b.codePointAt(this.f8442c);
    }

    /* renamed from: g */
    public int m4488g() {
        int codePointAt = this.f8441b.codePointAt(this.f8442c);
        this.f8442c = Character.charCount(codePointAt) + this.f8442c;
        return codePointAt;
    }

    /* renamed from: h */
    public String m4489h() {
        return this.f8441b.substring(this.f8442c);
    }

    /* renamed from: i */
    public void m4490i(int i8) {
        this.f8442c += i8;
    }

    /* renamed from: j */
    public int m4491j(int i8) {
        if (i8 >= this.f8442c) {
            return -8;
        }
        int codePointAt = Character.codePointAt(this.f8441b, i8);
        return Character.charCount(codePointAt) | (codePointAt << 3);
    }

    public String toString() {
        switch (this.f8440a) {
            case 2:
                return m4489h();
            default:
                return super.toString();
        }
    }

    public C2343Z6(int i8, String str) {
        this.f8440a = 0;
        this.f8442c = i8;
        this.f8441b = str;
    }

    public C2343Z6(String str) {
        this.f8440a = 2;
        this.f8442c = 0;
        this.f8441b = str;
    }
}
