package p064H2;

import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.text.BreakIterator;
import java.util.Arrays;
import java.util.Locale;
import p008B.AbstractC0203L;
import p050F6.AbstractC1145n;
import p085J7.AbstractC1965l;
import p095L.RunnableC2755h;
import p112N.C3139m;
import p129P.AbstractC3489c;
import p146R0.C3733k;
import p172U1.AbstractC4668T;
import p188W.AbstractC5147m;
import p192W3.RunnableC5244h;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5619b;
import p246c3.C6488r;
import p270f2.RunnableC7125f0;
import p349o.AbstractC10303E;
import p358p.AbstractC10422W;
import p358p.C10424X;
import p411v3.C11501f0;

/* renamed from: H2.f */
/* loaded from: classes3.dex */
public final class C1426f {

    /* renamed from: a */
    public final /* synthetic */ int f4954a;

    /* renamed from: b */
    public int f4955b;

    /* renamed from: c */
    public int f4956c;

    /* renamed from: d */
    public Object f4957d;

    /* renamed from: e */
    public Object f4958e;

    public /* synthetic */ C1426f(int i8, byte b8) {
        this.f4954a = i8;
    }

    /* renamed from: h */
    public static Handler m3108h() {
        return new Handler(Looper.getMainLooper());
    }

    /* renamed from: a */
    public synchronized void m3109a(long j8, Object obj) {
        if (this.f4956c > 0) {
            if (j8 <= ((long[]) this.f4957d)[((this.f4955b + r0) - 1) % ((Object[]) this.f4958e).length]) {
                m3114f();
            }
        }
        m3115g();
        int i8 = this.f4955b;
        int i9 = this.f4956c;
        Object[] objArr = (Object[]) this.f4958e;
        int length = (i8 + i9) % objArr.length;
        ((long[]) this.f4957d)[length] = j8;
        objArr[length] = obj;
        this.f4956c = i9 + 1;
    }

    /* renamed from: b */
    public C11501f0 m3110b() {
        return new C11501f0(this.f4955b, this.f4956c, (String) this.f4957d, (String) this.f4958e);
    }

    /* renamed from: c */
    public void m3111c(int i8) {
        m3108h().post(new RunnableC2755h(this, i8, 5));
    }

    /* renamed from: d */
    public void m3112d(Typeface typeface) {
        m3108h().post(new RunnableC7125f0(this, 13, typeface));
    }

    /* renamed from: e */
    public void m3113e(int i8) {
        int i9 = this.f4955b;
        int i10 = this.f4956c;
        if (i8 > i10 || i9 > i8) {
            throw new IllegalArgumentException(AbstractC5147m.m8446q(AbstractC0203L.m517r(i8, i9, "Invalid offset: ", ". Valid range is [", " , "), i10, ']').toString());
        }
    }

    /* renamed from: f */
    public synchronized void m3114f() {
        this.f4955b = 0;
        this.f4956c = 0;
        Arrays.fill((Object[]) this.f4958e, (Object) null);
    }

    /* renamed from: g */
    public void m3115g() {
        int length = ((Object[]) this.f4958e).length;
        if (this.f4956c < length) {
            return;
        }
        int i8 = length * 2;
        long[] jArr = new long[i8];
        Object[] objArr = new Object[i8];
        int i9 = this.f4955b;
        int i10 = length - i9;
        System.arraycopy((long[]) this.f4957d, i9, jArr, 0, i10);
        System.arraycopy((Object[]) this.f4958e, this.f4955b, objArr, 0, i10);
        int i11 = this.f4955b;
        if (i11 > 0) {
            System.arraycopy((long[]) this.f4957d, 0, jArr, i10, i11);
            System.arraycopy((Object[]) this.f4958e, 0, objArr, i10, this.f4955b);
        }
        this.f4957d = jArr;
        this.f4958e = objArr;
        this.f4955b = 0;
    }

    /* renamed from: i */
    public int m3116i() {
        C3139m c3139m = (C3139m) this.f4958e;
        if (c3139m == null) {
            return ((String) this.f4957d).length();
        }
        return (c3139m.f11241b - c3139m.m5532d()) + (((String) this.f4957d).length() - (this.f4956c - this.f4955b));
    }

    /* renamed from: j */
    public boolean m3117j(int i8) {
        return i8 <= this.f4956c && this.f4955b + 1 <= i8 && Character.isLetterOrDigit(Character.codePointBefore((CharSequence) this.f4957d, i8));
    }

    /* renamed from: k */
    public boolean m3118k(int i8) {
        int i9 = this.f4955b + 1;
        if (i8 > this.f4956c || i9 > i8) {
            return false;
        }
        return AbstractC1965l.m4101C(Character.codePointBefore((CharSequence) this.f4957d, i8));
    }

