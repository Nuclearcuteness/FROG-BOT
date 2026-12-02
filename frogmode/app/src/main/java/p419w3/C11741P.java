package p419w3;

import android.content.Context;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Base64;
import android.util.SparseArray;
import android.widget.FrameLayout;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import p008B.AbstractC0203L;
import p028D1.C0548t;
import p129P.AbstractC3489c;
import p188W.AbstractC5147m;
import p190W1.C5214b;
import p190W1.C5217e;
import p190W1.C5219g;
import p190W1.C5220h;
import p199X1.AbstractC5617G;
import p244c1.AbstractC6463r;
import p247c4.AbstractC6513v;
import p349o.AbstractC10303E;

/* renamed from: w3.P */
/* loaded from: classes3.dex */
public final class C11741P extends FrameLayout implements InterfaceC11735J {

    /* renamed from: m */
    public final C11744c f49681m;

    /* renamed from: n */
    public final C11739N f49682n;

    /* renamed from: o */
    public List f49683o;

    /* renamed from: p */
    public C11745d f49684p;

    /* renamed from: q */
    public float f49685q;

    /* renamed from: r */
    public int f49686r;

    /* renamed from: s */
    public float f49687s;

    public C11741P(Context context) {
        super(context, null);
        this.f49683o = Collections.EMPTY_LIST;
        this.f49684p = C11745d.f49696g;
        this.f49685q = 0.0533f;
        this.f49686r = 0;
        this.f49687s = 0.08f;
        C11744c c11744c = new C11744c(context);
        this.f49681m = c11744c;
        C11739N c11739n = new C11739N(context, null);
        this.f49682n = c11739n;
        c11739n.setBackgroundColor(0);
        addView(c11744c);
        addView(c11739n);
    }

