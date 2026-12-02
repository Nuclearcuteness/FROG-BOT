package p144Q7;

import java.io.IOException;
import p041E6.C0900B;
import p136P7.C3569E;
import p140Q3.AbstractC3656a;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;
import p195W6.C5453t;
import p195W6.C5456w;
import p195W6.C5457x;

/* renamed from: Q7.h */
/* loaded from: classes3.dex */
public final class C3712h extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ C5453t f13467n;

    /* renamed from: o */
    public final /* synthetic */ long f13468o;

    /* renamed from: p */
    public final /* synthetic */ C5456w f13469p;

    /* renamed from: q */
    public final /* synthetic */ C3569E f13470q;

    /* renamed from: r */
    public final /* synthetic */ C5456w f13471r;

    /* renamed from: s */
    public final /* synthetic */ C5456w f13472s;

    /* renamed from: t */
    public final /* synthetic */ C5457x f13473t;

    /* renamed from: u */
    public final /* synthetic */ C5457x f13474u;

    /* renamed from: v */
    public final /* synthetic */ C5457x f13475v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3712h(C5453t c5453t, long j8, C5456w c5456w, C3569E c3569e, C5456w c5456w2, C5456w c5456w3, C5457x c5457x, C5457x c5457x2, C5457x c5457x3) {
        super(2);
        this.f13467n = c5453t;
        this.f13468o = j8;
        this.f13469p = c5456w;
        this.f13470q = c3569e;
        this.f13471r = c5456w2;
        this.f13472s = c5456w3;
        this.f13473t = c5457x;
        this.f13474u = c5457x2;
        this.f13475v = c5457x3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int intValue = ((Number) obj).intValue();
        long longValue = ((Number) obj2).longValue();
        C3569E c3569e = this.f13470q;
        if (intValue == 1) {
            C5453t c5453t = this.f13467n;
            if (c5453t.f22109m) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            c5453t.f22109m = true;
            if (longValue < this.f13468o) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            C5456w c5456w = this.f13469p;
            long j8 = c5456w.f22112m;
            if (j8 == 4294967295L) {
                j8 = c3569e.m6581t();
            }
            c5456w.f22112m = j8;
            C5456w c5456w2 = this.f13471r;
            c5456w2.f22112m = c5456w2.f22112m == 4294967295L ? c3569e.m6581t() : 0L;
            C5456w c5456w3 = this.f13472s;
            c5456w3.f22112m = c5456w3.f22112m == 4294967295L ? c3569e.m6581t() : 0L;
        } else if (intValue == 10) {
            if (longValue < 4) {
                throw new IOException("bad zip: NTFS extra too short");
            }
            c3569e.m6565F(4L);
            AbstractC3656a.m6787L(c3569e, (int) (longValue - 4), new C3711g(this.f13473t, c3569e, this.f13474u, this.f13475v));
        }
        return C0900B.f3255a;
    }
}
