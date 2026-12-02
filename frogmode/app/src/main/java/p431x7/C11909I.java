package p431x7;

import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;

/* renamed from: x7.I */
/* loaded from: classes.dex */
public class C11909I extends AbstractC11912a {

    /* renamed from: e */
    public final String f50344e;

    public C11909I(String str) {
        AbstractC5444k.m9028h(str, "source");
        this.f50344e = str;
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: A */
    public int mo19078A() {
        char charAt;
        int i8 = this.f50355a;
        if (i8 == -1) {
            return i8;
        }
        while (true) {
            String str = this.f50344e;
            if (i8 >= str.length() || !((charAt = str.charAt(i8)) == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t')) {
                break;
            }
            i8++;
        }
        this.f50355a = i8;
        return i8;
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: c */
    public boolean mo19082c() {
        int i8 = this.f50355a;
        if (i8 == -1) {
            return false;
        }
        while (true) {
            String str = this.f50344e;
            if (i8 >= str.length()) {
                this.f50355a = i8;
                return false;
            }
            char charAt = str.charAt(i8);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.f50355a = i8;
                return AbstractC11912a.m19095v(charAt);
            }
            i8++;
        }
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: e */
    public final String mo19083e() {
        mo19085h('\"');
        int i8 = this.f50355a;
        String str = this.f50344e;
        int m12351Z0 = AbstractC7049p.m12351Z0(str, '\"', i8, 4);
        if (m12351Z0 == -1) {
            m19105l();
            m19110s((byte) 1, false);
            throw null;
        }
        for (int i9 = i8; i9 < m12351Z0; i9++) {
            if (str.charAt(i9) == '\\') {
                return m19104k(str, this.f50355a, i9);
            }
        }
        this.f50355a = m12351Z0 + 1;
        String substring = str.substring(i8, m12351Z0);
        AbstractC5444k.m9027g(substring, "substring(...)");
        return substring;
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: f */
    public byte mo19084f() {
        String str;
        int i8 = this.f50355a;
        while (true) {
            str = this.f50344e;
            if (i8 == -1 || i8 >= str.length()) {
                break;
            }
            int i9 = i8 + 1;
            char charAt = str.charAt(i8);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.f50355a = i9;
                return AbstractC11931t.m19154g(charAt);
            }
            i8 = i9;
        }
        this.f50355a = str.length();
        return (byte) 10;
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: h */
    public void mo19085h(char c6) {
        int i8 = this.f50355a;
        if (i8 == -1) {
            m19098E(c6);
            throw null;
        }
        while (true) {
            String str = this.f50344e;
            if (i8 >= str.length()) {
                this.f50355a = -1;
                m19098E(c6);
                throw null;
            }
            int i9 = i8 + 1;
            char charAt = str.charAt(i8);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.f50355a = i9;
                if (charAt == c6) {
                    return;
                }
                m19098E(c6);
                throw null;
            }
            i8 = i9;
        }
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: u */
    public final CharSequence mo19087u() {
        return this.f50344e;
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: w */
    public final String mo19088w(String str, boolean z8) {
        AbstractC5444k.m9028h(str, "keyToMatch");
        int i8 = this.f50355a;
        try {
            if (mo19084f() != 6) {
                return null;
            }
            if (!AbstractC5444k.m9023c(m19113y(z8), str)) {
                return null;
            }
            this.f50357c = null;
            if (mo19084f() != 5) {
                return null;
            }
            return m19113y(z8);
        } finally {
            this.f50355a = i8;
            this.f50357c = null;
        }
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: z */
    public final int mo19089z(int i8) {
        if (i8 < this.f50344e.length()) {
            return i8;
        }
        return -1;
    }
}
