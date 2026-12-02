package p372q4;

import android.graphics.Bitmap;
import java.util.regex.Pattern;
import p041E6.EnumC0909h;
import p136P7.C3567C;
import p136P7.C3569E;
import p186V6.InterfaceC5040a;
import p188W.C5144k0;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p412v4.AbstractC11539e;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12474H;
import p449z7.C12468B;
import p449z7.C12476J;
import p449z7.C12487h;
import p449z7.C12503x;

/* renamed from: q4.b */
/* loaded from: classes.dex */
public final class C10700b {

    /* renamed from: a */
    public final Object f45582a;

    /* renamed from: b */
    public final Object f45583b;

    /* renamed from: c */
    public final long f45584c;

    /* renamed from: d */
    public final long f45585d;

    /* renamed from: e */
    public final boolean f45586e;

    /* renamed from: f */
    public final C12503x f45587f;

    public C10700b(C3569E c3569e) {
        EnumC0909h enumC0909h = EnumC0909h.f3266o;
        final int i8 = 0;
        this.f45582a = AbstractC12295c.m19506A(enumC0909h, new InterfaceC5040a(this) { // from class: q4.a

            /* renamed from: n */
            public final /* synthetic */ C10700b f45581n;

            {
                this.f45581n = this;
            }

            @Override // p186V6.InterfaceC5040a
            /* renamed from: a */
            public final Object mo15a() {
                C10700b c10700b = this.f45581n;
                switch (i8) {
                    case 0:
                        C12487h c12487h = C12487h.f52655n;
                        return AbstractC12474H.m19731k(c10700b.f45587f);
                    default:
                        String m19768a = c10700b.f45587f.m19768a("Content-Type");
                        if (m19768a != null) {
                            Pattern pattern = C12468B.f52508d;
                            try {
                                return AbstractC12474H.m19727g(m19768a);
                            } catch (IllegalArgumentException unused) {
                            }
                        }
                        return null;
                }
            }
        });
        final int i9 = 1;
        this.f45583b = AbstractC12295c.m19506A(enumC0909h, new InterfaceC5040a(this) { // from class: q4.a

            /* renamed from: n */
            public final /* synthetic */ C10700b f45581n;

            {
                this.f45581n = this;
            }

            @Override // p186V6.InterfaceC5040a
            /* renamed from: a */
            public final Object mo15a() {
                C10700b c10700b = this.f45581n;
                switch (i9) {
                    case 0:
                        C12487h c12487h = C12487h.f52655n;
                        return AbstractC12474H.m19731k(c10700b.f45587f);
                    default:
                        String m19768a = c10700b.f45587f.m19768a("Content-Type");
                        if (m19768a != null) {
                            Pattern pattern = C12468B.f52508d;
                            try {
                                return AbstractC12474H.m19727g(m19768a);
                            } catch (IllegalArgumentException unused) {
                            }
                        }
                        return null;
                }
            }
        });
        this.f45584c = Long.parseLong(c3569e.m6562B(Long.MAX_VALUE));
        this.f45585d = Long.parseLong(c3569e.m6562B(Long.MAX_VALUE));
        this.f45586e = Integer.parseInt(c3569e.m6562B(Long.MAX_VALUE)) > 0;
        int parseInt = Integer.parseInt(c3569e.m6562B(Long.MAX_VALUE));
        C5144k0 c5144k0 = new C5144k0(4);
        for (int i10 = 0; i10 < parseInt; i10++) {
            String m6562B = c3569e.m6562B(Long.MAX_VALUE);
            Bitmap.Config[] configArr = AbstractC11539e.f49124a;
            int m12351Z0 = AbstractC7049p.m12351Z0(m6562B, ':', 0, 6);
            if (m12351Z0 == -1) {
                throw new IllegalArgumentException("Unexpected header: ".concat(m6562B).toString());
            }
            String substring = m6562B.substring(0, m12351Z0);
            AbstractC5444k.m9027g(substring, "substring(...)");
            String obj = AbstractC7049p.m12333E1(substring).toString();
            String substring2 = m6562B.substring(m12351Z0 + 1);
            AbstractC5444k.m9027g(substring2, "substring(...)");
            c5144k0.m8401e(obj, substring2);
        }
        this.f45587f = c5144k0.m8404h();
    }

    /* renamed from: a */
    public final void m17187a(C3567C c3567c) {
        c3567c.mo6557L(this.f45584c);
        c3567c.mo6560s(10);
        c3567c.mo6557L(this.f45585d);
        c3567c.mo6560s(10);
        c3567c.mo6557L(this.f45586e ? 1L : 0L);
        c3567c.mo6560s(10);
        C12503x c12503x = this.f45587f;
        c3567c.mo6557L(c12503x.size());
        c3567c.mo6560s(10);
        int size = c12503x.size();
        for (int i8 = 0; i8 < size; i8++) {
            c3567c.mo6556K(c12503x.m19769h(i8));
            c3567c.mo6556K(": ");
            c3567c.mo6556K(c12503x.m19772l(i8));
            c3567c.mo6560s(10);
        }
    }

    public C10700b(C12476J c12476j) {
        EnumC0909h enumC0909h = EnumC0909h.f3266o;
        final int i8 = 0;
        this.f45582a = AbstractC12295c.m19506A(enumC0909h, new InterfaceC5040a(this) { // from class: q4.a

            /* renamed from: n */
            public final /* synthetic */ C10700b f45581n;

            {
                this.f45581n = this;
            }

            @Override // p186V6.InterfaceC5040a
            /* renamed from: a */
            public final Object mo15a() {
                C10700b c10700b = this.f45581n;
                switch (i8) {
                    case 0:
                        C12487h c12487h = C12487h.f52655n;
                        return AbstractC12474H.m19731k(c10700b.f45587f);
                    default:
                        String m19768a = c10700b.f45587f.m19768a("Content-Type");
                        if (m19768a != null) {
                            Pattern pattern = C12468B.f52508d;
                            try {
                                return AbstractC12474H.m19727g(m19768a);
                            } catch (IllegalArgumentException unused) {
                            }
                        }
                        return null;
                }
            }
        });
        final int i9 = 1;
        this.f45583b = AbstractC12295c.m19506A(enumC0909h, new InterfaceC5040a(this) { // from class: q4.a

            /* renamed from: n */
            public final /* synthetic */ C10700b f45581n;

            {
                this.f45581n = this;
            }

            @Override // p186V6.InterfaceC5040a
            /* renamed from: a */
            public final Object mo15a() {
                C10700b c10700b = this.f45581n;
                switch (i9) {
                    case 0:
                        C12487h c12487h = C12487h.f52655n;
                        return AbstractC12474H.m19731k(c10700b.f45587f);
                    default:
                        String m19768a = c10700b.f45587f.m19768a("Content-Type");
                        if (m19768a != null) {
                            Pattern pattern = C12468B.f52508d;
                            try {
                                return AbstractC12474H.m19727g(m19768a);
                            } catch (IllegalArgumentException unused) {
                            }
                        }
                        return null;
                }
            }
        });
        this.f45584c = c12476j.f52610w;
        this.f45585d = c12476j.f52611x;
        this.f45586e = c12476j.f52604q != null;
        this.f45587f = c12476j.f52605r;
    }
}
