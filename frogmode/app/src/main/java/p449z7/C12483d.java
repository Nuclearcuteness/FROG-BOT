package p449z7;

import java.util.regex.Pattern;
import p016B7.AbstractC0387c;
import p025C7.C0474f;
import p136P7.AbstractC3580b;
import p136P7.C3569E;
import p136P7.InterfaceC3590l;

/* renamed from: z7.d */
/* loaded from: classes3.dex */
public final class C12483d extends AbstractC12477K {

    /* renamed from: m */
    public final C0474f f52636m;

    /* renamed from: n */
    public final String f52637n;

    /* renamed from: o */
    public final String f52638o;

    /* renamed from: p */
    public final C3569E f52639p;

    public C12483d(C0474f c0474f, String str, String str2) {
        this.f52636m = c0474f;
        this.f52637n = str;
        this.f52638o = str2;
        this.f52639p = AbstractC3580b.m6625c(new C12482c(c0474f.m1191c(1), this));
    }

    @Override // p449z7.AbstractC12477K
    /* renamed from: e */
    public final long mo2382e() {
        String str = this.f52638o;
        if (str == null) {
            return -1L;
        }
        byte[] bArr = AbstractC0387c.f1313a;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    @Override // p449z7.AbstractC12477K
    /* renamed from: i */
    public final C12468B mo2383i() {
        String str = this.f52637n;
        if (str == null) {
            return null;
        }
        Pattern pattern = C12468B.f52508d;
        try {
            return AbstractC12474H.m19727g(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Override // p449z7.AbstractC12477K
    /* renamed from: l */
    public final InterfaceC3590l mo2384l() {
        return this.f52639p;
    }

    /* renamed from: q */
    public final C0474f m19754q() {
        return this.f52636m;
    }
}
