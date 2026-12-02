package p190W1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.ArrayList;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: W1.b */
/* loaded from: classes3.dex */
public final class C5214b {

    /* renamed from: A */
    public static final String f20981A;

    /* renamed from: B */
    public static final String f20982B;

    /* renamed from: C */
    public static final String f20983C;

    /* renamed from: D */
    public static final String f20984D;

    /* renamed from: E */
    public static final String f20985E;

    /* renamed from: F */
    public static final String f20986F;

    /* renamed from: G */
    public static final String f20987G;

    /* renamed from: H */
    public static final String f20988H;

    /* renamed from: I */
    public static final String f20989I;

    /* renamed from: J */
    public static final String f20990J;

    /* renamed from: K */
    public static final String f20991K;

    /* renamed from: L */
    public static final String f20992L;

    /* renamed from: s */
    public static final String f20993s;

    /* renamed from: t */
    public static final String f20994t;

    /* renamed from: u */
    public static final String f20995u;

    /* renamed from: v */
    public static final String f20996v;

    /* renamed from: w */
    public static final String f20997w;

    /* renamed from: x */
    public static final String f20998x;

    /* renamed from: y */
    public static final String f20999y;

    /* renamed from: z */
    public static final String f21000z;

    /* renamed from: a */
    public final CharSequence f21001a;

    /* renamed from: b */
    public final Layout.Alignment f21002b;

    /* renamed from: c */
    public final Layout.Alignment f21003c;

    /* renamed from: d */
    public final Bitmap f21004d;

    /* renamed from: e */
    public final float f21005e;

    /* renamed from: f */
    public final int f21006f;

    /* renamed from: g */
    public final int f21007g;

    /* renamed from: h */
    public final float f21008h;

    /* renamed from: i */
    public final int f21009i;

    /* renamed from: j */
    public final float f21010j;

    /* renamed from: k */
    public final float f21011k;

    /* renamed from: l */
    public final boolean f21012l;

    /* renamed from: m */
    public final int f21013m;

    /* renamed from: n */
    public final int f21014n;

    /* renamed from: o */
    public final float f21015o;

    /* renamed from: p */
    public final int f21016p;

    /* renamed from: q */
    public final float f21017q;

    /* renamed from: r */
    public final int f21018r;

