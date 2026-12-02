package p207Y0;

import android.graphics.Typeface;
import android.os.Build;
import android.support.v4.media.session.C6062z;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import p009B0.C0307x;
import p017C.C0411k;
import p028D1.C0523C;
import p028D1.C0539k;
import p029D2.C0562c;
import p041E6.C0911j;
import p043F.C0977p;
import p129P.AbstractC3488b;
import p137Q0.AbstractC3626g;
import p137Q0.C3608D;
import p137Q0.C3617M;
import p137Q0.C3623d;
import p137Q0.C3640u;
import p137Q0.C3642w;
import p137Q0.C3644y;
import p137Q0.InterfaceC3639t;
import p146R0.C3733k;
import p146R0.C3736n;
import p163T0.C4459a;
import p163T0.C4460b;
import p163T0.C4463e;
import p163T0.C4464f;
import p163T0.C4465g;
import p163T0.C4466h;
import p163T0.C4468j;
import p163T0.C4469k;
import p163T0.C4470l;
import p180V0.AbstractC4860i;
import p180V0.C4867p;
import p180V0.C4868q;
import p180V0.C4871t;
import p180V0.InterfaceC4859h;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5444k;
import p198X0.AbstractC5610d;
import p198X0.C5608b;
import p198X0.InterfaceC5609c;
import p215Z0.C5785a;
import p224a1.C5864a;
import p224a1.C5865b;
import p235b1.C6299a;
import p235b1.C6305g;
import p235b1.C6308j;
import p235b1.C6312n;
import p235b1.C6313o;
import p235b1.C6314p;
import p235b1.InterfaceC6311m;
import p244c1.C6460o;
import p244c1.C6461p;
import p244c1.InterfaceC6447b;
import p248c5.AbstractC6537b;
import p266e7.AbstractC7049p;
import p350o0.C10333c;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10517Z;
import p359p0.AbstractC10543s;
import p359p0.C10519a0;
import p359p0.C10525d0;
import p359p0.C10548x;
import p377r0.AbstractC10743e;

/* renamed from: Y0.c */
/* loaded from: classes.dex */
public final class C5712c implements InterfaceC3639t {

    /* renamed from: a */
    public final String f22645a;

    /* renamed from: b */
    public final C3617M f22646b;

    /* renamed from: c */
    public final List f22647c;

    /* renamed from: d */
    public final List f22648d;

    /* renamed from: e */
    public final InterfaceC4859h f22649e;

    /* renamed from: f */
    public final InterfaceC6447b f22650f;

    /* renamed from: g */
    public final C5713d f22651g;

    /* renamed from: h */
    public final CharSequence f22652h;

    /* renamed from: i */
    public final C3736n f22653i;

    /* renamed from: j */
    public C6062z f22654j;

    /* renamed from: k */
    public final boolean f22655k;

    /* renamed from: l */
    public final int f22656l;

