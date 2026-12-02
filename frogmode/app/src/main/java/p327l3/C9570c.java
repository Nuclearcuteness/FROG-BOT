package p327l3;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import p058G5.AbstractC1302e;
import p190W1.C5213a;
import p190W1.C5217e;
import p190W1.C5219g;
import p190W1.C5220h;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p248c5.AbstractC6537b;

/* renamed from: l3.c */
/* loaded from: classes3.dex */
public final class C9570c {

    /* renamed from: a */
    public final String f40321a;

    /* renamed from: b */
    public final String f40322b;

    /* renamed from: c */
    public final boolean f40323c;

    /* renamed from: d */
    public final long f40324d;

    /* renamed from: e */
    public final long f40325e;

    /* renamed from: f */
    public final C9574g f40326f;

    /* renamed from: g */
    public final String[] f40327g;

    /* renamed from: h */
    public final String f40328h;

    /* renamed from: i */
    public final String f40329i;

    /* renamed from: j */
    public final C9570c f40330j;

    /* renamed from: k */
    public final HashMap f40331k;

    /* renamed from: l */
    public final HashMap f40332l;

    /* renamed from: m */
    public ArrayList f40333m;

    public C9570c(String str, String str2, long j8, long j9, C9574g c9574g, String[] strArr, String str3, String str4, C9570c c9570c) {
        this.f40321a = str;
        this.f40322b = str2;
        this.f40329i = str4;
        this.f40326f = c9574g;
        this.f40327g = strArr;
        this.f40323c = str2 != null;
        this.f40324d = j8;
        this.f40325e = j9;
        str3.getClass();
        this.f40328h = str3;
        this.f40330j = c9570c;
        this.f40331k = new HashMap();
        this.f40332l = new HashMap();
    }

    /* renamed from: a */
    public static C9570c m15868a(String str) {
        return new C9570c(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    /* renamed from: e */
    public static SpannableStringBuilder m15869e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            C5213a c5213a = new C5213a();
            c5213a.f20963a = new SpannableStringBuilder();
            c5213a.f20964b = null;
            treeMap.put(str, c5213a);
        }
        CharSequence charSequence = ((C5213a) treeMap.get(str)).f20963a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    /* renamed from: b */
    public final C9570c m15870b(int i8) {
        ArrayList arrayList = this.f40333m;
        if (arrayList != null) {
            return (C9570c) arrayList.get(i8);
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: c */
    public final int m15871c() {
        ArrayList arrayList = this.f40333m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    /* renamed from: d */
    public final void m15872d(TreeSet treeSet, boolean z8) {
        String str = this.f40321a;
        boolean equals = "p".equals(str);
        boolean equals2 = "div".equals(str);
        if (z8 || equals || (equals2 && this.f40329i != null)) {
            long j8 = this.f40324d;
            if (j8 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j8));
            }
            long j9 = this.f40325e;
            if (j9 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j9));
            }
        }
        if (this.f40333m == null) {
            return;
        }
        for (int i8 = 0; i8 < this.f40333m.size(); i8++) {
            ((C9570c) this.f40333m.get(i8)).m15872d(treeSet, z8 || equals);
        }
    }

    /* renamed from: f */
    public final boolean m15873f(long j8) {
        long j9 = this.f40325e;
        long j10 = this.f40324d;
        if (j10 == -9223372036854775807L && j9 == -9223372036854775807L) {
            return true;
        }
        if (j10 <= j8 && j9 == -9223372036854775807L) {
            return true;
        }
        if (j10 != -9223372036854775807L || j8 >= j9) {
            return j10 <= j8 && j8 < j9;
        }
        return true;
    }