    static {
        new C5214b("", null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
        String str = AbstractC5617G.f22445a;
        f20993s = Integer.toString(0, 36);
        f20994t = Integer.toString(17, 36);
        f20995u = Integer.toString(1, 36);
        f20996v = Integer.toString(2, 36);
        f20997w = Integer.toString(3, 36);
        f20998x = Integer.toString(18, 36);
        f20999y = Integer.toString(4, 36);
        f21000z = Integer.toString(5, 36);
        f20981A = Integer.toString(6, 36);
        f20982B = Integer.toString(7, 36);
        f20983C = Integer.toString(8, 36);
        f20984D = Integer.toString(9, 36);
        f20985E = Integer.toString(10, 36);
        f20986F = Integer.toString(11, 36);
        f20987G = Integer.toString(12, 36);
        f20988H = Integer.toString(13, 36);
        f20989I = Integer.toString(14, 36);
        f20990J = Integer.toString(15, 36);
        f20991K = Integer.toString(16, 36);
        f20992L = Integer.toString(19, 36);
    }

    public C5214b(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f8, int i8, int i9, float f9, int i10, int i11, float f10, float f11, float f12, boolean z8, int i12, int i13, float f13, int i14) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            AbstractC3489c.m6489z(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f21001a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f21001a = charSequence.toString();
        } else {
            this.f21001a = null;
        }
        this.f21002b = alignment;
        this.f21003c = alignment2;
        this.f21004d = bitmap;
        this.f21005e = f8;
        this.f21006f = i8;
        this.f21007g = i9;
        this.f21008h = f9;
        this.f21009i = i10;
        this.f21010j = f11;
        this.f21011k = f12;
        this.f21012l = z8;
        this.f21013m = i12;
        this.f21014n = i11;
        this.f21015o = f10;
        this.f21016p = i13;
        this.f21017q = f13;
        this.f21018r = i14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0118  */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v29, types: [android.text.Spannable, android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C5214b m8696b(Bundle bundle) {
        CharSequence charSequence;
        Bitmap bitmap;
        float f8;
        int i8;
        String str;
        int i9;
        float f9;
        String str2;
        int i10;
        ?? charSequence2 = bundle.getCharSequence(f20993s);
        boolean z8 = true;
        if (charSequence2 != 0) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f20994t);
            if (parcelableArrayList != null) {
                charSequence2 = SpannableString.valueOf(charSequence2);
                int size = parcelableArrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = parcelableArrayList.get(i11);
                    i11++;
                    Bundle bundle2 = (Bundle) obj;
                    int i12 = bundle2.getInt(AbstractC5216d.f21025a);
                    int i13 = bundle2.getInt(AbstractC5216d.f21026b);
                    int i14 = bundle2.getInt(AbstractC5216d.f21027c);
                    int i15 = bundle2.getInt(AbstractC5216d.f21028d, -1);
                    Bundle bundle3 = bundle2.getBundle(AbstractC5216d.f21029e);
                    if (i15 == 1) {
                        bundle3.getClass();
                        String string = bundle3.getString(C5219g.f21030c);
                        string.getClass();
                        charSequence2.setSpan(new C5219g(string, bundle3.getInt(C5219g.f21031d)), i12, i13, i14);
                    } else if (i15 == 2) {
                        bundle3.getClass();
                        charSequence2.setSpan(new C5220h(bundle3.getInt(C5220h.f21034d), bundle3.getInt(C5220h.f21035e), bundle3.getInt(C5220h.f21036f)), i12, i13, i14);
                    } else if (i15 == 3) {
                        charSequence2.setSpan(new C5217e(), i12, i13, i14);
                    } else if (i15 == 4) {
                        bundle3.getClass();
                        String string2 = bundle3.getString(C5221i.f21040b);
                        string2.getClass();
                        charSequence2.setSpan(new C5221i(string2), i12, i13, i14);
                    }
                }
            }
        } else {
            charSequence2 = 0;
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f20995u);
        Layout.Alignment alignment2 = alignment != null ? alignment : null;
        Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(f20996v);
        Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
        Bitmap bitmap2 = (Bitmap) bundle.getParcelable(f20997w);
        if (bitmap2 != null) {
            charSequence = null;
            bitmap = bitmap2;
        } else {
            byte[] byteArray = bundle.getByteArray(f20998x);
            if (byteArray != null) {
                bitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                charSequence = null;
            } else {
                charSequence = charSequence2;
                bitmap = null;
            }
        }
        String str3 = f20999y;
        if (bundle.containsKey(str3)) {
            String str4 = f21000z;
            if (bundle.containsKey(str4)) {
                f8 = bundle.getFloat(str3);
                i8 = bundle.getInt(str4);
                String str5 = f20981A;
                int i16 = !bundle.containsKey(str5) ? bundle.getInt(str5) : Integer.MIN_VALUE;
                String str6 = f20982B;
                float f10 = !bundle.containsKey(str6) ? bundle.getFloat(str6) : -3.4028235E38f;
                String str7 = f20983C;
                int i17 = !bundle.containsKey(str7) ? bundle.getInt(str7) : Integer.MIN_VALUE;
                str = f20985E;
                if (bundle.containsKey(str)) {
                    String str8 = f20984D;
                    if (bundle.containsKey(str8)) {
                        f9 = bundle.getFloat(str);
                        i9 = bundle.getInt(str8);
                        String str9 = f20986F;
                        float f11 = bundle.containsKey(str9) ? bundle.getFloat(str9) : -3.4028235E38f;
                        String str10 = f20987G;
                        float f12 = bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                        str2 = f20988H;
                        if (bundle.containsKey(str2)) {
                            i10 = bundle.getInt(str2);
                        } else {
                            z8 = false;
                            i10 = -16777216;
                        }
                        boolean z9 = !bundle.getBoolean(f20989I, false) ? false : z8;
                        String str11 = f20990J;
                        int i18 = bundle.containsKey(str11) ? bundle.getInt(str11) : Integer.MIN_VALUE;
                        String str12 = f20991K;
                        float f13 = bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                        String str13 = f20992L;
                        return new C5214b(charSequence, alignment2, alignment4, bitmap, f8, i8, i16, f10, i17, i9, f9, f11, f12, z9, i10, i18, f13, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                    }
                }
                i9 = Integer.MIN_VALUE;
                f9 = -3.4028235E38f;
                String str92 = f20986F;
                if (bundle.containsKey(str92)) {
                }
                String str102 = f20987G;
                if (bundle.containsKey(str102)) {
                }
                str2 = f20988H;
                if (bundle.containsKey(str2)) {
                }
                if (!bundle.getBoolean(f20989I, false)) {
                }
                String str112 = f20990J;
                if (bundle.containsKey(str112)) {
                }
                String str122 = f20991K;
                if (bundle.containsKey(str122)) {
                }
                String str132 = f20992L;
                return new C5214b(charSequence, alignment2, alignment4, bitmap, f8, i8, i16, f10, i17, i9, f9, f11, f12, z9, i10, i18, f13, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
            }
        }
        f8 = -3.4028235E38f;
        i8 = Integer.MIN_VALUE;
        String str52 = f20981A;
        if (!bundle.containsKey(str52)) {
        }
        String str62 = f20982B;
        if (!bundle.containsKey(str62)) {
        }
        String str72 = f20983C;
        if (!bundle.containsKey(str72)) {
        }
        str = f20985E;
        if (bundle.containsKey(str)) {
        }
        i9 = Integer.MIN_VALUE;
        f9 = -3.4028235E38f;
        String str922 = f20986F;
        if (bundle.containsKey(str922)) {
        }
        String str1022 = f20987G;
        if (bundle.containsKey(str1022)) {
        }
        str2 = f20988H;
        if (bundle.containsKey(str2)) {
        }
        if (!bundle.getBoolean(f20989I, false)) {
        }
        String str1122 = f20990J;
        if (bundle.containsKey(str1122)) {
        }
        String str1222 = f20991K;
        if (bundle.containsKey(str1222)) {
        }
        String str1322 = f20992L;
        return new C5214b(charSequence, alignment2, alignment4, bitmap, f8, i8, i16, f10, i17, i9, f9, f11, f12, z9, i10, i18, f13, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
    }

    /* renamed from: a */
    public final C5213a m8697a() {
        C5213a c5213a = new C5213a();
        c5213a.f20963a = this.f21001a;
        c5213a.f20964b = this.f21004d;
        c5213a.f20965c = this.f21002b;
        c5213a.f20966d = this.f21003c;
        c5213a.f20967e = this.f21005e;
        c5213a.f20968f = this.f21006f;
        c5213a.f20969g = this.f21007g;
        c5213a.f20970h = this.f21008h;
        c5213a.f20971i = this.f21009i;
        c5213a.f20972j = this.f21014n;
        c5213a.f20973k = this.f21015o;
        c5213a.f20974l = this.f21010j;
        c5213a.f20975m = this.f21011k;
        c5213a.f20976n = this.f21012l;
        c5213a.f20977o = this.f21013m;
        c5213a.f20978p = this.f21016p;
        c5213a.f20979q = this.f21017q;
        c5213a.f20980r = this.f21018r;
        return c5213a;
    }

    /* renamed from: c */
    public final Bundle m8698c() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f21001a;
        if (charSequence != null) {
            bundle.putCharSequence(f20993s, charSequence);
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                String str = AbstractC5216d.f21025a;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (C5219g c5219g : (C5219g[]) spanned.getSpans(0, spanned.length(), C5219g.class)) {
                    c5219g.getClass();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(C5219g.f21030c, c5219g.f21032a);
                    bundle2.putInt(C5219g.f21031d, c5219g.f21033b);
                    arrayList.add(AbstractC5216d.m8699a(spanned, c5219g, 1, bundle2));
                }
                for (C5220h c5220h : (C5220h[]) spanned.getSpans(0, spanned.length(), C5220h.class)) {
                    c5220h.getClass();
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt(C5220h.f21034d, c5220h.f21037a);
                    bundle3.putInt(C5220h.f21035e, c5220h.f21038b);
                    bundle3.putInt(C5220h.f21036f, c5220h.f21039c);
                    arrayList.add(AbstractC5216d.m8699a(spanned, c5220h, 2, bundle3));
                }
                for (C5217e c5217e : (C5217e[]) spanned.getSpans(0, spanned.length(), C5217e.class)) {
                    arrayList.add(AbstractC5216d.m8699a(spanned, c5217e, 3, null));
                }
                for (C5221i c5221i : (C5221i[]) spanned.getSpans(0, spanned.length(), C5221i.class)) {
                    c5221i.getClass();
                    Bundle bundle4 = new Bundle();
                    bundle4.putString(C5221i.f21040b, c5221i.f21041a);
                    arrayList.add(AbstractC5216d.m8699a(spanned, c5221i, 4, bundle4));
                }
                if (!arrayList.isEmpty()) {
                    bundle.putParcelableArrayList(f20994t, arrayList);
                }
            }
        }
        bundle.putSerializable(f20995u, this.f21002b);
        bundle.putSerializable(f20996v, this.f21003c);
        bundle.putFloat(f20999y, this.f21005e);
        bundle.putInt(f21000z, this.f21006f);
        bundle.putInt(f20981A, this.f21007g);
        bundle.putFloat(f20982B, this.f21008h);
        bundle.putInt(f20983C, this.f21009i);
        bundle.putInt(f20984D, this.f21014n);
        bundle.putFloat(f20985E, this.f21015o);
        bundle.putFloat(f20986F, this.f21010j);
        bundle.putFloat(f20987G, this.f21011k);
        bundle.putBoolean(f20989I, this.f21012l);
        bundle.putInt(f20988H, this.f21013m);
        bundle.putInt(f20990J, this.f21016p);
        bundle.putFloat(f20991K, this.f21017q);
        bundle.putInt(f20992L, this.f21018r);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5214b.class == obj.getClass()) {
            C5214b c5214b = (C5214b) obj;
            if (TextUtils.equals(this.f21001a, c5214b.f21001a) && this.f21002b == c5214b.f21002b && this.f21003c == c5214b.f21003c) {
                Bitmap bitmap = c5214b.f21004d;
                Bitmap bitmap2 = this.f21004d;
                if (bitmap2 != null ? !(bitmap == null || !bitmap2.sameAs(bitmap)) : bitmap == null) {
                    if (this.f21005e == c5214b.f21005e && this.f21006f == c5214b.f21006f && this.f21007g == c5214b.f21007g && this.f21008h == c5214b.f21008h && this.f21009i == c5214b.f21009i && this.f21010j == c5214b.f21010j && this.f21011k == c5214b.f21011k && this.f21012l == c5214b.f21012l && this.f21013m == c5214b.f21013m && this.f21014n == c5214b.f21014n && this.f21015o == c5214b.f21015o && this.f21016p == c5214b.f21016p && this.f21017q == c5214b.f21017q && this.f21018r == c5214b.f21018r) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f21001a, this.f21002b, this.f21003c, this.f21004d, Float.valueOf(this.f21005e), Integer.valueOf(this.f21006f), Integer.valueOf(this.f21007g), Float.valueOf(this.f21008h), Integer.valueOf(this.f21009i), Float.valueOf(this.f21010j), Float.valueOf(this.f21011k), Boolean.valueOf(this.f21012l), Integer.valueOf(this.f21013m), Integer.valueOf(this.f21014n), Float.valueOf(this.f21015o), Integer.valueOf(this.f21016p), Float.valueOf(this.f21017q), Integer.valueOf(this.f21018r));
    }
}
