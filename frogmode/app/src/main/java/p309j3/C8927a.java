package p309j3;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p008B.AbstractC0203L;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p190W1.C5214b;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p199X1.InterfaceC5627j;
import p241b7.AbstractC6437i;
import p271f3.AbstractC7166j;
import p271f3.C7157a;
import p271f3.C7168l;
import p271f3.InterfaceC7160d;
import p271f3.InterfaceC7169m;
import p289h3.C7559b;

/* renamed from: j3.a */
/* loaded from: classes3.dex */
public final class C8927a implements InterfaceC7169m {

    /* renamed from: s */
    public static final Pattern f37391s = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: m */
    public final boolean f37392m;

    /* renamed from: n */
    public final C7559b f37393n;

    /* renamed from: p */
    public LinkedHashMap f37395p;

    /* renamed from: q */
    public float f37396q = -3.4028235E38f;

    /* renamed from: r */
    public float f37397r = -3.4028235E38f;

    /* renamed from: o */
    public final C5642y f37394o = new C5642y();

    public C8927a(List list) {
        if (list == null || list.isEmpty()) {
            this.f37392m = false;
            this.f37393n = null;
            return;
        }
        this.f37392m = true;
        String m9311q = AbstractC5617G.m9311q((byte[]) list.get(0));
        AbstractC3489c.m6489z(m9311q.startsWith("Format:"));
        C7559b m13165a = C7559b.m13165a(m9311q);
        m13165a.getClass();
        this.f37393n = m13165a;
        m14885b(new C5642y((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    /* renamed from: a */
    public static int m14883a(long j8, ArrayList arrayList, ArrayList arrayList2) {
        int i8;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i8 = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j8) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j8) {
                i8 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i8, Long.valueOf(j8));
        arrayList2.add(i8, i8 == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i8 - 1)));
        return i8;
    }

    /* renamed from: d */
    public static long m14884d(String str) {
        Matcher matcher = f37391s.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String group = matcher.group(1);
        String str2 = AbstractC5617G.f22445a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(group) * 3600000000L);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x02ba, code lost:
    
