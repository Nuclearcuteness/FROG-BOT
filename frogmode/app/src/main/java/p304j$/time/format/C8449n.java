package p304j$.time.format;

import java.text.ParsePosition;

/* renamed from: j$.time.format.n */
/* loaded from: classes2.dex */
public class C8449n {

    /* renamed from: a */
    public String f36226a;

    /* renamed from: b */
    public String f36227b;

    /* renamed from: c */
    public final char f36228c;

    /* renamed from: d */
    public C8449n f36229d;

    /* renamed from: e */
    public C8449n f36230e;

    /* renamed from: b */
    public boolean mo14303b(char c6, char c8) {
        return c6 == c8;
    }

    public C8449n(String str, String str2, C8449n c8449n) {
        this.f36226a = str;
        this.f36227b = str2;
        this.f36229d = c8449n;
        if (str.isEmpty()) {
            this.f36228c = (char) 65535;
        } else {
            this.f36228c = this.f36226a.charAt(0);
        }
    }

    /* renamed from: c */
    public final String m14307c(CharSequence charSequence, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        int length = charSequence.length();
        if (!mo14305e(charSequence, index, length)) {
            return null;
        }
        int length2 = this.f36226a.length() + index;
        C8449n c8449n = this.f36229d;
        if (c8449n != null && length2 != length) {
            while (true) {
                if (mo14303b(c8449n.f36228c, charSequence.charAt(length2))) {
                    parsePosition.setIndex(length2);
                    String m14307c = c8449n.m14307c(charSequence, parsePosition);
                    if (m14307c != null) {
                        return m14307c;
                    }
                } else {
                    c8449n = c8449n.f36230e;
                    if (c8449n == null) {
                        break;
                    }
                }
            }
        }
        parsePosition.setIndex(length2);
        return this.f36227b;
    }

    /* renamed from: d */
    public C8449n mo14304d(String str, String str2, C8449n c8449n) {
        return new C8449n(str, str2, c8449n);
    }

    /* renamed from: e */
    public boolean mo14305e(CharSequence charSequence, int i8, int i9) {
        if (charSequence instanceof String) {
            return ((String) charSequence).startsWith(this.f36226a, i8);
        }
        int length = this.f36226a.length();
        if (length > i9 - i8) {
            return false;
        }
        int i10 = 0;
        while (true) {
            int i11 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i12 = i10 + 1;
            int i13 = i8 + 1;
            if (!mo14303b(this.f36226a.charAt(i10), charSequence.charAt(i8))) {
                return false;
            }
            i8 = i13;
            length = i11;
            i10 = i12;
        }
    }

    /* renamed from: a */
    public final boolean m14306a(String str, String str2) {
        int i8 = 0;
        while (i8 < str.length() && i8 < this.f36226a.length() && mo14303b(str.charAt(i8), this.f36226a.charAt(i8))) {
            i8++;
        }
        if (i8 == this.f36226a.length()) {
            if (i8 < str.length()) {
                String substring = str.substring(i8);
                for (C8449n c8449n = this.f36229d; c8449n != null; c8449n = c8449n.f36230e) {
                    if (mo14303b(c8449n.f36228c, substring.charAt(0))) {
                        return c8449n.m14306a(substring, str2);
                    }
                }
                C8449n mo14304d = mo14304d(substring, str2, null);
                mo14304d.f36230e = this.f36229d;
                this.f36229d = mo14304d;
                return true;
            }
            this.f36227b = str2;
            return true;
        }
        C8449n mo14304d2 = mo14304d(this.f36226a.substring(i8), this.f36227b, this.f36229d);
        this.f36226a = str.substring(0, i8);
        this.f36229d = mo14304d2;
        if (i8 < str.length()) {
            this.f36229d.f36230e = mo14304d(str.substring(i8), str2, null);
            this.f36227b = null;
            return true;
        }
        this.f36227b = str2;
        return true;
    }
}
