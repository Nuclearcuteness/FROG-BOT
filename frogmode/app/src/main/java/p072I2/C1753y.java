package p072I2;

import java.io.EOFException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import p003A2.C0061c;
import p129P.AbstractC3489c;
import p172U1.C4667S;
import p190W1.C5213a;
import p190W1.C5214b;
import p191W2.C5229h;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p199X1.InterfaceC5627j;
import p271f3.AbstractC7166j;
import p271f3.C7157a;
import p271f3.C7168l;
import p271f3.InterfaceC7160d;
import p271f3.InterfaceC7169m;
import p353o3.AbstractC10347h;
import p353o3.C10346g;

/* renamed from: I2.y */
/* loaded from: classes3.dex */
public final class C1753y implements InterfaceC7169m {

    /* renamed from: m */
    public final C5642y f6273m;

    public C1753y(int i8) {
        switch (i8) {
            case 1:
                this.f6273m = new C5642y();
                break;
            default:
                this.f6273m = new C5642y(10);
                break;
        }
    }

    /* renamed from: a */
    public C4667S m3837a(C1740l c1740l, C0061c c0061c) {
        C5642y c5642y = this.f6273m;
        C4667S c4667s = null;
        int i8 = 0;
        while (true) {
            try {
                c1740l.mo1735F(c5642y.f22535a, 0, 10, false);
                c5642y.m9408N(0);
                if (c5642y.m9399E() != 4801587) {
                    break;
                }
                c5642y.m9409O(3);
                int m9395A = c5642y.m9395A();
                int i9 = m9395A + 10;
                if (c4667s == null) {
                    byte[] bArr = new byte[i9];
                    System.arraycopy(c5642y.f22535a, 0, bArr, 0, 10);
                    c1740l.mo1735F(bArr, 10, m9395A, false);
                    c4667s = new C5229h(c0061c).m8721e0(i9, bArr);
                } else {
                    c1740l.m3819a(m9395A, false);
                }
                i8 += i9;
            } catch (EOFException unused) {
            }
        }
        c1740l.f6226r = 0;
        c1740l.m3819a(i8, false);
        return c4667s;
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: c */
    public /* synthetic */ void mo207c() {
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: j */
    public /* synthetic */ InterfaceC7160d mo214j(byte[] bArr, int i8, int i9) {
        return AbstractC7166j.m12509c(this, bArr, i9);
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: l */
    public void mo216l(byte[] bArr, int i8, int i9, C7168l c7168l, InterfaceC5627j interfaceC5627j) {
        C5214b m8695a;
        C5642y c5642y = this.f6273m;
        c5642y.m9406L(i8 + i9, bArr);
        c5642y.m9408N(i8);
        ArrayList arrayList = new ArrayList();
        while (c5642y.m9410a() > 0) {
            AbstractC3489c.m6488y("Incomplete Mp4Webvtt Top Level box header found.", c5642y.m9410a() >= 8);
            int m9420n = c5642y.m9420n();
            if (c5642y.m9420n() == 1987343459) {
                int i10 = m9420n - 8;
                CharSequence charSequence = null;
                C5213a c5213a = null;
                while (i10 > 0) {
                    AbstractC3489c.m6488y("Incomplete vtt cue box header found.", i10 >= 8);
                    int m9420n2 = c5642y.m9420n();
                    int m9420n3 = c5642y.m9420n();
                    int i11 = m9420n2 - 8;
                    byte[] bArr2 = c5642y.f22535a;
                    int i12 = c5642y.f22536b;
                    String str = AbstractC5617G.f22445a;
                    String str2 = new String(bArr2, i12, i11, StandardCharsets.UTF_8);
                    c5642y.m9409O(i11);
                    i10 = (i10 - 8) - i11;
                    if (m9420n3 == 1937011815) {
                        C10346g c10346g = new C10346g();
                        AbstractC10347h.m16569e(str2, c10346g);
                        c5213a = c10346g.m16564a();
                    } else if (m9420n3 == 1885436268) {
                        charSequence = AbstractC10347h.m16570f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (c5213a != null) {
                    c5213a.f20963a = charSequence;
                    c5213a.f20964b = null;
                    m8695a = c5213a.m8695a();
                } else {
                    Pattern pattern = AbstractC10347h.f44193a;
                    C10346g c10346g2 = new C10346g();
                    c10346g2.f44184c = charSequence;
                    m8695a = c10346g2.m16564a().m8695a();
                }
                arrayList.add(m8695a);
            } else {
                c5642y.m9409O(m9420n - 8);
            }
        }
        interfaceC5627j.accept(new C7157a(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: v */
    public int mo226v() {
        return 2;
    }
}