    @Override // p419w3.InterfaceC11735J
    /* renamed from: a */
    public final void mo18957a(List list, C11745d c11745d, float f8, int i8, float f9) {
        this.f49684p = c11745d;
        this.f49685q = f8;
        this.f49686r = i8;
        this.f49687s = f9;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i9 = 0; i9 < list.size(); i9++) {
            C5214b c5214b = (C5214b) list.get(i9);
            if (c5214b.f21004d != null) {
                arrayList.add(c5214b);
            } else {
                arrayList2.add(c5214b);
            }
        }
        if (!this.f49683o.isEmpty() || !arrayList2.isEmpty()) {
            this.f49683o = arrayList2;
            m18959c();
        }
        this.f49681m.mo18957a(arrayList, c11745d, f8, i8, f9);
        invalidate();
    }

    /* renamed from: b */
    public final String m18958b(int i8, float f8) {
        float m11405J = AbstractC6513v.m11405J(i8, f8, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        if (m11405J == -3.4028235E38f) {
            return "unset";
        }
        Object[] objArr = {Float.valueOf(m11405J / getContext().getResources().getDisplayMetrics().density)};
        String str = AbstractC5617G.f22445a;
        return String.format(Locale.US, "%.2fpx", objArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x04af, code lost:
    
        if (((android.text.style.TypefaceSpan) r14).getFamily() != null) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x01ff, code lost:
    
        if (r3 != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0202, code lost:
    
        r30 = "left";
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x0205, code lost:
    
        if (r3 != false) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0538 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0251  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m18959c() {
        String format;
        char c6;
        String format2;
        boolean z8;
        float f8;
        int i8;
        String str;
        Layout.Alignment alignment;
        String str2;
        int i9;
        String str3;
        Object obj;
        String str4;
        String str5;
        CharSequence charSequence;
        Object obj2;
        String str6;
        String str7;
        int i10;
        float f9;
        String str8;
        String str9;
        C0548t c0548t;
        boolean z9;
        String str10;
        int i11;
        int i12;
        String str11;
        int i13;
        String format3;
        String str12;
        float f10;
        Layout.Alignment alignment2;
        int i14 = 2;
        int i15 = 1;
        StringBuilder sb = new StringBuilder();
        String m11176J = AbstractC6463r.m11176J(this.f49684p.f49697a);
        String m18958b = m18958b(this.f49686r, this.f49685q);
        Float valueOf = Float.valueOf(1.2f);
        C11745d c11745d = this.f49684p;
        int i16 = c11745d.f49700d;
        int i17 = c11745d.f49701e;
        if (i16 == 1) {
            Object[] objArr = {AbstractC6463r.m11176J(i17)};
            String str13 = AbstractC5617G.f22445a;
            format = String.format(Locale.US, "1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", objArr);
        } else if (i16 == 2) {
            String m11176J2 = AbstractC6463r.m11176J(i17);
            String str14 = AbstractC5617G.f22445a;
            Locale locale = Locale.US;
            format = "0.1em 0.12em 0.15em ".concat(m11176J2);
        } else if (i16 == 3) {
            String m11176J3 = AbstractC6463r.m11176J(i17);
            String str15 = AbstractC5617G.f22445a;
            Locale locale2 = Locale.US;
            format = "0.06em 0.08em 0.15em ".concat(m11176J3);
        } else if (i16 != 4) {
            format = "unset";
        } else {
            String m11176J4 = AbstractC6463r.m11176J(i17);
            String str16 = AbstractC5617G.f22445a;
            Locale locale3 = Locale.US;
            format = "-0.05em -0.05em 0.15em ".concat(m11176J4);
        }
        Object[] objArr2 = {m11176J, m18958b, valueOf, format};
        String str17 = AbstractC5617G.f22445a;
        sb.append(String.format(Locale.US, "<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", objArr2));
        HashMap hashMap = new HashMap();
        String m11176J5 = AbstractC6463r.m11176J(this.f49684p.f49698b);
        String str18 = "background-color:";
        StringBuilder sb2 = new StringBuilder("background-color:");
        sb2.append(m11176J5);
        String str19 = ";";
        sb2.append(";");
        hashMap.put(".default_bg,.default_bg *", sb2.toString());
        int i18 = 0;
        while (i18 < this.f49683o.size()) {
            C5214b c5214b = (C5214b) this.f49683o.get(i18);
            float f11 = c5214b.f21008h;
            float f12 = f11 != -3.4028235E38f ? f11 * 100.0f : 50.0f;
            int i19 = -100;
            int i20 = c5214b.f21009i;
            int i21 = i20 != i15 ? i20 != i14 ? 0 : -100 : -50;
            int i22 = c5214b.f21016p;
            float f13 = c5214b.f21005e;
            if (f13 != -3.4028235E38f) {
                c6 = 0;
                if (c5214b.f21006f != i15) {
                    Object[] objArr3 = new Object[i15];
                    objArr3[0] = Float.valueOf(f13 * 100.0f);
                    format2 = String.format(Locale.US, "%.2f%%", objArr3);
                    int i23 = c5214b.f21007g;
                    i19 = i22 == i15 ? -(i23 != i15 ? i23 != i14 ? 0 : -100 : -50) : i23 != i15 ? i23 != i14 ? 0 : -100 : -50;
                } else {
                    if (f13 >= 0.0f) {
                        Object[] objArr4 = new Object[i15];
                        objArr4[0] = Float.valueOf(f13 * 1.2f);
                        format2 = String.format(Locale.US, "%.2fem", objArr4);
                        z8 = false;
                    } else {
                        Object[] objArr5 = new Object[i15];
                        objArr5[0] = Float.valueOf(((-f13) - 1.0f) * 1.2f);
                        format2 = String.format(Locale.US, "%.2fem", objArr5);
                        z8 = true;
                    }
                    i19 = 0;
                    f8 = c5214b.f21010j;
                    if (f8 == -3.4028235E38f) {
                        i8 = i21;
                        Object[] objArr6 = new Object[i15];
                        objArr6[c6] = Float.valueOf(f8 * 100.0f);
                        str = String.format(Locale.US, "%.2f%%", objArr6);
                    } else {
                        i8 = i21;
                        str = "fit-content";
                    }
                    alignment = c5214b.f21002b;
                    if (alignment != null) {
                        str2 = str;
                        str3 = format2;
                        obj = "center";
                        i9 = 2;
                    } else {
                        int i24 = AbstractC11740O.f49680a[alignment.ordinal()];
                        str2 = str;
                        if (i24 != 1) {
                            i9 = 2;
                            if (i24 != 2) {
                                str3 = format2;
                                obj = "center";
                            } else {
                                str3 = format2;
                                obj = "end";
                            }
                        } else {
                            i9 = 2;
                            str3 = format2;
                            obj = "start";
                        }
                    }
                    String str20 = i22 == 1 ? i22 != i9 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
                    String m18958b2 = m18958b(c5214b.f21014n, c5214b.f21015o);
                    String m11176J6 = AbstractC6463r.m11176J(!c5214b.f21012l ? c5214b.f21013m : this.f49684p.f49699c);
                    String str21 = "right";
                    str4 = "top";
                    if (i22 == 1) {
                        if (i22 != 2) {
                            str21 = z8 ? "bottom" : "top";
                            str4 = "left";
                        }
                    }
                    if (i22 != 2 || i22 == 1) {
                        str5 = "height";
                    } else {
                        str5 = "width";
                        int i25 = i8;
                        i8 = i19;
                        i19 = i25;
                    }
                    float f14 = getContext().getResources().getDisplayMetrics().density;
                    Pattern pattern = AbstractC11733H.f49641a;
                    String str22 = str5;
                    charSequence = c5214b.f21001a;
                    if (charSequence != null) {
                        obj2 = obj;
                        c0548t = new C0548t("", false);
                        str6 = "";
                    } else {
                        obj2 = obj;
                        if (charSequence instanceof Spanned) {
                            str6 = "";
                            Spanned spanned = (Spanned) charSequence;
                            HashSet hashSet = new HashSet();
                            str7 = "end";
                            i10 = i18;
                            BackgroundColorSpan[] backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                            int i26 = 0;
                            for (int length = backgroundColorSpanArr.length; i26 < length; length = length) {
                                hashSet.add(Integer.valueOf(backgroundColorSpanArr[i26].getBackgroundColor()));
                                i26++;
                            }
                            HashMap hashMap2 = new HashMap();
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                int intValue = ((Integer) it.next()).intValue();
                                String m16467u = AbstractC10303E.m16467u(intValue, "bg_");
                                Iterator it2 = it;
                                String m8445p = AbstractC5147m.m8445p(".", m16467u, ",.", m16467u, " *");
                                String m11176J7 = AbstractC6463r.m11176J(intValue);
                                String str23 = AbstractC5617G.f22445a;
                                Locale locale4 = Locale.US;
                                hashMap2.put(m8445p, str18 + m11176J7 + str19);
                                it = it2;
                                f12 = f12;
                            }
                            f9 = f12;
                            SparseArray sparseArray = new SparseArray();
                            Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
                            int length2 = spans.length;
                            int i27 = 0;
                            while (i27 < length2) {
                                Object obj3 = spans[i27];
                                Object[] objArr7 = spans;
                                boolean z10 = obj3 instanceof StrikethroughSpan;
                                String str24 = null;
                                if (z10) {
                                    z9 = z10;
                                    format3 = "<span style='text-decoration:line-through;'>";
                                    str10 = str19;
                                } else {
                                    z9 = z10;
                                    if (obj3 instanceof ForegroundColorSpan) {
                                        String m11176J8 = AbstractC6463r.m11176J(((ForegroundColorSpan) obj3).getForegroundColor());
                                        String str25 = AbstractC5617G.f22445a;
                                        Locale locale5 = Locale.US;
                                        str10 = str19;
                                        format3 = AbstractC5147m.m8443n("<span style='color:", m11176J8, ";'>");
                                    } else {
                                        str10 = str19;
                                        if (obj3 instanceof BackgroundColorSpan) {
                                            int backgroundColor = ((BackgroundColorSpan) obj3).getBackgroundColor();
                                            String str26 = AbstractC5617G.f22445a;
                                            Locale locale6 = Locale.US;
                                            i11 = length2;
                                            format3 = AbstractC0203L.m513n("<span class='bg_", backgroundColor, "'>");
                                        } else {
                                            i11 = length2;
                                            if (obj3 instanceof C5217e) {
                                                format3 = "<span style='text-combine-upright:all;'>";
                                            } else if (obj3 instanceof AbsoluteSizeSpan) {
                                                Object[] objArr8 = {Float.valueOf(((AbsoluteSizeSpan) obj3).getDip() ? r5.getSize() : r5.getSize() / f14)};
                                                String str27 = AbstractC5617G.f22445a;
                                                format3 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr8);
                                            } else if (obj3 instanceof RelativeSizeSpan) {
                                                Object[] objArr9 = {Float.valueOf(((RelativeSizeSpan) obj3).getSizeChange() * 100.0f)};
                                                String str28 = AbstractC5617G.f22445a;
                                                format3 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr9);
                                            } else {
                                                if (obj3 instanceof TypefaceSpan) {
                                                    String family = ((TypefaceSpan) obj3).getFamily();
                                                    if (family != null) {
                                                        String str29 = AbstractC5617G.f22445a;
                                                        Locale locale7 = Locale.US;
                                                        format3 = AbstractC5147m.m8443n("<span style='font-family:\"", family, "\";'>");
                                                    }
                                                    i12 = i27;
                                                    str11 = str18;
                                                    format3 = null;
                                                } else if (obj3 instanceof StyleSpan) {
                                                    int style = ((StyleSpan) obj3).getStyle();
                                                    if (style == 1) {
                                                        format3 = "<b>";
                                                    } else if (style != 2) {
                                                        if (style == 3) {
                                                            format3 = "<b><i>";
                                                        }
                                                        i12 = i27;
                                                        str11 = str18;
                                                        format3 = null;
                                                    } else {
                                                        format3 = "<i>";
                                                    }
                                                } else if (obj3 instanceof C5219g) {
                                                    int i28 = ((C5219g) obj3).f21033b;
                                                    if (i28 == -1) {
                                                        format3 = "<ruby style='ruby-position:unset;'>";
                                                    } else if (i28 != 1) {
                                                        if (i28 == 2) {
                                                            format3 = "<ruby style='ruby-position:under;'>";
                                                        }
                                                        i12 = i27;
                                                        str11 = str18;
                                                        format3 = null;
                                                    } else {
                                                        format3 = "<ruby style='ruby-position:over;'>";
                                                    }
                                                } else if (obj3 instanceof UnderlineSpan) {
                                                    format3 = "<u>";
                                                } else {
                                                    if (obj3 instanceof C5220h) {
                                                        C5220h c5220h = (C5220h) obj3;
                                                        int i29 = c5220h.f21037a;
                                                        StringBuilder sb3 = new StringBuilder();
                                                        i12 = i27;
                                                        int i30 = c5220h.f21038b;
                                                        str11 = str18;
                                                        if (i30 != 1) {
                                                            i13 = 2;
                                                            if (i30 == 2) {
                                                                sb3.append("open ");
                                                            }
                                                        } else {
                                                            i13 = 2;
                                                            sb3.append("filled ");
                                                        }
                                                        if (i29 == 0) {
                                                            sb3.append("none");
                                                        } else if (i29 == 1) {
                                                            sb3.append("circle");
                                                        } else if (i29 == i13) {
                                                            sb3.append("dot");
                                                        } else if (i29 != 3) {
                                                            sb3.append("unset");
                                                        } else {
                                                            sb3.append("sesame");
                                                        }
                                                        Object[] objArr10 = {sb3.toString(), c5220h.f21039c != 2 ? "over right" : "under left"};
                                                        String str30 = AbstractC5617G.f22445a;
                                                        format3 = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr10);
                                                    }
                                                    i12 = i27;
                                                    str11 = str18;
                                                    format3 = null;
                                                }
                                                if (!z9 && !(obj3 instanceof ForegroundColorSpan) && !(obj3 instanceof BackgroundColorSpan) && !(obj3 instanceof C5217e) && !(obj3 instanceof AbsoluteSizeSpan) && !(obj3 instanceof RelativeSizeSpan) && !(obj3 instanceof C5220h)) {
                                                    if (obj3 instanceof TypefaceSpan) {
                                                        if (obj3 instanceof StyleSpan) {
                                                            int style2 = ((StyleSpan) obj3).getStyle();
                                                            if (style2 == 1) {
                                                                str24 = "</b>";
                                                            } else if (style2 == 2) {
                                                                str24 = "</i>";
                                                            } else if (style2 == 3) {
                                                                str24 = "</i></b>";
                                                            }
                                                        } else if (obj3 instanceof C5219g) {
                                                            str24 = "<rt>" + AbstractC11733H.m18955a(((C5219g) obj3).f21032a) + "</rt></ruby>";
                                                        } else if (obj3 instanceof UnderlineSpan) {
                                                            str24 = "</u>";
                                                        }
                                                    }
                                                    str12 = str24;
                                                    int spanStart = spanned.getSpanStart(obj3);
                                                    int spanEnd = spanned.getSpanEnd(obj3);
                                                    if (format3 != null) {
                                                        str12.getClass();
                                                        C11731F c11731f = new C11731F(spanStart, spanEnd, format3, str12);
                                                        C11732G c11732g = (C11732G) sparseArray.get(spanStart);
                                                        if (c11732g == null) {
                                                            c11732g = new C11732G();
                                                            sparseArray.put(spanStart, c11732g);
                                                        }
                                                        c11732g.f49639a.add(c11731f);
                                                        C11732G c11732g2 = (C11732G) sparseArray.get(spanEnd);
                                                        if (c11732g2 == null) {
                                                            c11732g2 = new C11732G();
                                                            sparseArray.put(spanEnd, c11732g2);
                                                        }
                                                        c11732g2.f49640b.add(c11731f);
                                                    }
                                                    i27 = i12 + 1;
                                                    spans = objArr7;
                                                    str19 = str10;
                                                    length2 = i11;
                                                    str18 = str11;
                                                }
                                                str12 = "</span>";
                                                int spanStart2 = spanned.getSpanStart(obj3);
                                                int spanEnd2 = spanned.getSpanEnd(obj3);
                                                if (format3 != null) {
                                                }
                                                i27 = i12 + 1;
                                                spans = objArr7;
                                                str19 = str10;
                                                length2 = i11;
                                                str18 = str11;
                                            }
                                        }
                                        i12 = i27;
                                        str11 = str18;
                                        if (!z9) {
                                            if (obj3 instanceof TypefaceSpan) {
                                            }
                                            str12 = str24;
                                            int spanStart22 = spanned.getSpanStart(obj3);
                                            int spanEnd22 = spanned.getSpanEnd(obj3);
                                            if (format3 != null) {
                                            }
                                            i27 = i12 + 1;
                                            spans = objArr7;
                                            str19 = str10;
                                            length2 = i11;
                                            str18 = str11;
                                        }
                                        str12 = "</span>";
                                        int spanStart222 = spanned.getSpanStart(obj3);
                                        int spanEnd222 = spanned.getSpanEnd(obj3);
                                        if (format3 != null) {
                                        }
                                        i27 = i12 + 1;
                                        spans = objArr7;
                                        str19 = str10;
                                        length2 = i11;
                                        str18 = str11;
                                    }
                                }
                                i11 = length2;
                                i12 = i27;
                                str11 = str18;
                                if (!z9) {
                                }
                                str12 = "</span>";
                                int spanStart2222 = spanned.getSpanStart(obj3);
                                int spanEnd2222 = spanned.getSpanEnd(obj3);
                                if (format3 != null) {
                                }
                                i27 = i12 + 1;
                                spans = objArr7;
                                str19 = str10;
                                length2 = i11;
                                str18 = str11;
                            }
                            str8 = str19;
                            str9 = str18;
                            StringBuilder sb4 = new StringBuilder(spanned.length());
                            int i31 = 0;
                            int i32 = 0;
                            while (i31 < sparseArray.size()) {
                                int keyAt = sparseArray.keyAt(i31);
                                sb4.append(AbstractC11733H.m18955a(spanned.subSequence(i32, keyAt)));
                                C11732G c11732g3 = (C11732G) sparseArray.get(keyAt);
                                Collections.sort(c11732g3.f49640b, C11731F.f49634f);
                                ArrayList arrayList = c11732g3.f49640b;
                                int size = arrayList.size();
                                SparseArray sparseArray2 = sparseArray;
                                for (int i33 = 0; i33 < size; i33++) {
                                    sb4.append(((C11731F) arrayList.get(i33)).f49638d);
                                }
                                ArrayList arrayList2 = c11732g3.f49639a;
                                Collections.sort(arrayList2, C11731F.f49633e);
                                int size2 = arrayList2.size();
                                int i34 = 0;
                                while (i34 < size2) {
                                    Object obj4 = arrayList2.get(i34);
                                    i34++;
                                    sb4.append(((C11731F) obj4).f49637c);
                                }
                                i31++;
                                i32 = keyAt;
                                sparseArray = sparseArray2;
                            }
                            sb4.append(AbstractC11733H.m18955a(spanned.subSequence(i32, spanned.length())));
                            c0548t = new C0548t(sb4.toString(), false);
                            for (String str31 : hashMap.keySet()) {
                                String str32 = (String) hashMap.put(str31, (String) hashMap.get(str31));
                                AbstractC3489c.m6426F(str32 == null || str32.equals(hashMap.get(str31)));
                            }
                            Integer valueOf2 = Integer.valueOf(i10);
                            Float valueOf3 = Float.valueOf(f9);
                            Integer valueOf4 = Integer.valueOf(i19);
                            Integer valueOf5 = Integer.valueOf(i8);
                            f10 = c5214b.f21017q;
                            if (f10 != 0.0f) {
                                Object[] objArr11 = {(i22 == 2 || i22 == 1) ? "skewY" : "skewX", Float.valueOf(f10)};
                                String str33 = AbstractC5617G.f22445a;
                                str6 = String.format(Locale.US, "%s(%.2fdeg)", objArr11);
                            }
                            sb.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", valueOf2, str4, valueOf3, str21, str3, str22, str2, obj2, str20, m18958b2, m11176J6, valueOf4, valueOf5, str6));
                            sb.append("<span class='default_bg'>");
                            String str34 = c0548t.f1918m;
                            alignment2 = c5214b.f21003c;
                            if (alignment2 != null) {
                                int i35 = AbstractC11740O.f49680a[alignment2.ordinal()];
                                sb.append("<span style='display:inline-block; text-align:" + (i35 != 1 ? i35 != 2 ? "center" : str7 : "start") + ";'>");
                                sb.append(str34);
                                sb.append("</span>");
                            } else {
                                sb.append(str34);
                            }
                            sb.append("</span></div>");
                            i18 = i10 + 1;
                            str19 = str8;
                            str18 = str9;
                            i14 = 2;
                            i15 = 1;
                        } else {
                            str6 = "";
                            c0548t = new C0548t(AbstractC11733H.m18955a(charSequence), false);
                        }
                    }
                    str8 = str19;
                    str7 = "end";
                    i10 = i18;
                    str9 = str18;
                    f9 = f12;
                    while (r3.hasNext()) {
                    }
                    Integer valueOf22 = Integer.valueOf(i10);
                    Float valueOf32 = Float.valueOf(f9);
                    Integer valueOf42 = Integer.valueOf(i19);
                    Integer valueOf52 = Integer.valueOf(i8);
                    f10 = c5214b.f21017q;
                    if (f10 != 0.0f) {
                    }
                    sb.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", valueOf22, str4, valueOf32, str21, str3, str22, str2, obj2, str20, m18958b2, m11176J6, valueOf42, valueOf52, str6));
                    sb.append("<span class='default_bg'>");
                    String str342 = c0548t.f1918m;
                    alignment2 = c5214b.f21003c;
                    if (alignment2 != null) {
                    }
                    sb.append("</span></div>");
                    i18 = i10 + 1;
                    str19 = str8;
                    str18 = str9;
                    i14 = 2;
                    i15 = 1;
                }
            } else {
                c6 = 0;
                Object[] objArr12 = new Object[i15];
                objArr12[0] = Float.valueOf((1.0f - this.f49687s) * 100.0f);
                format2 = String.format(Locale.US, "%.2f%%", objArr12);
            }
            z8 = false;
            f8 = c5214b.f21010j;
            if (f8 == -3.4028235E38f) {
            }
            alignment = c5214b.f21002b;
            if (alignment != null) {
            }
            String str202 = i22 == 1 ? i22 != i9 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
            String m18958b22 = m18958b(c5214b.f21014n, c5214b.f21015o);
            String m11176J62 = AbstractC6463r.m11176J(!c5214b.f21012l ? c5214b.f21013m : this.f49684p.f49699c);
            String str212 = "right";
            str4 = "top";
            if (i22 == 1) {
            }
            if (i22 != 2) {
            }
            str5 = "height";
            float f142 = getContext().getResources().getDisplayMetrics().density;
            Pattern pattern2 = AbstractC11733H.f49641a;
            String str222 = str5;
            charSequence = c5214b.f21001a;
            if (charSequence != null) {
            }
            str8 = str19;
            str7 = "end";
            i10 = i18;
            str9 = str18;
            f9 = f12;
            while (r3.hasNext()) {
            }
            Integer valueOf222 = Integer.valueOf(i10);
            Float valueOf322 = Float.valueOf(f9);
            Integer valueOf422 = Integer.valueOf(i19);
            Integer valueOf522 = Integer.valueOf(i8);
            f10 = c5214b.f21017q;
            if (f10 != 0.0f) {
            }
            sb.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", valueOf222, str4, valueOf322, str212, str3, str222, str2, obj2, str202, m18958b22, m11176J62, valueOf422, valueOf522, str6));
            sb.append("<span class='default_bg'>");
            String str3422 = c0548t.f1918m;
            alignment2 = c5214b.f21003c;
            if (alignment2 != null) {
            }
            sb.append("</span></div>");
            i18 = i10 + 1;
            str19 = str8;
            str18 = str9;
            i14 = 2;
            i15 = 1;
        }
        sb.append("</div></body></html>");
        StringBuilder sb5 = new StringBuilder();
        sb5.append("<html><head><style>");
        for (String str35 : hashMap.keySet()) {
            sb5.append(str35);
            sb5.append("{");
            sb5.append((String) hashMap.get(str35));
            sb5.append("}");
        }
        sb5.append("</style></head>");
        sb.insert(0, (CharSequence) sb5);
        this.f49682n.loadData(Base64.encodeToString(sb.toString().getBytes(StandardCharsets.UTF_8), 1), "text/html", "base64");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        if (!z8 || this.f49683o.isEmpty()) {
            return;
        }
        m18959c();
    }
}
