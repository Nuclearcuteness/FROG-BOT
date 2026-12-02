package p137Q0;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.ArrayList;
import p003A2.C0061c;
import p008B.C0236j;
import p041E6.C0907f;
import p050F6.C1134c;
import p050F6.C1157z;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p146R0.AbstractC3722B;
import p146R0.C3721A;
import p146R0.C3724b;
import p146R0.C3748z;
import p163T0.C4461c;
import p163T0.C4467i;
import p176U5.AbstractC4802a;
import p181V1.AbstractC4881d;
import p195W6.AbstractC5444k;
import p207Y0.AbstractC5711b;
import p207Y0.C5710a;
import p207Y0.C5712c;
import p207Y0.C5713d;
import p224a1.C5865b;
import p235b1.C6308j;
import p235b1.EnumC6306h;
import p244c1.C6446a;
import p244c1.C6460o;
import p333m0.AbstractC10102f;
import p350o0.C10334d;
import p350o0.C10336f;
import p359p0.AbstractC10526e;
import p359p0.AbstractC10543s;
import p359p0.C10519a0;
import p359p0.InterfaceC10545u;
import p377r0.AbstractC10743e;

/* renamed from: Q0.a */
/* loaded from: classes.dex */
public final class C3620a {

    /* renamed from: a */
    public final C5712c f13128a;

    /* renamed from: b */
    public final int f13129b;

    /* renamed from: c */
    public final long f13130c;

    /* renamed from: d */
    public final C3721A f13131d;

    /* renamed from: e */
    public final CharSequence f13132e;

    /* renamed from: f */
    public final Object f13133f;