    /* JADX WARN: Code restructure failed: missing block: B:101:0x031f, code lost:
    
        if (p129P.AbstractC3488b.m6375P(r4.f13124b.f13197c) == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x0095, code lost:
    
        if (r11 == 1) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0125 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x07a8  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0261 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0305  */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [Q0.D] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r7v8, types: [android.text.Spannable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C5712c(String str, C3617M c3617m, List list, List list2, InterfaceC4859h interfaceC4859h, InterfaceC6447b interfaceC6447b) {
        Locale locale;
        int i8;
        C0411k c0411k;
        int i9;
        boolean m11155a;
        C4871t c4871t;
        C4867p c4867p;
        AbstractC4860i abstractC4860i;
        C5608b c5608b;
        String str2;
        C6312n c6312n;
        long j8;
        float f8;
        C3608D c3608d;
        String str3;
        float textSize;
        C3617M c3617m2;
        List list3;
        InterfaceC6447b interfaceC6447b2;
        boolean z8;
        CharSequence charSequence;
        boolean z9;
        C3640u c3640u;
        float m6383Z;
        int i10;
        C6313o c6313o;
        C0411k c0411k2;
        Throwable th;
        ArrayList arrayList;
        int size;
        int i11;
        C3608D c3608d2;
        ArrayList arrayList2;
        InterfaceC6447b interfaceC6447b3;
        int i12;
        int size2;
        int i13;
        boolean z10;
        int i14;
        int i15;
        InterfaceC6447b interfaceC6447b4;
        int i16;
        int i17;
        int i18;
        long j9;
        float m11153c;
        C3642w c3642w;
        List list4 = list;
        int i19 = 2;
        this.f22645a = str;
        this.f22646b = c3617m;
        this.f22647c = list4;
        this.f22648d = list2;
        this.f22649e = interfaceC4859h;
        this.f22650f = interfaceC6447b;
        float mo615b = interfaceC6447b.mo615b();
        C5713d c5713d = new C5713d(1);
        ((TextPaint) c5713d).density = mo615b;
        c5713d.f22658b = C6308j.f25491b;
        c5713d.f22659c = 3;
        c5713d.f22660d = C10519a0.f44660d;
        this.f22651g = c5713d;
        C3644y c3644y = c3617m.f13125c;
        C0307x c0307x = C5717h.f22669a;
        C0307x c0307x2 = C5717h.f22669a;
        InterfaceC5113U0 interfaceC5113U0 = (InterfaceC5113U0) c0307x2.f990n;
        if (interfaceC5113U0 == null) {
            if (C0539k.m1336c()) {
                interfaceC5113U0 = c0307x2.m747z();
                c0307x2.f990n = interfaceC5113U0;
            } else {
                interfaceC5113U0 = AbstractC5718i.f22670a;
            }
        }
        this.f22655k = ((Boolean) interfaceC5113U0.getValue()).booleanValue();
        C3640u c3640u2 = c3617m.f13124b;
        int i20 = c3640u2.f13196b;
        C3608D c3608d3 = c3617m.f13123a;
        C5608b c5608b2 = c3608d3.f13082k;
        if (i20 != 4) {
            if (i20 != 5) {
                if (i20 == 1) {
                    i8 = 0;
                } else if (i20 == 2) {
                    i8 = 1;
                } else {
                    if (i20 != 3 && i20 != Integer.MIN_VALUE) {
                        throw new IllegalStateException("Invalid TextDirection.");
                    }
                    int m11486E = AbstractC6537b.m11486E((c5608b2 == null || (locale = c5608b2.m9236a().f22427a) == null) ? Locale.getDefault() : locale);
                    if (m11486E != 0) {
                    }
                }
                this.f22656l = i8;
                c0411k = new C0411k(i19, this);
                C6314p c6314p = c3640u2.f13203i;
                c6314p = c6314p == null ? C6314p.f25503c : c6314p;
                c5713d.setFlags(c6314p.f25506b ? c5713d.getFlags() | 128 : c5713d.getFlags() & (-129));
                i9 = c6314p.f25505a;
                if (i9 == 1) {
                    c5713d.setFlags(c5713d.getFlags() | 64);
                    c5713d.setHinting(0);
                } else if (i9 == 2) {
                    c5713d.getFlags();
                    c5713d.setHinting(1);
                } else if (i9 == 3) {
                    c5713d.getFlags();
                    c5713d.setHinting(0);
                } else {
                    c5713d.getFlags();
                }
                boolean isEmpty = list4.isEmpty();
                long m11152b = C6460o.m11152b(c3608d3.f13073b);
                m11155a = C6461p.m11155a(m11152b, 4294967296L);
                long j10 = c3608d3.f13073b;
                if (m11155a) {
                    c5713d.setTextSize(interfaceC6447b.mo613V(j10));
                } else if (C6461p.m11155a(m11152b, 8589934592L)) {
                    c5713d.setTextSize(C6460o.m11153c(j10) * c5713d.getTextSize());
                }
                c4871t = c3608d3.f13074c;
                c4867p = c3608d3.f13075d;
                abstractC4860i = c3608d3.f13077f;
                if (abstractC4860i == null || c4867p != null || c4871t != null) {
                    c4871t = c4871t == null ? C4871t.f19472s : c4871t;
                    C4867p c4867p2 = new C4867p(c4867p != null ? c4867p.f19464a : 0);
                    C4868q c4868q = c3608d3.f13076e;
                    c5713d.setTypeface((Typeface) c0411k.mo358l(abstractC4860i, c4871t, c4867p2, new C4868q(c4868q != null ? c4868q.f19465a : 1)));
                }
                c5608b = c3608d3.f13082k;
                if (c5608b != null) {
                    C5608b c5608b3 = C5608b.f22428o;
                    InterfaceC5609c interfaceC5609c = AbstractC5610d.f22431a;
                    if (!c5608b.equals(interfaceC5609c.mo9000z())) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            C5785a.f22900a.m9609b(c5713d, c5608b);
                        } else {
                            c5713d.setTextLocale((c5608b.f22429m.isEmpty() ? interfaceC5609c.mo9000z().m9236a() : c5608b.m9236a()).f22427a);
                        }
                    }
                }
                str2 = c3608d3.f13078g;
                if (str2 != null && !str2.equals("")) {
                    c5713d.setFontFeatureSettings(str2);
                }
                c6312n = c3608d3.f13081j;
                if (c6312n != null && !c6312n.equals(C6312n.f25497c)) {
                    c5713d.setTextScaleX(c5713d.getTextScaleX() * c6312n.f25498a);
                    c5713d.setTextSkewX(c5713d.getTextSkewX() + c6312n.f25499b);
                }
                InterfaceC6311m interfaceC6311m = c3608d3.f13072a;
                c5713d.m9520d(interfaceC6311m.mo10872b());
                c5713d.m9519c(interfaceC6311m.mo10875e(), 9205357640488583168L, interfaceC6311m.mo10871a());
                c5713d.m9522f(c3608d3.f13085n);
                c5713d.m9523g(c3608d3.f13084m);
                c5713d.m9521e(c3608d3.f13087p);
                j8 = c3608d3.f13079h;
                if (C6461p.m11155a(C6460o.m11152b(j8), 4294967296L) || C6460o.m11153c(j8) == 0.0f) {
                    f8 = 0.0f;
                    if (C6461p.m11155a(C6460o.m11152b(j8), 8589934592L)) {
                        c5713d.setLetterSpacing(C6460o.m11153c(j8));
                    }
                } else {
                    float textScaleX = c5713d.getTextScaleX() * c5713d.getTextSize();
                    float mo613V = interfaceC6447b.mo613V(j8);
                    if (textScaleX != 0.0f) {
                        c5713d.setLetterSpacing(mo613V / textScaleX);
                    }
                    f8 = 0.0f;
                }
                boolean z11 = isEmpty && C6461p.m11155a(C6460o.m11152b(j8), 4294967296L) && C6460o.m11153c(j8) != f8;
                long j11 = C10548x.f44721i;
                long j12 = c3608d3.f13083l;
                boolean z12 = C10548x.m17062d(j12, j11) && !C10548x.m17062d(j12, C10548x.f44720h);
                C6299a c6299a = c3608d3.f13080i;
                boolean z13 = c6299a == null && Float.compare(c6299a.f25474a, 0.0f) != 0;
                c3608d = (!z11 || z12 || z13) ? new C3608D(0L, 0L, null, null, null, null, null, z11 ? j8 : C6460o.f26004c, z13 ? c6299a : null, null, null, z12 ? j12 : j11, null, null, 63103) : null;
                if (c3608d != null) {
                    int size3 = list4.size() + 1;
                    ArrayList arrayList3 = new ArrayList(size3);
                    int i21 = 0;
                    while (i21 < size3) {
                        arrayList3.add(i21 == 0 ? new C3623d(c3608d, 0, this.f22645a.length()) : (C3623d) this.f22647c.get(i21 - 1));
                        i21++;
                    }
                    list4 = arrayList3;
                }
                str3 = this.f22645a;
                textSize = this.f22651g.getTextSize();
                c3617m2 = this.f22646b;
                list3 = this.f22648d;
                interfaceC6447b2 = this.f22650f;
                z8 = this.f22655k;
                C5710a c5710a = AbstractC5711b.f22644a;
                if (z8 || !C0539k.m1336c()) {
                    charSequence = str3;
                } else {
                    C3644y c3644y2 = c3617m2.f13125c;
                    if (c3644y2 != null) {
                        C3642w c3642w2 = c3644y2.f13210b;
                    }
                    CharSequence m1340f = C0539k.m1335a().m1340f(0, str3.length(), 0, str3);
                    AbstractC5444k.m9025e(m1340f);
                    charSequence = m1340f;
                }
                CharSequence charSequence2 = (list4.isEmpty() && list3.isEmpty() && AbstractC5444k.m9023c(c3617m2.f13124b.f13198d, C6313o.f25500c)) ? charSequence : charSequence2;
                SpannableString spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
                if (AbstractC5444k.m9023c(c3617m2.f13123a.f13084m, C6308j.f25492c)) {
                    spannableString.setSpan(AbstractC5711b.f22644a, 0, str3.length(), 33);
                }
                C3644y c3644y3 = c3617m2.f13125c;
                z9 = (c3644y3 != null || (c3642w = c3644y3.f13210b) == null) ? false : c3642w.f13207a;
                c3640u = c3617m2.f13124b;
                if (z9 || c3640u.f13200f != null) {
                    C6305g c6305g = c3640u.f13200f;
                    c6305g = c6305g == null ? C6305g.f25484c : c6305g;
                    m6383Z = AbstractC3488b.m6383Z(c3640u.f13197c, textSize, interfaceC6447b2);
                    if (!Float.isNaN(m6383Z)) {
                        int length = (spannableString.length() == 0 || AbstractC7049p.m12355d1(spannableString) == '\n') ? spannableString.length() + 1 : spannableString.length();
                        int i22 = c6305g.f25486b;
                        i10 = 0;
                        spannableString.setSpan(new C4466h(m6383Z, length, (i22 & 1) > 0, (i22 & 16) > 0, c6305g.f25485a), 0, spannableString.length(), 33);
                        c6313o = c3640u.f13198d;
                        if (c6313o == null) {
                            long m6368I = AbstractC3488b.m6368I(i10);
                            long j13 = c6313o.f25501a;
                            boolean m11151a = C6460o.m11151a(j13, m6368I);
                            c0411k2 = c0411k;
                            th = null;
                            long j14 = c6313o.f25502b;
                            if ((!m11151a || !C6460o.m11151a(j14, AbstractC3488b.m6368I(0))) && !AbstractC3488b.m6375P(j13) && !AbstractC3488b.m6375P(j14)) {
                                long m11152b2 = C6460o.m11152b(j13);
                                if (C6461p.m11155a(m11152b2, 4294967296L)) {
                                    m11153c = interfaceC6447b2.mo613V(j13);
                                    j9 = 8589934592L;
                                } else {
                                    j9 = 8589934592L;
                                    m11153c = C6461p.m11155a(m11152b2, 8589934592L) ? C6460o.m11153c(j13) * textSize : 0.0f;
                                }
                                long m11152b3 = C6460o.m11152b(j14);
                                spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(m11153c), (int) Math.ceil(C6461p.m11155a(m11152b3, 4294967296L) ? interfaceC6447b2.mo613V(j14) : C6461p.m11155a(m11152b3, j9) ? C6460o.m11153c(j14) * textSize : 0.0f)), 0, spannableString.length(), 33);
                            }
                        } else {
                            c0411k2 = c0411k;
                            th = null;
                        }
                        arrayList = new ArrayList(list4.size());
                        size = list4.size();
                        for (i11 = 0; i11 < size; i11++) {
                            Object obj = list4.get(i11);
                            Object obj2 = ((C3623d) obj).f13143a;
                            C3608D c3608d4 = (C3608D) obj2;
                            if (c3608d4.f13077f != null || c3608d4.f13075d != null || c3608d4.f13074c != null || ((C3608D) obj2).f13076e != null) {
                                arrayList.add(obj);
                            }
                        }
                        C3608D c3608d5 = c3617m2.f13123a;
                        AbstractC4860i abstractC4860i2 = c3608d5.f13077f;
                        ?? c3608d6 = (abstractC4860i2 != null && c3608d5.f13075d == null && c3608d5.f13074c == null && c3608d5.f13076e == null) ? th : new C3608D(0L, 0L, c3608d5.f13074c, c3608d5.f13075d, c3608d5.f13076e, abstractC4860i2, null, 0L, null, null, null, 0L, null, null, 65475);
                        C0977p c0977p = new C0977p(spannableString, c0411k2, 1);
                        if (arrayList.size() <= 1) {
                            int size4 = arrayList.size();
                            int i23 = size4 * 2;
                            Integer[] numArr = new Integer[i23];
                            for (int i24 = 0; i24 < i23; i24++) {
                                numArr[i24] = 0;
                            }
                            int size5 = arrayList.size();
                            for (int i25 = 0; i25 < size5; i25++) {
                                C3623d c3623d = (C3623d) arrayList.get(i25);
                                numArr[i25] = Integer.valueOf(c3623d.f13144b);
                                numArr[i25 + size4] = Integer.valueOf(c3623d.f13145c);
                            }
                            Integer[] numArr2 = numArr;
                            if (numArr2.length > 1) {
                                Arrays.sort(numArr2);
                            }
                            if (i23 == 0) {
                                throw new NoSuchElementException("Array is empty.");
                            }
                            int intValue = numArr[0].intValue();
                            int i26 = 0;
                            C3608D c3608d7 = c3608d6;
                            while (i26 < i23) {
                                Integer num = numArr[i26];
                                int intValue2 = num.intValue();
                                if (intValue2 == intValue) {
                                    arrayList2 = arrayList;
                                    c3608d2 = c3608d7;
                                    interfaceC6447b3 = interfaceC6447b2;
                                    i12 = i23;
                                } else {
                                    int size6 = arrayList.size();
                                    c3608d2 = c3608d7;
                                    int i27 = 0;
                                    C3608D c3608d8 = c3608d7;
                                    while (i27 < size6) {
                                        ArrayList arrayList4 = arrayList;
                                        C3623d c3623d2 = (C3623d) arrayList.get(i27);
                                        InterfaceC6447b interfaceC6447b5 = interfaceC6447b2;
                                        int i28 = c3623d2.f13144b;
                                        int i29 = i23;
                                        int i30 = c3623d2.f13145c;
                                        if (i28 != i30 && AbstractC3626g.m6749c(intValue, intValue2, i28, i30)) {
                                            C3608D c3608d9 = (C3608D) c3623d2.f13143a;
                                            c3608d8 = c3608d8 != null ? c3608d8.m6694c(c3608d9) : c3608d9;
                                        }
                                        i27++;
                                        arrayList = arrayList4;
                                        i23 = i29;
                                        interfaceC6447b2 = interfaceC6447b5;
                                        c3608d8 = c3608d8;
                                    }
                                    arrayList2 = arrayList;
                                    interfaceC6447b3 = interfaceC6447b2;
                                    i12 = i23;
                                    if (c3608d8 != null) {
                                        c0977p.mo360e(c3608d8, Integer.valueOf(intValue), num);
                                    }
                                    intValue = intValue2;
                                }
                                i26++;
                                c3608d7 = c3608d2;
                                arrayList = arrayList2;
                                i23 = i12;
                                interfaceC6447b2 = interfaceC6447b3;
                            }
                        } else if (!arrayList.isEmpty()) {
                            C3608D c3608d10 = (C3608D) ((C3623d) arrayList.get(0)).f13143a;
                            c0977p.mo360e(c3608d6 != 0 ? c3608d6.m6694c(c3608d10) : c3608d10, Integer.valueOf(((C3623d) arrayList.get(0)).f13144b), Integer.valueOf(((C3623d) arrayList.get(0)).f13145c));
                        }
                        InterfaceC6447b interfaceC6447b6 = interfaceC6447b2;
                        size2 = list4.size();
                        i13 = 0;
                        z10 = false;
                        while (i13 < size2) {
                            C3623d c3623d3 = (C3623d) list4.get(i13);
                            int i31 = c3623d3.f13144b;
                            if (i31 < 0 || i31 >= spannableString.length() || (i16 = c3623d3.f13145c) <= i31 || i16 > spannableString.length()) {
                                i15 = size2;
                                interfaceC6447b4 = interfaceC6447b6;
                            } else {
                                C3608D c3608d11 = (C3608D) c3623d3.f13143a;
                                C6299a c6299a2 = c3608d11.f13080i;
                                int i32 = c3623d3.f13144b;
                                int i33 = c3623d3.f13145c;
                                if (c6299a2 != null) {
                                    spannableString.setSpan(new C4459a(c6299a2.f25474a), i32, i33, 33);
                                }
                                InterfaceC6311m interfaceC6311m2 = c3608d11.f13072a;
                                AbstractC3488b.m6385a0(spannableString, interfaceC6311m2.mo10872b(), i32, i33);
                                AbstractC10543s mo10875e = interfaceC6311m2.mo10875e();
                                float mo10871a = interfaceC6311m2.mo10871a();
                                if (mo10875e != null) {
                                    if (mo10875e instanceof C10525d0) {
                                        AbstractC3488b.m6385a0(spannableString, ((C10525d0) mo10875e).f44680a, i32, i33);
                                    } else {
                                        spannableString.setSpan(new C5865b((AbstractC10517Z) mo10875e, mo10871a), i32, i33, 33);
                                    }
                                }
                                C6308j c6308j = c3608d11.f13084m;
                                if (c6308j != null) {
                                    int i34 = c6308j.f25494a;
                                    spannableString.setSpan(new C4470l((i34 | 1) == i34, (i34 | 2) == i34), i32, i33, 33);
                                }
                                AbstractC3488b.m6387b0(spannableString, c3608d11.f13073b, interfaceC6447b6, i32, i33);
                                interfaceC6447b4 = interfaceC6447b6;
                                String str4 = c3608d11.f13078g;
                                if (str4 != null) {
                                    i17 = 33;
                                    spannableString.setSpan(new C4460b(0, str4), i32, i33, 33);
                                } else {
                                    i17 = 33;
                                }
                                C6312n c6312n2 = c3608d11.f13081j;
                                if (c6312n2 != null) {
                                    spannableString.setSpan(new ScaleXSpan(c6312n2.f25498a), i32, i33, i17);
                                    spannableString.setSpan(new C4469k(c6312n2.f25499b), i32, i33, i17);
                                }
                                AbstractC3488b.m6389c0(spannableString, c3608d11.f13082k, i32, i33);
                                long j15 = c3608d11.f13083l;
                                if (j15 != 16) {
                                    spannableString.setSpan(new BackgroundColorSpan(AbstractC10513V.m16884E(j15)), i32, i33, 33);
                                }
                                C10519a0 c10519a0 = c3608d11.f13085n;
                                if (c10519a0 != null) {
                                    int m16884E = AbstractC10513V.m16884E(c10519a0.f44661a);
                                    long j16 = c10519a0.f44662b;
                                    i15 = size2;
                                    float m16533f = C10333c.m16533f(j16);
                                    float m16534g = C10333c.m16534g(j16);
                                    float f9 = c10519a0.f44663c;
                                    C4468j c4468j = new C4468j(m16533f, m16534g, f9 == 0.0f ? Float.MIN_VALUE : f9, m16884E);
                                    i18 = 33;
                                    spannableString.setSpan(c4468j, i32, i33, 33);
                                } else {
                                    i15 = size2;
                                    i18 = 33;
                                }
                                AbstractC10743e abstractC10743e = c3608d11.f13087p;
                                if (abstractC10743e != null) {
                                    spannableString.setSpan(new C5864a(abstractC10743e), i32, i33, i18);
                                }
                                long j17 = c3608d11.f13079h;
                                if (C6461p.m11155a(C6460o.m11152b(j17), 4294967296L) || C6461p.m11155a(C6460o.m11152b(j17), 8589934592L)) {
                                    z10 = true;
                                }
                            }
                            i13++;
                            size2 = i15;
                            interfaceC6447b6 = interfaceC6447b4;
                        }
                        InterfaceC6447b interfaceC6447b7 = interfaceC6447b6;
                        if (z10) {
                            int size7 = list4.size();
                            for (int i35 = 0; i35 < size7; i35++) {
                                C3623d c3623d4 = (C3623d) list4.get(i35);
                                int i36 = c3623d4.f13144b;
                                C3608D c3608d12 = (C3608D) c3623d4.f13143a;
                                if (i36 >= 0 && i36 < spannableString.length() && (i14 = c3623d4.f13145c) > i36 && i14 <= spannableString.length()) {
                                    long j18 = c3608d12.f13079h;
                                    long m11152b4 = C6460o.m11152b(j18);
                                    Object c4464f = C6461p.m11155a(m11152b4, 4294967296L) ? new C4464f(interfaceC6447b7.mo613V(j18)) : C6461p.m11155a(m11152b4, 8589934592L) ? new C4463e(C6460o.m11153c(j18)) : th;
                                    if (c4464f != null) {
                                        spannableString.setSpan(c4464f, i36, i14, 33);
                                    }
                                }
                            }
                        }
                        charSequence2 = spannableString;
                        if (list3.size() > 0) {
                            C3623d c3623d5 = (C3623d) list3.get(0);
                            if (c3623d5.f13143a != null) {
                                throw new ClassCastException();
                            }
                            for (Object obj3 : spannableString.getSpans(c3623d5.f13144b, c3623d5.f13145c, C0523C.class)) {
                                spannableString.removeSpan((C0523C) obj3);
                            }
                            throw th;
                        }
                        this.f22652h = charSequence2;
                        this.f22653i = new C3736n(charSequence2, this.f22651g, this.f22656l);
                    }
                } else {
                    float m6383Z2 = AbstractC3488b.m6383Z(c3640u.f13197c, textSize, interfaceC6447b2);
                    if (!Float.isNaN(m6383Z2)) {
                        spannableString.setSpan(new C4465g(m6383Z2), 0, spannableString.length(), 33);
                    }
                }
                i10 = 0;
                c6313o = c3640u.f13198d;
                if (c6313o == null) {
                }
                arrayList = new ArrayList(list4.size());
                size = list4.size();
                while (i11 < size) {
                }
                C3608D c3608d52 = c3617m2.f13123a;
                AbstractC4860i abstractC4860i22 = c3608d52.f13077f;
                if (abstractC4860i22 != null) {
                }
                C0977p c0977p2 = new C0977p(spannableString, c0411k2, 1);
                if (arrayList.size() <= 1) {
                }
                InterfaceC6447b interfaceC6447b62 = interfaceC6447b2;
                size2 = list4.size();
                i13 = 0;
                z10 = false;
                while (i13 < size2) {
                }
                InterfaceC6447b interfaceC6447b72 = interfaceC6447b62;
                if (z10) {
                }
                charSequence2 = spannableString;
                if (list3.size() > 0) {
                }
                this.f22652h = charSequence2;
                this.f22653i = new C3736n(charSequence2, this.f22651g, this.f22656l);
            }
            i8 = 3;
            this.f22656l = i8;
            c0411k = new C0411k(i19, this);
            C6314p c6314p2 = c3640u2.f13203i;
            if (c6314p2 == null) {
            }
            c5713d.setFlags(c6314p2.f25506b ? c5713d.getFlags() | 128 : c5713d.getFlags() & (-129));
            i9 = c6314p2.f25505a;
            if (i9 == 1) {
            }
            boolean isEmpty2 = list4.isEmpty();
            long m11152b5 = C6460o.m11152b(c3608d3.f13073b);
            m11155a = C6461p.m11155a(m11152b5, 4294967296L);
            long j102 = c3608d3.f13073b;
            if (m11155a) {
            }
            c4871t = c3608d3.f13074c;
            c4867p = c3608d3.f13075d;
            abstractC4860i = c3608d3.f13077f;
            if (abstractC4860i == null) {
            }
            if (c4871t == null) {
            }
            C4867p c4867p22 = new C4867p(c4867p != null ? c4867p.f19464a : 0);
            C4868q c4868q2 = c3608d3.f13076e;
            c5713d.setTypeface((Typeface) c0411k.mo358l(abstractC4860i, c4871t, c4867p22, new C4868q(c4868q2 != null ? c4868q2.f19465a : 1)));
            c5608b = c3608d3.f13082k;
            if (c5608b != null) {
            }
            str2 = c3608d3.f13078g;
            if (str2 != null) {
                c5713d.setFontFeatureSettings(str2);
            }
            c6312n = c3608d3.f13081j;
            if (c6312n != null) {
                c5713d.setTextScaleX(c5713d.getTextScaleX() * c6312n.f25498a);
                c5713d.setTextSkewX(c5713d.getTextSkewX() + c6312n.f25499b);
            }
            InterfaceC6311m interfaceC6311m3 = c3608d3.f13072a;
            c5713d.m9520d(interfaceC6311m3.mo10872b());
            c5713d.m9519c(interfaceC6311m3.mo10875e(), 9205357640488583168L, interfaceC6311m3.mo10871a());
            c5713d.m9522f(c3608d3.f13085n);
            c5713d.m9523g(c3608d3.f13084m);
            c5713d.m9521e(c3608d3.f13087p);
            j8 = c3608d3.f13079h;
            if (C6461p.m11155a(C6460o.m11152b(j8), 4294967296L)) {
            }
            f8 = 0.0f;
            if (C6461p.m11155a(C6460o.m11152b(j8), 8589934592L)) {
            }
            if (isEmpty2) {
            }
            long j112 = C10548x.f44721i;
            long j122 = c3608d3.f13083l;
            if (C10548x.m17062d(j122, j112)) {
            }
            C6299a c6299a3 = c3608d3.f13080i;
            if (c6299a3 == null) {
            }
            if (z11) {
            }
            if (c3608d != null) {
            }
            str3 = this.f22645a;
            textSize = this.f22651g.getTextSize();
            c3617m2 = this.f22646b;
            list3 = this.f22648d;
            interfaceC6447b2 = this.f22650f;
            z8 = this.f22655k;
            C5710a c5710a2 = AbstractC5711b.f22644a;
            if (z8) {
            }
            charSequence = str3;
            if (list4.isEmpty()) {
            }
            if (charSequence instanceof Spannable) {
            }
            if (AbstractC5444k.m9023c(c3617m2.f13123a.f13084m, C6308j.f25492c)) {
            }
            C3644y c3644y32 = c3617m2.f13125c;
            if (c3644y32 != null) {
            }
            c3640u = c3617m2.f13124b;
            if (z9) {
            }
            C6305g c6305g2 = c3640u.f13200f;
            if (c6305g2 == null) {
            }
            m6383Z = AbstractC3488b.m6383Z(c3640u.f13197c, textSize, interfaceC6447b2);
            if (!Float.isNaN(m6383Z)) {
            }
            i10 = 0;
            c6313o = c3640u.f13198d;
            if (c6313o == null) {
            }
            arrayList = new ArrayList(list4.size());
            size = list4.size();
            while (i11 < size) {
            }
            C3608D c3608d522 = c3617m2.f13123a;
            AbstractC4860i abstractC4860i222 = c3608d522.f13077f;
            if (abstractC4860i222 != null) {
            }
            C0977p c0977p22 = new C0977p(spannableString, c0411k2, 1);
            if (arrayList.size() <= 1) {
            }
            InterfaceC6447b interfaceC6447b622 = interfaceC6447b2;
            size2 = list4.size();
            i13 = 0;
            z10 = false;
            while (i13 < size2) {
            }
            InterfaceC6447b interfaceC6447b722 = interfaceC6447b622;
            if (z10) {
            }
            charSequence2 = spannableString;
            if (list3.size() > 0) {
            }
            this.f22652h = charSequence2;
            this.f22653i = new C3736n(charSequence2, this.f22651g, this.f22656l);
        }
        i8 = 2;
        this.f22656l = i8;
        c0411k = new C0411k(i19, this);
        C6314p c6314p22 = c3640u2.f13203i;
        if (c6314p22 == null) {
        }
        c5713d.setFlags(c6314p22.f25506b ? c5713d.getFlags() | 128 : c5713d.getFlags() & (-129));
        i9 = c6314p22.f25505a;
        if (i9 == 1) {
        }
        boolean isEmpty22 = list4.isEmpty();
        long m11152b52 = C6460o.m11152b(c3608d3.f13073b);
        m11155a = C6461p.m11155a(m11152b52, 4294967296L);
        long j1022 = c3608d3.f13073b;
        if (m11155a) {
        }
        c4871t = c3608d3.f13074c;
        c4867p = c3608d3.f13075d;
        abstractC4860i = c3608d3.f13077f;
        if (abstractC4860i == null) {
        }
        if (c4871t == null) {
        }
        C4867p c4867p222 = new C4867p(c4867p != null ? c4867p.f19464a : 0);
        C4868q c4868q22 = c3608d3.f13076e;
        c5713d.setTypeface((Typeface) c0411k.mo358l(abstractC4860i, c4871t, c4867p222, new C4868q(c4868q22 != null ? c4868q22.f19465a : 1)));
        c5608b = c3608d3.f13082k;
        if (c5608b != null) {
        }
        str2 = c3608d3.f13078g;
        if (str2 != null) {
        }
        c6312n = c3608d3.f13081j;
        if (c6312n != null) {
        }
        InterfaceC6311m interfaceC6311m32 = c3608d3.f13072a;
        c5713d.m9520d(interfaceC6311m32.mo10872b());
        c5713d.m9519c(interfaceC6311m32.mo10875e(), 9205357640488583168L, interfaceC6311m32.mo10871a());
        c5713d.m9522f(c3608d3.f13085n);
        c5713d.m9523g(c3608d3.f13084m);
        c5713d.m9521e(c3608d3.f13087p);
        j8 = c3608d3.f13079h;
        if (C6461p.m11155a(C6460o.m11152b(j8), 4294967296L)) {
        }
        f8 = 0.0f;
        if (C6461p.m11155a(C6460o.m11152b(j8), 8589934592L)) {
        }
        if (isEmpty22) {
        }
        long j1122 = C10548x.f44721i;
        long j1222 = c3608d3.f13083l;
        if (C10548x.m17062d(j1222, j1122)) {
        }
        C6299a c6299a32 = c3608d3.f13080i;
        if (c6299a32 == null) {
        }
        if (z11) {
        }
        if (c3608d != null) {
        }
        str3 = this.f22645a;
        textSize = this.f22651g.getTextSize();
        c3617m2 = this.f22646b;
        list3 = this.f22648d;
        interfaceC6447b2 = this.f22650f;
        z8 = this.f22655k;
        C5710a c5710a22 = AbstractC5711b.f22644a;
        if (z8) {
        }
        charSequence = str3;
        if (list4.isEmpty()) {
        }
        if (charSequence instanceof Spannable) {
        }
        if (AbstractC5444k.m9023c(c3617m2.f13123a.f13084m, C6308j.f25492c)) {
        }
        C3644y c3644y322 = c3617m2.f13125c;
        if (c3644y322 != null) {
        }
        c3640u = c3617m2.f13124b;
        if (z9) {
        }
        C6305g c6305g22 = c3640u.f13200f;
        if (c6305g22 == null) {
        }
        m6383Z = AbstractC3488b.m6383Z(c3640u.f13197c, textSize, interfaceC6447b2);
        if (!Float.isNaN(m6383Z)) {
        }
        i10 = 0;
        c6313o = c3640u.f13198d;
        if (c6313o == null) {
        }
        arrayList = new ArrayList(list4.size());
        size = list4.size();
        while (i11 < size) {
        }
        C3608D c3608d5222 = c3617m2.f13123a;
        AbstractC4860i abstractC4860i2222 = c3608d5222.f13077f;
        if (abstractC4860i2222 != null) {
        }
        C0977p c0977p222 = new C0977p(spannableString, c0411k2, 1);
        if (arrayList.size() <= 1) {
        }
        InterfaceC6447b interfaceC6447b6222 = interfaceC6447b2;
        size2 = list4.size();
        i13 = 0;
        z10 = false;
        while (i13 < size2) {
        }
        InterfaceC6447b interfaceC6447b7222 = interfaceC6447b6222;
        if (z10) {
        }
        charSequence2 = spannableString;
        if (list3.size() > 0) {
        }
        this.f22652h = charSequence2;
        this.f22653i = new C3736n(charSequence2, this.f22651g, this.f22656l);
    }

    @Override // p137Q0.InterfaceC3639t
    /* renamed from: a */
    public final float mo6763a() {
        C3736n c3736n = this.f22653i;
        if (!Float.isNaN(c3736n.f13538e)) {
            return c3736n.f13538e;
        }
        TextPaint textPaint = c3736n.f13535b;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = c3736n.f13534a;
        lineInstance.setText(new C3733k(charSequence, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, new C0562c(12));
        int i8 = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new C0911j(Integer.valueOf(i8), Integer.valueOf(next)));
            } else {
                C0911j c0911j = (C0911j) priorityQueue.peek();
                if (c0911j != null && ((Number) c0911j.f3269n).intValue() - ((Number) c0911j.f3268m).intValue() < next - i8) {
                    priorityQueue.poll();
                    priorityQueue.add(new C0911j(Integer.valueOf(i8), Integer.valueOf(next)));
                }
            }
            i8 = next;
        }
        Iterator it = priorityQueue.iterator();
        float f8 = 0.0f;
        while (it.hasNext()) {
            C0911j c0911j2 = (C0911j) it.next();
            f8 = Math.max(f8, Layout.getDesiredWidth(charSequence, ((Number) c0911j2.f3268m).intValue(), ((Number) c0911j2.f3269n).intValue(), textPaint));
        }
        c3736n.f13538e = f8;
        return f8;
    }

    @Override // p137Q0.InterfaceC3639t
    /* renamed from: b */
    public final boolean mo6764b() {
        C6062z c6062z = this.f22654j;
        if (c6062z != null ? c6062z.m10081O() : false) {
            return true;
        }
        if (!this.f22655k) {
            C3644y c3644y = this.f22646b.f13125c;
            C0307x c0307x = C5717h.f22669a;
            C0307x c0307x2 = C5717h.f22669a;
            InterfaceC5113U0 interfaceC5113U0 = (InterfaceC5113U0) c0307x2.f990n;
            if (interfaceC5113U0 == null) {
                if (C0539k.m1336c()) {
                    interfaceC5113U0 = c0307x2.m747z();
                    c0307x2.f990n = interfaceC5113U0;
                } else {
                    interfaceC5113U0 = AbstractC5718i.f22670a;
                }
            }
            if (((Boolean) interfaceC5113U0.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // p137Q0.InterfaceC3639t
    /* renamed from: c */
    public final float mo6765c() {
        return this.f22653i.m6930b();
    }
}
