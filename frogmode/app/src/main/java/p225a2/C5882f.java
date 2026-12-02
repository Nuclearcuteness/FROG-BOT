package p225a2;

import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;

/* renamed from: a2.f */
/* loaded from: classes3.dex */
public final class C5882f extends AbstractC5879c {

    /* renamed from: q */
    public C5889m f23154q;

    /* renamed from: r */
    public byte[] f23155r;

    /* renamed from: s */
    public int f23156s;

    /* renamed from: t */
    public int f23157t;

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        C5889m c5889m = this.f23154q;
        if (c5889m != null) {
            return c5889m.f23179a;
        }
        return null;
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        if (i9 == 0) {
            return 0;
        }
        int i10 = this.f23157t;
        if (i10 == 0) {
            return -1;
        }
        int min = Math.min(i9, i10);
        byte[] bArr2 = this.f23155r;
        String str = AbstractC5617G.f22445a;
        System.arraycopy(bArr2, this.f23156s, bArr, i8, min);
        this.f23156s += min;
        this.f23157t -= min;
        m9742a(min);
        return min;
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        if (this.f23155r != null) {
            this.f23155r = null;
            m9743b();
        }
        this.f23154q = null;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        m9744c();
        this.f23154q = c5889m;
        Uri normalizeScheme = c5889m.f23179a.normalizeScheme();
        String scheme = normalizeScheme.getScheme();
        AbstractC3489c.m6488y("Unsupported scheme: " + scheme, "data".equals(scheme));
        String schemeSpecificPart = normalizeScheme.getSchemeSpecificPart();
        String str = AbstractC5617G.f22445a;
        String[] split = schemeSpecificPart.split(",", -1);
        if (split.length != 2) {
            throw new C4670V("Unexpected URI format: " + normalizeScheme, null, true, 0);
        }
        String str2 = split[1];
        if (split[0].contains(";base64")) {
            try {
                this.f23155r = Base64.decode(str2, 0);
            } catch (IllegalArgumentException e3) {
                throw new C4670V(AbstractC5147m.m8427F("Error while parsing Base64 encoded string: ", str2), e3, true, 0);
            }
        } else {
            this.f23155r = URLDecoder.decode(str2, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
        }
        byte[] bArr = this.f23155r;
        long length = bArr.length;
        long j8 = c5889m.f23184f;
        if (j8 > length) {
            this.f23155r = null;
            throw new C5886j(2008);
        }
        int i8 = (int) j8;
        this.f23156s = i8;
        int length2 = bArr.length - i8;
        this.f23157t = length2;
        long j9 = c5889m.f23185g;
        if (j9 != -1) {
            this.f23157t = (int) Math.min(length2, j9);
        }
        m9745d(c5889m);
        return j9 != -1 ? j9 : this.f23157t;
    }
}