    /* renamed from: l */
    public boolean m3119l(int i8) {
        return i8 < this.f4956c && this.f4955b <= i8 && Character.isLetterOrDigit(Character.codePointAt((CharSequence) this.f4957d, i8));
    }

    /* renamed from: m */
    public boolean m3120m(int i8) {
        if (i8 >= this.f4956c || this.f4955b > i8) {
            return false;
        }
        return AbstractC1965l.m4101C(Character.codePointAt((CharSequence) this.f4957d, i8));
    }

    /* renamed from: o */
    public void m3122o(Typeface typeface) {
        int i8;
        if (Build.VERSION.SDK_INT >= 28 && (i8 = this.f4955b) != -1) {
            typeface = AbstractC10422W.m16705a(typeface, i8, (this.f4956c & 2) != 0);
        }
        C10424X c10424x = (C10424X) this.f4958e;
        if (c10424x.f44401m) {
            c10424x.f44400l = typeface;
            TextView textView = (TextView) ((WeakReference) this.f4957d).get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new RunnableC5244h(textView, typeface, c10424x.f44398j, 4));
                } else {
                    textView.setTypeface(typeface, c10424x.f44398j);
                }
            }
        }
    }

    /* renamed from: p */
    public Object m3123p(long j8, boolean z8) {
        Object obj = null;
        long j9 = Long.MAX_VALUE;
        while (this.f4956c > 0) {
            long j10 = j8 - ((long[]) this.f4957d)[this.f4955b];
            if (j10 < 0 && (z8 || (-j10) >= j9)) {
                break;
            }
            obj = m3126s();
            j9 = j10;
        }
        return obj;
    }

    /* renamed from: q */
    public synchronized Object m3124q() {
        return this.f4956c == 0 ? null : m3126s();
    }

    /* renamed from: r */
    public synchronized Object m3125r(long j8) {
        return m3123p(j8, true);
    }

    /* renamed from: s */
    public Object m3126s() {
        AbstractC3489c.m6426F(this.f4956c > 0);
        Object[] objArr = (Object[]) this.f4958e;
        int i8 = this.f4955b;
        Object obj = objArr[i8];
        objArr[i8] = null;
        this.f4955b = (i8 + 1) % objArr.length;
        this.f4956c--;
        return obj;
    }

    /* renamed from: t */
    public void m3127t(int i8, int i9, String str) {
        if (i8 > i9) {
            throw new IllegalArgumentException(AbstractC0203L.m509j(i8, i9, "start index must be less than or equal to end index: ", " > ").toString());
        }
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "start must be non-negative, but was ").toString());
        }
        C3139m c3139m = (C3139m) this.f4958e;
        if (c3139m == null) {
            int max = Math.max(255, str.length() + 128);
            char[] cArr = new char[max];
            int min = Math.min(i8, 64);
            int min2 = Math.min(((String) this.f4957d).length() - i9, 64);
            String str2 = (String) this.f4957d;
            int i10 = i8 - min;
            AbstractC5444k.m9026f(str2, "null cannot be cast to non-null type java.lang.String");
            str2.getChars(i10, i8, cArr, 0);
            String str3 = (String) this.f4957d;
            int i11 = max - min2;
            int i12 = min2 + i9;
            AbstractC5444k.m9026f(str3, "null cannot be cast to non-null type java.lang.String");
            str3.getChars(i9, i12, cArr, i11);
            str.getChars(0, str.length(), cArr, min);
            int length = str.length() + min;
            C3139m c3139m2 = new C3139m(2, (byte) 0);
            c3139m2.f11241b = max;
            c3139m2.f11244e = cArr;
            c3139m2.f11242c = length;
            c3139m2.f11243d = i11;
            this.f4958e = c3139m2;
            this.f4955b = i10;
            this.f4956c = i12;
            return;
        }
        int i13 = this.f4955b;
        int i14 = i8 - i13;
        int i15 = i9 - i13;
        if (i14 < 0 || i15 > c3139m.f11241b - c3139m.m5532d()) {
            this.f4957d = toString();
            this.f4958e = null;
            this.f4955b = -1;
            this.f4956c = -1;
            m3127t(i8, i9, str);
            return;
        }
        int length2 = str.length() - (i15 - i14);
        if (length2 > c3139m.m5532d()) {
            int m5532d = length2 - c3139m.m5532d();
            int i16 = c3139m.f11241b;
            do {
                i16 *= 2;
            } while (i16 - c3139m.f11241b < m5532d);
            char[] cArr2 = new char[i16];
            AbstractC1145n.m2267a0((char[]) c3139m.f11244e, cArr2, 0, 0, c3139m.f11242c);
            int i17 = c3139m.f11241b;
            int i18 = c3139m.f11243d;
            int i19 = i17 - i18;
            int i20 = i16 - i19;
            AbstractC1145n.m2267a0((char[]) c3139m.f11244e, cArr2, i20, i18, i19 + i18);
            c3139m.f11244e = cArr2;
            c3139m.f11241b = i16;
            c3139m.f11243d = i20;
        }
        int i21 = c3139m.f11242c;
        if (i14 < i21 && i15 <= i21) {
            int i22 = i21 - i15;
            char[] cArr3 = (char[]) c3139m.f11244e;
            AbstractC1145n.m2267a0(cArr3, cArr3, c3139m.f11243d - i22, i15, i21);
            c3139m.f11242c = i14;
            c3139m.f11243d -= i22;
        } else if (i14 >= i21 || i15 < i21) {
            int m5532d2 = c3139m.m5532d() + i14;
            int m5532d3 = c3139m.m5532d() + i15;
            int i23 = c3139m.f11243d;
            char[] cArr4 = (char[]) c3139m.f11244e;
            AbstractC1145n.m2267a0(cArr4, cArr4, c3139m.f11242c, i23, m5532d2);
            c3139m.f11242c += m5532d2 - i23;
            c3139m.f11243d = m5532d3;
        } else {
            c3139m.f11243d = c3139m.m5532d() + i15;
            c3139m.f11242c = i14;
        }
        str.getChars(0, str.length(), (char[]) c3139m.f11244e, c3139m.f11242c);
        c3139m.f11242c = str.length() + c3139m.f11242c;
    }

    public String toString() {
        switch (this.f4954a) {
            case 3:
                C3139m c3139m = (C3139m) this.f4958e;
                if (c3139m == null) {
                    return (String) this.f4957d;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) this.f4957d, 0, this.f4955b);
                sb.append((char[]) c3139m.f11244e, 0, c3139m.f11242c);
                char[] cArr = (char[]) c3139m.f11244e;
                int i8 = c3139m.f11243d;
                sb.append(cArr, i8, c3139m.f11241b - i8);
                String str = (String) this.f4957d;
                sb.append((CharSequence) str, this.f4956c, str.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public void m3128u(String str) {
        String m7742q = AbstractC4668T.m7742q(str);
        AbstractC3489c.m6488y("Not an audio MIME type: " + m7742q, m7742q == null || AbstractC4668T.m7737l(m7742q));
        this.f4957d = m7742q;
    }

    /* renamed from: v */
    public void m3129v(String str) {
        String m7742q = AbstractC4668T.m7742q(str);
        AbstractC3489c.m6488y("Not a video MIME type: " + m7742q, m7742q == null || AbstractC4668T.m7741p(m7742q));
        this.f4958e = m7742q;
    }

    /* renamed from: w */
    public synchronized int m3130w() {
        return this.f4956c;
    }

    public C1426f(CharSequence charSequence, int i8, Locale locale) {
        this.f4954a = 2;
        this.f4957d = charSequence;
        if (charSequence.length() < 0) {
            throw new IllegalArgumentException("input start index is outside the CharSequence");
        }
        if (i8 < 0 || i8 > charSequence.length()) {
            throw new IllegalArgumentException("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.f4958e = wordInstance;
        this.f4955b = Math.max(0, -50);
        this.f4956c = Math.min(charSequence.length(), i8 + 50);
        wordInstance.setText(new C3733k(charSequence, i8));
    }

    public C1426f() {
        this.f4954a = 4;
        this.f4957d = new long[10];
        this.f4958e = new Object[10];
    }

    public C1426f(int i8, int i9, float[] fArr, float[] fArr2) {
        this.f4954a = 0;
        this.f4955b = i8;
        AbstractC3489c.m6489z(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
        this.f4957d = fArr;
        this.f4958e = fArr2;
        this.f4956c = i9;
    }

    public C1426f(C1426f c1426f) {
        this.f4954a = 1;
        float[] fArr = (float[]) c1426f.f4957d;
        this.f4955b = fArr.length / 3;
        this.f4957d = AbstractC5619b.m9335h(fArr);
        this.f4958e = AbstractC5619b.m9335h((float[]) c1426f.f4958e);
        int i8 = c1426f.f4956c;
        if (i8 == 1) {
            this.f4956c = 5;
        } else if (i8 != 2) {
            this.f4956c = 4;
        } else {
            this.f4956c = 6;
        }
    }

    public C1426f(C10424X c10424x, int i8, int i9, WeakReference weakReference) {
        this.f4954a = 6;
        this.f4958e = c10424x;
        this.f4955b = i8;
        this.f4956c = i9;
        this.f4957d = weakReference;
    }

    public C1426f(int i8) {
        this.f4954a = 5;
        this.f4957d = new C6488r[i8];
        this.f4956c = 0;
    }

    /* renamed from: n */
    public void m3121n(int i8) {
    }
}