    /* JADX WARN: Code restructure failed: missing block: B:143:0x00cf, code lost:
    
        if (r15 == 4) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00da A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01bf  */
    /* JADX WARN: Type inference failed for: r1v34, types: [android.text.Spannable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3620a(C5712c c5712c, int i8, boolean z8, long j8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        C3721A m6730a;
        C3721A c3721a;
        C5865b[] c5865bArr;
        CharSequence charSequence;
        Object obj;
        C10334d c10334d;
        float m6888h;
        this.f13128a = c5712c;
        this.f13129b = i8;
        this.f13130c = j8;
        if (C6446a.m11062i(j8) != 0 || C6446a.m11063j(j8) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i8 < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0");
        }
        C3617M c3617m = c5712c.f22646b;
        CharSequence charSequence2 = c5712c.f22652h;
        CharSequence charSequence3 = charSequence2;
        if (z8) {
            charSequence3 = charSequence2;
            if (!C6460o.m11151a(c3617m.f13123a.f13079h, AbstractC3488b.m6368I(0))) {
                charSequence3 = charSequence2;
                if (!C6460o.m11151a(c3617m.f13123a.f13079h, C6460o.f26004c)) {
                    int i18 = c3617m.f13124b.f13195a;
                    charSequence3 = charSequence2;
                    charSequence3 = charSequence2;
                    charSequence3 = charSequence2;
                    if (i18 != Integer.MIN_VALUE && i18 != 5 && i18 != 4) {
                        int length = charSequence2.length();
                        charSequence3 = charSequence2;
                        if (length != 0) {
                            SpannableString spannableString = charSequence2 instanceof Spannable ? (Spannable) charSequence2 : new SpannableString(charSequence2);
                            spannableString.setSpan(new C4461c(), spannableString.length() - 1, spannableString.length() - 1, 33);
                            charSequence3 = spannableString;
                        }
                    }
                }
            }
        }
        this.f13132e = charSequence3;
        C3640u c3640u = c3617m.f13124b;
        int i19 = c3640u.f13195a;
        int i20 = 3;
        int i21 = i19 == 1 ? 3 : i19 == 2 ? 4 : i19 == 3 ? 2 : (i19 != 5 && i19 == 6) ? 1 : 0;
        if (i19 == 4) {
            i9 = i21;
            i10 = 1;
        } else {
            i9 = i21;
            i10 = 0;
        }
        if (c3640u.f13202h != 2) {
            i11 = i9;
            i12 = 0;
        } else if (Build.VERSION.SDK_INT <= 32) {
            i11 = i9;
            i12 = 2;
        } else {
            i11 = i9;
            i12 = 4;
        }
        int i22 = c3640u.f13201g;
        int i23 = i22 & 255;
        if (i23 != 1) {
            if (i23 == 2) {
                i13 = 1;
            } else if (i23 == 3) {
                i13 = 2;
            }
            i14 = (i22 >> 8) & 255;
            if (i14 != 1) {
                if (i14 == 2) {
                    i20 = 1;
                } else if (i14 == 3) {
                    i20 = 2;
                }
                i15 = (i22 >> 16) & 255;
                if (i15 != 1 && i15 == 2) {
                    i16 = i11;
                    i17 = 1;
                } else {
                    i16 = i11;
                    i17 = 0;
                }
                TextUtils.TruncateAt truncateAt = !z8 ? TextUtils.TruncateAt.END : null;
                int i24 = i20;
                int i25 = i13;
                m6730a = m6730a(i16, i10, truncateAt, i8, i12, i25, i24, i17);
                if (z8 || m6730a.m6881a() <= C6446a.m11060g(j8) || i8 <= 1) {
                    this.f13131d = m6730a;
                } else {
                    int m11060g = C6446a.m11060g(j8);
                    int i26 = 0;
                    while (true) {
                        int i27 = m6730a.f13507f;
                        if (i26 >= i27) {
                            i26 = i27;
                            break;
                        } else if (m6730a.m6885e(i26) > m11060g) {
                            break;
                        } else {
                            i26++;
                        }
                    }
                    if (i26 >= 0 && i26 != this.f13129b) {
                        m6730a = m6730a(i16, i10, truncateAt, i26 < 1 ? 1 : i26, i12, i25, i24, i17);
                    }
                    this.f13131d = m6730a;
                }
                C5712c c5712c2 = this.f13128a;
                C3608D c3608d = c3617m.f13123a;
                c5712c2.f22651g.m9519c(c3608d.f13072a.mo10875e(), AbstractC10102f.m16043J(m6733d(), m6731b()), c3608d.f13072a.mo10871a());
                c3721a = this.f13131d;
                if (c3721a.f13506e.getText() instanceof Spanned) {
                    Layout layout = c3721a.f13506e;
                    CharSequence text = layout.getText();
                    AbstractC5444k.m9026f(text, "null cannot be cast to non-null type android.text.Spanned");
                    Spanned spanned = (Spanned) text;
                    if (spanned.nextSpanTransition(-1, spanned.length(), C5865b.class) != spanned.length()) {
                        CharSequence text2 = layout.getText();
                        AbstractC5444k.m9026f(text2, "null cannot be cast to non-null type android.text.Spanned");
                        c5865bArr = (C5865b[]) ((Spanned) text2).getSpans(0, layout.getText().length(), C5865b.class);
                        if (c5865bArr != null) {
                            C1134c m9030j = AbstractC5444k.m9030j(c5865bArr);
                            while (m9030j.hasNext()) {
                                ((C5865b) m9030j.next()).f23109c.setValue(new C10336f(AbstractC10102f.m16043J(m6733d(), m6731b())));
                            }
                        }
                        charSequence = this.f13132e;
                        if (charSequence instanceof Spanned) {
                            Spanned spanned2 = (Spanned) charSequence;
                            Object[] spans = spanned2.getSpans(0, charSequence.length(), C4467i.class);
                            ArrayList arrayList = new ArrayList(spans.length);
                            for (Object obj2 : spans) {
                                C4467i c4467i = (C4467i) obj2;
                                int spanStart = spanned2.getSpanStart(c4467i);
                                int spanEnd = spanned2.getSpanEnd(c4467i);
                                int lineForOffset = this.f13131d.f13506e.getLineForOffset(spanStart);
                                boolean z9 = lineForOffset >= this.f13129b;
                                boolean z10 = this.f13131d.f13506e.getEllipsisCount(lineForOffset) > 0 && spanEnd > this.f13131d.f13506e.getEllipsisStart(lineForOffset);
                                boolean z11 = spanEnd > this.f13131d.m6886f(lineForOffset);
                                if (z10 || z11 || z9) {
                                    c10334d = null;
                                } else {
                                    int ordinal = (this.f13131d.f13506e.isRtlCharAt(spanStart) ? EnumC6306h.f25488n : EnumC6306h.f25487m).ordinal();
                                    if (ordinal == 0) {
                                        m6888h = this.f13131d.m6888h(spanStart, false);
                                    } else {
                                        if (ordinal != 1) {
                                            throw new C0907f();
                                        }
                                        float m6888h2 = this.f13131d.m6888h(spanStart, false);
                                        if (!c4467i.f17284d) {
                                            throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                                        }
                                        m6888h = m6888h2 - c4467i.f17282b;
                                    }
                                    if (!c4467i.f17284d) {
                                        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                                    }
                                    float m6884d = this.f13131d.m6884d(lineForOffset) - c4467i.m7523b();
                                    c10334d = new C10334d(m6888h, m6884d, c4467i.f17282b + m6888h, c4467i.m7523b() + m6884d);
                                }
                                arrayList.add(c10334d);
                            }
                            obj = arrayList;
                        } else {
                            obj = C1157z.f3959m;
                        }
                        this.f13133f = obj;
                    }
                }
                c5865bArr = null;
                if (c5865bArr != null) {
                }
                charSequence = this.f13132e;
                if (charSequence instanceof Spanned) {
                }
                this.f13133f = obj;
            }
            i20 = 0;
            i15 = (i22 >> 16) & 255;
            if (i15 != 1) {
                i16 = i11;
                i17 = 1;
                if (!z8) {
                }
                int i242 = i20;
                int i252 = i13;
                m6730a = m6730a(i16, i10, truncateAt, i8, i12, i252, i242, i17);
                if (z8) {
                }
                this.f13131d = m6730a;
                C5712c c5712c22 = this.f13128a;
                C3608D c3608d2 = c3617m.f13123a;
                c5712c22.f22651g.m9519c(c3608d2.f13072a.mo10875e(), AbstractC10102f.m16043J(m6733d(), m6731b()), c3608d2.f13072a.mo10871a());
                c3721a = this.f13131d;
                if (c3721a.f13506e.getText() instanceof Spanned) {
                }
                c5865bArr = null;
                if (c5865bArr != null) {
                }
                charSequence = this.f13132e;
                if (charSequence instanceof Spanned) {
                }
                this.f13133f = obj;
            }
            i16 = i11;
            i17 = 0;
            if (!z8) {
            }
            int i2422 = i20;
            int i2522 = i13;
            m6730a = m6730a(i16, i10, truncateAt, i8, i12, i2522, i2422, i17);
            if (z8) {
            }
            this.f13131d = m6730a;
            C5712c c5712c222 = this.f13128a;
            C3608D c3608d22 = c3617m.f13123a;
            c5712c222.f22651g.m9519c(c3608d22.f13072a.mo10875e(), AbstractC10102f.m16043J(m6733d(), m6731b()), c3608d22.f13072a.mo10871a());
            c3721a = this.f13131d;
            if (c3721a.f13506e.getText() instanceof Spanned) {
            }
            c5865bArr = null;
            if (c5865bArr != null) {
            }
            charSequence = this.f13132e;
            if (charSequence instanceof Spanned) {
            }
            this.f13133f = obj;
        }
        i13 = 0;
        i14 = (i22 >> 8) & 255;
        if (i14 != 1) {
        }
        i20 = 0;
        i15 = (i22 >> 16) & 255;
        if (i15 != 1) {
        }
        i16 = i11;
        i17 = 0;
        if (!z8) {
        }
        int i24222 = i20;
        int i25222 = i13;
        m6730a = m6730a(i16, i10, truncateAt, i8, i12, i25222, i24222, i17);
        if (z8) {
        }
        this.f13131d = m6730a;
        C5712c c5712c2222 = this.f13128a;
        C3608D c3608d222 = c3617m.f13123a;
        c5712c2222.f22651g.m9519c(c3608d222.f13072a.mo10875e(), AbstractC10102f.m16043J(m6733d(), m6731b()), c3608d222.f13072a.mo10871a());
        c3721a = this.f13131d;
        if (c3721a.f13506e.getText() instanceof Spanned) {
        }
        c5865bArr = null;
        if (c5865bArr != null) {
        }
        charSequence = this.f13132e;
        if (charSequence instanceof Spanned) {
        }
        this.f13133f = obj;
    }

    /* renamed from: a */
    public final C3721A m6730a(int i8, int i9, TextUtils.TruncateAt truncateAt, int i10, int i11, int i12, int i13, int i14) {
        C3642w c3642w;
        float m6733d = m6733d();
        C5712c c5712c = this.f13128a;
        C5710a c5710a = AbstractC5711b.f22644a;
        C3644y c3644y = c5712c.f22646b.f13125c;
        return new C3721A(this.f13132e, m6733d, c5712c.f22651g, i8, truncateAt, c5712c.f22656l, (c3644y == null || (c3642w = c3644y.f13210b) == null) ? false : c3642w.f13207a, i10, i12, i13, i14, i11, i9, c5712c.f22653i);
    }