        if (r7 != 3) goto L166;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02f1  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m14885b(C5642y c5642y, Charset charset) {
        int i8;
        char c6;
        float f8;
        int i9;
        C8930d c8930d;
        String trim;
        int i10;
        float f9;
        int i11 = 6;
        int i12 = 7;
        int i13 = 2;
        char c8 = 0;
        int i14 = 8;
        while (true) {
            String m9421o = c5642y.m9421o(charset);
            if (m9421o == null) {
                return;
            }
            i8 = 91;
            if ("[Script Info]".equalsIgnoreCase(m9421o)) {
                while (true) {
                    String m9421o2 = c5642y.m9421o(charset);
                    if (m9421o2 == null) {
                        break;
                    }
                    if (c5642y.m9410a() != 0) {
                        if ((c5642y.m9416j(charset) != 0 ? AbstractC6437i.m11050z(r10 >>> i14) : 1114112) == 91) {
                            break;
                        }
                    }
                    String[] split = m9421o2.split(":");
                    if (split.length == i13) {
                        String m11801z = AbstractC6581D.m11801z(split[c8].trim());
                        m11801z.getClass();
                        if (m11801z.equals("playresx")) {
                            this.f37396q = Float.parseFloat(split[1].trim());
                        } else if (m11801z.equals("playresy")) {
                            try {
                                this.f37397r = Float.parseFloat(split[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else {
                if ("[V4+ Styles]".equalsIgnoreCase(m9421o)) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C8928b c8928b = null;
                    while (true) {
                        String m9421o3 = c5642y.m9421o(charset);
                        if (m9421o3 != null) {
                            if (c5642y.m9410a() != 0) {
                                if ((c5642y.m9416j(charset) != 0 ? AbstractC6437i.m11050z(r0 >>> i14) : 1114112) == i8) {
                                }
                            }
                            if (m9421o3.startsWith("Format:")) {
                                String[] split2 = TextUtils.split(m9421o3.substring(i12), ",");
                                int i15 = -1;
                                int i16 = -1;
                                int i17 = -1;
                                int i18 = -1;
                                int i19 = -1;
                                int i20 = -1;
                                int i21 = -1;
                                int i22 = -1;
                                int i23 = -1;
                                int i24 = -1;
                                for (int i25 = 0; i25 < split2.length; i25++) {
                                    String m11801z2 = AbstractC6581D.m11801z(split2[i25].trim());
                                    m11801z2.getClass();
                                    switch (m11801z2.hashCode()) {
                                        case -1178781136:
                                            if (m11801z2.equals("italic")) {
                                                c6 = 0;
                                                break;
                                            }
                                            c6 = 65535;
                                            break;
                                        case -1026963764:
                                            if (m11801z2.equals("underline")) {
                                                c6 = 1;
                                                break;
                                            }
                                            c6 = 65535;
                                            break;
                                        case -192095652:
                                            if (m11801z2.equals("strikeout")) {
                                                c6 = 2;
                                                break;
                                            }
                                            c6 = 65535;
                                            break;
                                        case -70925746:
                                            if (m11801z2.equals("primarycolour")) {
                                                c6 = 3;
                                                break;
                                            }
                                            c6 = 65535;
                                            break;
                                        case 3029637:
                                            if (m11801z2.equals("bold")) {
                                                c6 = 4;
                                                break;
                                            }
                                            c6 = 65535;
                                            break;
                                        case 3373707:
                                            if (m11801z2.equals("name")) {
                                                c6 = 5;
                                                break;
                                            }
                                            c6 = 65535;
                                            break;
                                        case 366554320:
                                            if (m11801z2.equals("fontsize")) {
                                                c6 = 6;
                                                break;
                                            }
                                            c6 = 65535;
                                            break;
                                        case 767321349:
                                            if (m11801z2.equals("borderstyle")) {
                                                c6 = 7;
                                                break;
                                            }
                                            c6 = 65535;
                                            break;
                                        case 1767875043:
                                            if (m11801z2.equals("alignment")) {
                                                c6 = '\b';
                                                break;
                                            }
                                            c6 = 65535;
                                            break;
                                        case 1988365454:
                                            if (m11801z2.equals("outlinecolour")) {
                                                c6 = '\t';
                                                break;
                                            }
                                            c6 = 65535;
                                            break;
                                        default:
                                            c6 = 65535;
                                            break;
                                    }
                                    switch (c6) {
                                        case 0:
                                            i21 = i25;
                                            break;
                                        case 1:
                                            i22 = i25;
                                            break;
                                        case 2:
                                            i23 = i25;
                                            break;
                                        case 3:
                                            i17 = i25;
                                            break;
                                        case 4:
                                            i20 = i25;
                                            break;
                                        case 5:
                                            i15 = i25;
                                            break;
                                        case 6:
                                            i19 = i25;
                                            break;
                                        case 7:
                                            i24 = i25;
                                            break;
                                        case '\b':
                                            i16 = i25;
                                            break;
                                        case '\t':
                                            i18 = i25;
                                            break;
                                    }
                                }
                                c8928b = i15 != -1 ? new C8928b(i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, split2.length) : null;
                                i14 = 8;
                            } else {
                                if (m9421o3.startsWith("Style:")) {
                                    if (c8928b == null) {
                                        AbstractC5622e.m9364k("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(m9421o3));
                                    } else {
                                        AbstractC3489c.m6489z(m9421o3.startsWith("Style:"));
                                        String[] split3 = TextUtils.split(m9421o3.substring(i11), ",");
                                        int length = split3.length;
                                        int i26 = c8928b.f37408k;
                                        if (length != i26) {
                                            int length2 = split3.length;
                                            String str = AbstractC5617G.f22445a;
                                            Locale locale = Locale.US;
                                            StringBuilder m517r = AbstractC0203L.m517r(i26, length2, "Skipping malformed 'Style:' line (expected ", " values, found ", "): '");
                                            m517r.append(m9421o3);
                                            m517r.append("'");
                                            AbstractC5622e.m9364k("SsaStyle", m517r.toString());
                                        } else {
                                            try {
                                                String trim2 = split3[c8928b.f37398a].trim();
                                                int i27 = c8928b.f37399b;
                                                int m14887a = i27 != -1 ? C8930d.m14887a(split3[i27].trim()) : -1;
                                                int i28 = c8928b.f37400c;
                                                Integer m14889c = i28 != -1 ? C8930d.m14889c(split3[i28].trim()) : null;
                                                int i29 = c8928b.f37401d;
                                                Integer m14889c2 = i29 != -1 ? C8930d.m14889c(split3[i29].trim()) : null;
                                                int i30 = c8928b.f37402e;
                                                if (i30 != -1) {
                                                    String trim3 = split3[i30].trim();
                                                    try {
                                                        f9 = Float.parseFloat(trim3);
                                                    } catch (NumberFormatException e3) {
                                                        AbstractC5622e.m9365l("SsaStyle", "Failed to parse font size: '" + trim3 + "'", e3);
                                                        f9 = -3.4028235E38f;
                                                    }
                                                    f8 = f9;
                                                } else {
                                                    f8 = -3.4028235E38f;
                                                }
                                                int i31 = c8928b.f37403f;
                                                boolean z8 = i31 != -1 && C8930d.m14888b(split3[i31].trim());
                                                int i32 = c8928b.f37404g;
                                                boolean z9 = i32 != -1 && C8930d.m14888b(split3[i32].trim());
                                                int i33 = c8928b.f37405h;
                                                boolean z10 = i33 != -1 && C8930d.m14888b(split3[i33].trim());
                                                int i34 = c8928b.f37406i;
                                                boolean z11 = i34 != -1 && C8930d.m14888b(split3[i34].trim());
                                                int i35 = c8928b.f37407j;
                                                if (i35 != -1) {
                                                    trim = split3[i35].trim();
                                                    try {
                                                        i10 = Integer.parseInt(trim.trim());
                                                        if (i10 != 1) {
                                                        }
                                                    } catch (NumberFormatException unused2) {
                                                    }
                                                    i9 = i10;
                                                } else {
                                                    i9 = -1;
                                                }
                                                c8930d = new C8930d(trim2, m14887a, m14889c, m14889c2, f8, z8, z9, z10, z11, i9);
                                            } catch (RuntimeException e8) {
                                                AbstractC5622e.m9365l("SsaStyle", "Skipping malformed 'Style:' line: '" + m9421o3 + "'", e8);
                                            }
                                            if (c8930d != null) {
                                                linkedHashMap.put(c8930d.f37413a, c8930d);
                                            }
                                        }
                                        c8930d = null;
                                        if (c8930d != null) {
                                        }
                                    }
                                }
                                i11 = 6;
                                i12 = 7;
                                i14 = 8;
                                i8 = 91;
                            }
                        }
                    }
                    this.f37395p = linkedHashMap;
                } else if ("[V4 Styles]".equalsIgnoreCase(m9421o)) {
                    AbstractC5622e.m9360g("SsaParser", "[V4 Styles] are not supported");
                } else if ("[Events]".equalsIgnoreCase(m9421o)) {
                    return;
                }
                i11 = 6;
                i12 = 7;
                i13 = 2;
                c8 = 0;
                i14 = 8;
            }
        }
        AbstractC5622e.m9364k("SsaStyle", "Ignoring unknown BorderStyle: " + trim);
        i10 = -1;
        i9 = i10;
        c8930d = new C8930d(trim2, m14887a, m14889c, m14889c2, f8, z8, z9, z10, z11, i9);
        if (c8930d != null) {
        }
        i11 = 6;
        i12 = 7;
        i14 = 8;
        i8 = 91;
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: c */
    public final /* synthetic */ void mo207c() {
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: j */
    public final /* synthetic */ InterfaceC7160d mo214j(byte[] bArr, int i8, int i9) {
        return AbstractC7166j.m12509c(this, bArr, i9);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c8  */
    @Override // p271f3.InterfaceC7169m
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo216l(byte[] bArr, int i8, int i9, C7168l c7168l, InterfaceC5627j interfaceC5627j) {
        Charset charset;
        C7559b c7559b;
        C5642y c5642y;
        int parseInt;
        long m14884d;
        float f8;
        int i10;
        int i11;
        float f9;
        Layout.Alignment alignment;
        int i12;
        int i13;
        int i14;
        float f10;
        float f11;
        float f12;
        float f13;
        int i15;
        float f14;
        int i16;
        int i17;
        int i18;
        Integer num;
        int i19;
        int i20;
        C8927a c8927a = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C5642y c5642y2 = c8927a.f37394o;
        c5642y2.m9406L(i8 + i9, bArr);
        c5642y2.m9408N(i8);
        Charset m9404J = c5642y2.m9404J();
        if (m9404J == null) {
            m9404J = StandardCharsets.UTF_8;
        }
        boolean z8 = c8927a.f37392m;
        if (!z8) {
            c8927a.m14885b(c5642y2, m9404J);
        }
        C7559b c7559b2 = z8 ? c8927a.f37393n : null;
        while (true) {
            String m9421o = c5642y2.m9421o(m9404J);
            if (m9421o == null) {
                long j8 = c7168l.f28846a;
                ArrayList arrayList3 = (j8 == -9223372036854775807L || !c7168l.f28847b) ? null : new ArrayList();
                for (int i21 = 0; i21 < arrayList.size(); i21++) {
                    List list = (List) arrayList.get(i21);
                    if (!list.isEmpty() || i21 == 0) {
                        if (i21 == arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        long longValue = ((Long) arrayList2.get(i21)).longValue();
                        long longValue2 = ((Long) arrayList2.get(i21 + 1)).longValue();
                        C7157a c7157a = new C7157a(longValue, longValue2 - longValue, list);
                        if (j8 == -9223372036854775807L || longValue2 >= j8) {
                            interfaceC5627j.accept(c7157a);
                        } else if (arrayList3 != null) {
                            arrayList3.add(c7157a);
                        }
                    }
                }
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    int i22 = 0;
                    while (i22 < size) {
                        Object obj = arrayList3.get(i22);
                        i22++;
                        interfaceC5627j.accept((C7157a) obj);
                    }
                    return;
                }
                return;
            }
            if (m9421o.startsWith("Format:")) {
                c7559b2 = C7559b.m13165a(m9421o);
            } else {
                if (m9421o.startsWith("Dialogue:")) {
                    if (c7559b2 == null) {
                        AbstractC5622e.m9364k("SsaParser", "Skipping dialogue line before complete format: ".concat(m9421o));
                    } else {
                        AbstractC3489c.m6489z(m9421o.startsWith("Dialogue:"));
                        String substring = m9421o.substring(9);
                        int i23 = c7559b2.f31213f;
                        String[] split = substring.split(",", i23);
                        if (split.length != i23) {
                            AbstractC5622e.m9364k("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(m9421o));
                        } else {
                            int i24 = c7559b2.f31208a;
                            if (i24 != -1) {
                                try {
                                    parseInt = Integer.parseInt(split[i24].trim());
                                } catch (RuntimeException unused) {
                                    AbstractC5622e.m9364k("SsaParser", "Fail to parse layer: " + split[i24]);
                                }
                                m14884d = m14884d(split[c7559b2.f31209b]);
                                if (m14884d != -9223372036854775807L) {
                                    AbstractC5622e.m9364k("SsaParser", "Skipping invalid timing: ".concat(m9421o));
                                } else {
                                    long m14884d2 = m14884d(split[c7559b2.f31210c]);
                                    if (m14884d2 == -9223372036854775807L || m14884d2 <= m14884d) {
                                        charset = m9404J;
                                        c7559b = c7559b2;
                                        c5642y = c5642y2;
                                        AbstractC5622e.m9364k("SsaParser", "Skipping invalid timing: ".concat(m9421o));
                                    } else {
                                        LinkedHashMap linkedHashMap = c8927a.f37395p;
                                        C8930d c8930d = (linkedHashMap == null || (i20 = c7559b2.f31211d) == -1) ? null : (C8930d) linkedHashMap.get(split[i20].trim());
                                        String str = split[c7559b2.f31212e];
                                        Matcher matcher = C8929c.f37409a.matcher(str);
                                        int i25 = -1;
                                        PointF pointF = null;
                                        while (matcher.find()) {
                                            Charset charset2 = m9404J;
                                            C7559b c7559b3 = c7559b2;
                                            String group = matcher.group(1);
                                            group.getClass();
                                            try {
                                                PointF m14886a = C8929c.m14886a(group);
                                                if (m14886a != null) {
                                                    pointF = m14886a;
                                                }
                                            } catch (RuntimeException unused2) {
                                            }
                                            try {
                                                Matcher matcher2 = C8929c.f37412d.matcher(group);
                                                if (matcher2.find()) {
                                                    String group2 = matcher2.group(1);
                                                    group2.getClass();
                                                    i19 = C8930d.m14887a(group2);
                                                } else {
                                                    i19 = -1;
                                                }
                                                if (i19 != -1) {
                                                    i25 = i19;
                                                }
                                            } catch (RuntimeException unused3) {
                                            }
                                            m9404J = charset2;
                                            c7559b2 = c7559b3;
                                        }
                                        charset = m9404J;
                                        c7559b = c7559b2;
                                        String replace = C8929c.f37409a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                        float f15 = c8927a.f37396q;
                                        float f16 = c8927a.f37397r;
                                        SpannableString spannableString = new SpannableString(replace);
                                        if (c8930d != null) {
                                            Integer num2 = c8930d.f37415c;
                                            if (num2 != null) {
                                                f8 = f15;
                                                c5642y = c5642y2;
                                                spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                            } else {
                                                f8 = f15;
                                                c5642y = c5642y2;
                                            }
                                            if (c8930d.f37422j == 3 && (num = c8930d.f37416d) != null) {
                                                spannableString.setSpan(new BackgroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                            }
                                            float f17 = c8930d.f37417e;
                                            if (f17 == -3.4028235E38f || f16 == -3.4028235E38f) {
                                                f13 = -3.4028235E38f;
                                                i15 = Integer.MIN_VALUE;
                                            } else {
                                                f13 = f17 / f16;
                                                i15 = 1;
                                            }
                                            boolean z9 = c8930d.f37419g;
                                            boolean z10 = c8930d.f37418f;
                                            if (z10 && z9) {
                                                f14 = f13;
                                                i16 = i15;
                                                i17 = 0;
                                                i18 = 33;
                                                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                            } else {
                                                f14 = f13;
                                                i16 = i15;
                                                i17 = 0;
                                                i18 = 33;
                                                if (z10) {
                                                    spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                                } else if (z9) {
                                                    spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                                }
                                            }
                                            if (c8930d.f37420h) {
                                                spannableString.setSpan(new UnderlineSpan(), i17, spannableString.length(), i18);
                                            }
                                            if (c8930d.f37421i) {
                                                spannableString.setSpan(new StrikethroughSpan(), i17, spannableString.length(), i18);
                                            }
                                            i11 = i16;
                                            f9 = f14;
                                            i10 = -1;
                                        } else {
                                            f8 = f15;
                                            c5642y = c5642y2;
                                            i10 = -1;
                                            i11 = Integer.MIN_VALUE;
                                            f9 = -3.4028235E38f;
                                        }
                                        if (i25 == i10) {
                                            i25 = c8930d != null ? c8930d.f37414b : -1;
                                        }
                                        switch (i25) {
                                            case 0:
                                            default:
                                                AbstractC4069E1.m7235u("Unknown alignment: ", i25, "SsaParser");
                                            case -1:
                                                alignment = null;
                                                break;
                                            case 1:
                                            case 4:
                                            case 7:
                                                alignment = Layout.Alignment.ALIGN_NORMAL;
                                                break;
                                            case 2:
                                            case 5:
                                            case 8:
                                                alignment = Layout.Alignment.ALIGN_CENTER;
                                                break;
                                            case 3:
                                            case 6:
                                            case 9:
                                                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                break;
                                        }
                                        int i26 = Integer.MIN_VALUE;
                                        switch (i25) {
                                            case 0:
                                            default:
                                                AbstractC4069E1.m7235u("Unknown alignment: ", i25, "SsaParser");
                                            case -1:
                                                i12 = Integer.MIN_VALUE;
                                                break;
                                            case 1:
                                            case 4:
                                            case 7:
                                                i12 = 0;
                                                break;
                                            case 2:
                                            case 5:
                                            case 8:
                                                i12 = 1;
                                                break;
                                            case 3:
                                            case 6:
                                            case 9:
                                                i12 = 2;
                                                break;
                                        }
                                        switch (i25) {
                                            case -1:
                                                break;
                                            case 0:
                                            default:
                                                AbstractC4069E1.m7235u("Unknown alignment: ", i25, "SsaParser");
                                                break;
                                            case 1:
                                            case 2:
                                            case 3:
                                                i26 = 2;
                                                break;
                                            case 4:
                                            case 5:
                                            case 6:
                                                i26 = 1;
                                                break;
                                            case 7:
                                            case 8:
                                            case 9:
                                                i26 = 0;
                                                break;
                                        }
                                        if (pointF == null || f16 == -3.4028235E38f || f8 == -3.4028235E38f) {
                                            if (i12 != 0) {
                                                i13 = 1;
                                                if (i12 != 1) {
                                                    i14 = 2;
                                                    f10 = i12 != 2 ? -3.4028235E38f : 0.95f;
                                                } else {
                                                    i14 = 2;
                                                    f10 = 0.5f;
                                                }
                                            } else {
                                                i13 = 1;
                                                i14 = 2;
                                                f10 = 0.05f;
                                            }
                                            f11 = i26 != 0 ? i26 != i13 ? i26 != i14 ? -3.4028235E38f : 0.95f : 0.5f : 0.05f;
                                            f12 = f10;
                                        } else {
                                            f12 = pointF.x / f8;
                                            f11 = pointF.y / f16;
                                        }
                                        C5214b c5214b = new C5214b(spannableString, alignment, null, null, f11, 0, i26, f12, i12, i11, f9, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, parseInt);
                                        int m14883a = m14883a(m14884d2, arrayList2, arrayList);
                                        for (int m14883a2 = m14883a(m14884d, arrayList2, arrayList); m14883a2 < m14883a; m14883a2++) {
                                            ((List) arrayList.get(m14883a2)).add(c5214b);
                                        }
                                    }
                                    c8927a = this;
                                    m9404J = charset;
                                    c7559b2 = c7559b;
                                    c5642y2 = c5642y;
                                }
                            }
                            parseInt = 0;
                            m14884d = m14884d(split[c7559b2.f31209b]);
                            if (m14884d != -9223372036854775807L) {
                            }
                        }
                    }
                }
                charset = m9404J;
                c7559b = c7559b2;
                c5642y = c5642y2;
                c8927a = this;
                m9404J = charset;
                c7559b2 = c7559b;
                c5642y2 = c5642y;
            }
        }
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: v */
    public final int mo226v() {
        return 1;
    }
}
