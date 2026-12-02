package p280g3;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import p129P.AbstractC3489c;

/* renamed from: g3.e */
/* loaded from: classes3.dex */
public final class C7480e {

    /* renamed from: A */
    public static final boolean[] f30828A;

    /* renamed from: B */
    public static final int[] f30829B;

    /* renamed from: C */
    public static final int[] f30830C;

    /* renamed from: D */
    public static final int[] f30831D;

    /* renamed from: E */
    public static final int[] f30832E;

    /* renamed from: v */
    public static final int f30833v = m12998c(2, 2, 2, 0);

    /* renamed from: w */
    public static final int f30834w;

    /* renamed from: x */
    public static final int[] f30835x;

    /* renamed from: y */
    public static final int[] f30836y;

    /* renamed from: z */
    public static final int[] f30837z;

    /* renamed from: a */
    public final ArrayList f30838a = new ArrayList();

    /* renamed from: b */
    public final SpannableStringBuilder f30839b = new SpannableStringBuilder();

    /* renamed from: c */
    public boolean f30840c;

    /* renamed from: d */
    public boolean f30841d;

    /* renamed from: e */
    public int f30842e;

    /* renamed from: f */
    public boolean f30843f;

    /* renamed from: g */
    public int f30844g;

    /* renamed from: h */
    public int f30845h;

    /* renamed from: i */
    public int f30846i;

    /* renamed from: j */
    public int f30847j;

    /* renamed from: k */
    public int f30848k;

    /* renamed from: l */
    public int f30849l;

    /* renamed from: m */
    public int f30850m;

    /* renamed from: n */
    public int f30851n;

    /* renamed from: o */
    public int f30852o;

    /* renamed from: p */
    public int f30853p;

    /* renamed from: q */
    public int f30854q;

    /* renamed from: r */
    public int f30855r;

    /* renamed from: s */
    public int f30856s;

    /* renamed from: t */
    public int f30857t;

    /* renamed from: u */
    public int f30858u;

    static {
        int m12998c = m12998c(0, 0, 0, 0);
        f30834w = m12998c;
        int m12998c2 = m12998c(0, 0, 0, 3);
        f30835x = new int[]{0, 0, 0, 0, 0, 2, 0};
        f30836y = new int[]{0, 0, 0, 0, 0, 0, 2};
        f30837z = new int[]{3, 3, 3, 3, 3, 3, 1};
        f30828A = new boolean[]{false, false, false, true, true, true, false};
        f30829B = new int[]{m12998c, m12998c2, m12998c, m12998c, m12998c2, m12998c, m12998c};
        f30830C = new int[]{0, 1, 2, 3, 4, 3, 4};
        f30831D = new int[]{0, 0, 0, 0, 0, 3, 3};
        f30832E = new int[]{m12998c, m12998c, m12998c, m12998c, m12998c, m12998c2, m12998c2};
    }

    public C7480e() {
        m13001d();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0027  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m12998c(int i8, int i9, int i10, int i11) {
        int i12;
        AbstractC3489c.m6422B(i8, 4);
        AbstractC3489c.m6422B(i9, 4);
        AbstractC3489c.m6422B(i10, 4);
        AbstractC3489c.m6422B(i11, 4);
        if (i11 != 0 && i11 != 1) {
            if (i11 == 2) {
                i12 = 127;
            } else if (i11 == 3) {
                i12 = 0;
            }
            return Color.argb(i12, i8 <= 1 ? 255 : 0, i9 <= 1 ? 255 : 0, i10 > 1 ? 255 : 0);
        }
        i12 = 255;
        return Color.argb(i12, i8 <= 1 ? 255 : 0, i9 <= 1 ? 255 : 0, i10 > 1 ? 255 : 0);
    }

    /* renamed from: a */
    public final void m12999a(char c6) {
        SpannableStringBuilder spannableStringBuilder = this.f30839b;
        if (c6 != '\n') {
            spannableStringBuilder.append(c6);
            return;
        }
        ArrayList arrayList = this.f30838a;
        arrayList.add(m13000b());
        spannableStringBuilder.clear();
        if (this.f30852o != -1) {
            this.f30852o = 0;
        }
        if (this.f30853p != -1) {
            this.f30853p = 0;
        }
        if (this.f30854q != -1) {
            this.f30854q = 0;
        }
        if (this.f30856s != -1) {
            this.f30856s = 0;
        }
        while (true) {
            if (arrayList.size() < this.f30847j && arrayList.size() < 15) {
                this.f30858u = arrayList.size();
                return;
            }
            arrayList.remove(0);
        }
    }

    /* renamed from: b */
    public final SpannableString m13000b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f30839b);
        int length = spannableStringBuilder.length();
        if (length > 0) {
            if (this.f30852o != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f30852o, length, 33);
            }
            if (this.f30853p != -1) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.f30853p, length, 33);
            }
            if (this.f30854q != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f30855r), this.f30854q, length, 33);
            }
            if (this.f30856s != -1) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f30857t), this.f30856s, length, 33);
            }
        }
        return new SpannableString(spannableStringBuilder);
    }

    /* renamed from: d */
    public final void m13001d() {
        this.f30838a.clear();
        this.f30839b.clear();
        this.f30852o = -1;
        this.f30853p = -1;
        this.f30854q = -1;
        this.f30856s = -1;
        this.f30858u = 0;
        this.f30840c = false;
        this.f30841d = false;
        this.f30842e = 4;
        this.f30843f = false;
        this.f30844g = 0;
        this.f30845h = 0;
        this.f30846i = 0;
        this.f30847j = 15;
        this.f30848k = 0;
        this.f30849l = 0;
        this.f30850m = 0;
        int i8 = f30834w;
        this.f30851n = i8;
        this.f30855r = f30833v;
        this.f30857t = i8;
    }

    /* renamed from: e */
    public final void m13002e(boolean z8, boolean z9) {
        int i8 = this.f30852o;
        SpannableStringBuilder spannableStringBuilder = this.f30839b;
        if (i8 != -1) {
            if (!z8) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f30852o, spannableStringBuilder.length(), 33);
                this.f30852o = -1;
            }
        } else if (z8) {
            this.f30852o = spannableStringBuilder.length();
        }
        if (this.f30853p == -1) {
            if (z9) {
                this.f30853p = spannableStringBuilder.length();
            }
        } else {
            if (z9) {
                return;
            }
            spannableStringBuilder.setSpan(new UnderlineSpan(), this.f30853p, spannableStringBuilder.length(), 33);
            this.f30853p = -1;
        }
    }

    /* renamed from: f */
    public final void m13003f(int i8, int i9) {
        int i10 = this.f30854q;
        SpannableStringBuilder spannableStringBuilder = this.f30839b;
        if (i10 != -1 && this.f30855r != i8) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f30855r), this.f30854q, spannableStringBuilder.length(), 33);
        }
        if (i8 != f30833v) {
            this.f30854q = spannableStringBuilder.length();
            this.f30855r = i8;
        }
        if (this.f30856s != -1 && this.f30857t != i9) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f30857t), this.f30856s, spannableStringBuilder.length(), 33);
        }
        if (i9 != f30834w) {
            this.f30856s = spannableStringBuilder.length();
            this.f30857t = i9;
        }
    }
}