    /* renamed from: b */
    public final float m6731b() {
        return this.f13131d.m6881a();
    }

    /* renamed from: c */
    public final long m6732c(C10334d c10334d, int i8, C0061c c0061c) {
        int[] m7948s;
        RectF m11705R = AbstractC6577C.m11705R(c10334d);
        int i9 = (!AbstractC4881d.m8112r(i8, 0) && AbstractC4881d.m8112r(i8, 1)) ? 1 : 0;
        C0236j c0236j = new C0236j(6, c0061c);
        int i10 = Build.VERSION.SDK_INT;
        C3721A c3721a = this.f13131d;
        if (i10 >= 34) {
            c3721a.getClass();
            m7948s = C3724b.f13521a.m6892a(c3721a, m11705R, i9, c0236j);
        } else {
            m7948s = AbstractC4802a.m7948s(c3721a, c3721a.f13506e, c3721a.m6883c(), m11705R, i9, c0236j);
        }
        return m7948s == null ? C3616L.f13119b : AbstractC3489c.m6471m(m7948s[0], m7948s[1]);
    }

    /* renamed from: d */
    public final float m6733d() {
        return C6446a.m11061h(this.f13130c);
    }

    /* renamed from: e */
    public final void m6734e(InterfaceC10545u interfaceC10545u) {
        Canvas m17021b = AbstractC10526e.m17021b(interfaceC10545u);
        C3721A c3721a = this.f13131d;
        if (c3721a.f13504c) {
            m17021b.save();
            m17021b.clipRect(0.0f, 0.0f, m6733d(), m6731b());
        }
        if (m17021b.getClipBounds(c3721a.f13516o)) {
            int i8 = c3721a.f13508g;
            if (i8 != 0) {
                m17021b.translate(0.0f, i8);
            }
            C3748z c3748z = AbstractC3722B.f13518a;
            c3748z.f13561a = m17021b;
            c3721a.f13506e.draw(c3748z);
            if (i8 != 0) {
                m17021b.translate(0.0f, (-1) * i8);
            }
        }
        if (c3721a.f13504c) {
            m17021b.restore();
        }
    }