    /* renamed from: g */
    public final void m15874g(long j8, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.f40328h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (m15873f(j8) && "div".equals(this.f40321a) && (str2 = this.f40329i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i8 = 0; i8 < m15871c(); i8++) {
            m15870b(i8).m15874g(j8, str, arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02b1  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m15875h(long j8, Map map, HashMap hashMap, String str, TreeMap treeMap) {
        Iterator it;
        int i8;
        C9570c c9570c;
        C9574g m11491J;
        int i9;
        float f8;
        int i10;
        int i11;
        Map map2 = map;
        int i12 = -1;
        int i13 = 1;
        if (m15873f(j8)) {
            String str2 = this.f40328h;
            String str3 = "".equals(str2) ? str : str2;
            Iterator it2 = this.f40332l.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str4 = (String) entry.getKey();
                HashMap hashMap2 = this.f40331k;
                int intValue = hashMap2.containsKey(str4) ? ((Integer) hashMap2.get(str4)).intValue() : 0;
                int intValue2 = ((Integer) entry.getValue()).intValue();
                if (intValue != intValue2) {
                    C5213a c5213a = (C5213a) treeMap.get(str4);
                    c5213a.getClass();
                    C9573f c9573f = (C9573f) hashMap.get(str3);
                    c9573f.getClass();
                    C9574g m11491J2 = AbstractC6537b.m11491J(this.f40326f, this.f40327g, map2);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c5213a.f20963a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        c5213a.f20963a = spannableStringBuilder;
                        c5213a.f20964b = null;
                    }
                    if (m11491J2 != null) {
                        int i14 = m11491J2.f40363h;
                        if (((i14 == i12 && m11491J2.f40364i == i12) ? -1 : (i14 == i13 ? 1 : 0) | (m11491J2.f40364i == i13 ? 2 : 0)) != i12) {
                            int i15 = m11491J2.f40363h;
                            if (i15 == i12) {
                                if (m11491J2.f40364i == i12) {
                                    i13 = 1;
                                    i11 = -1;
                                    StyleSpan styleSpan = new StyleSpan(i11);
                                    i8 = 33;
                                    spannableStringBuilder.setSpan(styleSpan, intValue, intValue2, 33);
                                } else {
                                    i13 = 1;
                                }
                            }
                            i11 = (i15 == i13 ? 1 : 0) | (m11491J2.f40364i == i13 ? 2 : 0);
                            StyleSpan styleSpan2 = new StyleSpan(i11);
                            i8 = 33;
                            spannableStringBuilder.setSpan(styleSpan2, intValue, intValue2, 33);
                        } else {
                            i8 = 33;
                        }
                        if (m11491J2.f40361f == i13) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), intValue, intValue2, i8);
                        }
                        if (m11491J2.f40362g == i13) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), intValue, intValue2, i8);
                        }
                        if (m11491J2.f40358c) {
                            if (!m11491J2.f40358c) {
                                throw new IllegalStateException("Font color has not been defined.");
                            }
                            AbstractC1302e.m2729i(spannableStringBuilder, new ForegroundColorSpan(m11491J2.f40357b), intValue, intValue2);
                        }
                        if (m11491J2.f40360e) {
                            if (!m11491J2.f40360e) {
                                throw new IllegalStateException("Background color has not been defined.");
                            }
                            AbstractC1302e.m2729i(spannableStringBuilder, new BackgroundColorSpan(m11491J2.f40359d), intValue, intValue2);
                        }
                        if (m11491J2.f40356a != null) {
                            AbstractC1302e.m2729i(spannableStringBuilder, new TypefaceSpan(m11491J2.f40356a), intValue, intValue2);
                        }
                        C9569b c9569b = m11491J2.f40373r;
                        if (c9569b != null) {
                            int i16 = c9569b.f40318a;
                            if (i16 == i12) {
                                int i17 = c9573f.f40355j;
                                i16 = (i17 == 2 || i17 == 1) ? 3 : 1;
                                i10 = 1;
                            } else {
                                i10 = c9569b.f40319b;
                            }
                            int i18 = c9569b.f40320c;
                            if (i18 == -2) {
                                i18 = 1;
                            }
                            AbstractC1302e.m2729i(spannableStringBuilder, new C5220h(i16, i10, i18), intValue, intValue2);
                        }
                        int i19 = m11491J2.f40368m;
                        if (i19 == 2) {
                            C9570c c9570c2 = this.f40330j;
                            while (true) {
                                if (c9570c2 == null) {
                                    c9570c2 = null;
                                    break;
                                }
                                C9574g m11491J3 = AbstractC6537b.m11491J(c9570c2.f40326f, c9570c2.f40327g, map2);
                                if (m11491J3 != null && m11491J3.f40368m == 1) {
                                    break;
                                } else {
                                    c9570c2 = c9570c2.f40330j;
                                }
                            }
                            if (c9570c2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(c9570c2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        c9570c = null;
                                        break;
                                    }
                                    C9570c c9570c3 = (C9570c) arrayDeque.pop();
                                    C9574g m11491J4 = AbstractC6537b.m11491J(c9570c3.f40326f, c9570c3.f40327g, map2);
                                    if (m11491J4 != null && m11491J4.f40368m == 3) {
                                        c9570c = c9570c3;
                                        break;
                                    }
                                    for (int m15871c = c9570c3.m15871c() - 1; m15871c >= 0; m15871c--) {
                                        arrayDeque.push(c9570c3.m15870b(m15871c));
                                    }
                                }
                                if (c9570c != null) {
                                    if (c9570c.m15871c() != 1 || c9570c.m15870b(0).f40322b == null) {
                                        AbstractC5622e.m9360g("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                    } else {
                                        String str5 = c9570c.m15870b(0).f40322b;
                                        String str6 = AbstractC5617G.f22445a;
                                        C9574g m11491J5 = AbstractC6537b.m11491J(c9570c.f40326f, c9570c.f40327g, map2);
                                        int i20 = m11491J5 != null ? m11491J5.f40369n : -1;
                                        if (i20 == -1 && (m11491J = AbstractC6537b.m11491J(c9570c2.f40326f, c9570c2.f40327g, map2)) != null) {
                                            i20 = m11491J.f40369n;
                                        }
                                        spannableStringBuilder.setSpan(new C5219g(str5, i20), intValue, intValue2, 33);
                                    }
                                    if (m11491J2.f40372q == 1) {
                                        AbstractC1302e.m2729i(spannableStringBuilder, new C5217e(), intValue, intValue2);
                                    }
                                    i9 = m11491J2.f40365j;
                                    if (i9 != 1) {
                                        it = it2;
                                        f8 = 100.0f;
                                        AbstractC1302e.m2729i(spannableStringBuilder, new AbsoluteSizeSpan((int) m11491J2.f40366k, true), intValue, intValue2);
                                    } else if (i9 == 2) {
                                        it = it2;
                                        f8 = 100.0f;
                                        AbstractC1302e.m2729i(spannableStringBuilder, new RelativeSizeSpan(m11491J2.f40366k), intValue, intValue2);
                                    } else if (i9 != 3) {
                                        it = it2;
                                        f8 = 100.0f;
                                    } else {
                                        float f9 = m11491J2.f40366k / 100.0f;
                                        RelativeSizeSpan[] relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(intValue, intValue2, RelativeSizeSpan.class);
                                        int length = relativeSizeSpanArr.length;
                                        f8 = 100.0f;
                                        int i21 = 0;
                                        while (i21 < length) {
                                            RelativeSizeSpan relativeSizeSpan = relativeSizeSpanArr[i21];
                                            Iterator it3 = it2;
                                            if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= intValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) >= intValue2) {
                                                f9 = relativeSizeSpan.getSizeChange() * f9;
                                            }
                                            if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == intValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) == intValue2) {
                                                if (spannableStringBuilder.getSpanFlags(relativeSizeSpan) == 33) {
                                                    spannableStringBuilder.removeSpan(relativeSizeSpan);
                                                }
                                            }
                                            i21++;
                                            it2 = it3;
                                        }
                                        it = it2;
                                        spannableStringBuilder.setSpan(new RelativeSizeSpan(f9), intValue, intValue2, 33);
                                    }
                                    if (!"p".equals(this.f40321a)) {
                                        float f10 = m11491J2.f40374s;
                                        if (f10 != Float.MAX_VALUE) {
                                            c5213a.f20979q = (f10 * (-90.0f)) / f8;
                                        }
                                        Layout.Alignment alignment = m11491J2.f40370o;
                                        if (alignment != null) {
                                            c5213a.f20965c = alignment;
                                        }
                                        Layout.Alignment alignment2 = m11491J2.f40371p;
                                        if (alignment2 != null) {
                                            c5213a.f20966d = alignment2;
                                        }
                                    }
                                    map2 = map;
                                    it2 = it;
                                    i12 = -1;
                                    i13 = 1;
                                }
                            }
                        } else if (i19 == 3 || i19 == 4) {
                            spannableStringBuilder.setSpan(new C9568a(), intValue, intValue2, 33);
                        }
                        if (m11491J2.f40372q == 1) {
                        }
                        i9 = m11491J2.f40365j;
                        if (i9 != 1) {
                        }
                        if (!"p".equals(this.f40321a)) {
                        }
                        map2 = map;
                        it2 = it;
                        i12 = -1;
                        i13 = 1;
                    }
                }
                it = it2;
                map2 = map;
                it2 = it;
                i12 = -1;
                i13 = 1;
            }
            for (int i22 = 0; i22 < m15871c(); i22++) {
                m15870b(i22).m15875h(j8, map, hashMap, str3, treeMap);
            }
        }
    }

    /* renamed from: i */
    public final void m15876i(long j8, boolean z8, String str, TreeMap treeMap) {
        HashMap hashMap = this.f40331k;
        hashMap.clear();
        HashMap hashMap2 = this.f40332l;
        hashMap2.clear();
        String str2 = this.f40321a;
        if ("metadata".equals(str2)) {
            return;
        }
        String str3 = this.f40328h;
        String str4 = "".equals(str3) ? str : str3;
        if (this.f40323c && z8) {
            SpannableStringBuilder m15869e = m15869e(str4, treeMap);
            String str5 = this.f40322b;
            str5.getClass();
            m15869e.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && z8) {
            m15869e(str4, treeMap).append('\n');
            return;
        }
        if (m15873f(j8)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((C5213a) entry.getValue()).f20963a;
                charSequence.getClass();
                hashMap.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean equals = "p".equals(str2);
            for (int i8 = 0; i8 < m15871c(); i8++) {
                m15870b(i8).m15876i(j8, z8 || equals, str4, treeMap);
            }
            if (equals) {
                SpannableStringBuilder m15869e2 = m15869e(str4, treeMap);
                int length = m15869e2.length() - 1;
                while (length >= 0 && m15869e2.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && m15869e2.charAt(length) != '\n') {
                    m15869e2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((C5213a) entry2.getValue()).f20963a;
                charSequence2.getClass();
                hashMap2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