    /* renamed from: f */
    public final void m6735f(InterfaceC10545u interfaceC10545u, long j8, C10519a0 c10519a0, C6308j c6308j, AbstractC10743e abstractC10743e) {
        C5713d c5713d = this.f13128a.f22651g;
        int i8 = c5713d.f22659c;
        c5713d.m9520d(j8);
        c5713d.m9522f(c10519a0);
        c5713d.m9523g(c6308j);
        c5713d.m9521e(abstractC10743e);
        c5713d.m9518b(3);
        m6734e(interfaceC10545u);
        c5713d.m9518b(i8);
    }

    /* renamed from: g */
    public final void m6736g(InterfaceC10545u interfaceC10545u, AbstractC10543s abstractC10543s, float f8, C10519a0 c10519a0, C6308j c6308j, AbstractC10743e abstractC10743e) {
        C5713d c5713d = this.f13128a.f22651g;
        int i8 = c5713d.f22659c;
        c5713d.m9519c(abstractC10543s, AbstractC10102f.m16043J(m6733d(), m6731b()), f8);
        c5713d.m9522f(c10519a0);
        c5713d.m9523g(c6308j);
        c5713d.m9521e(abstractC10743e);
        c5713d.m9518b(3);
        m6734e(interfaceC10545u);
        c5713d.m9518b(i8);
    }
}
