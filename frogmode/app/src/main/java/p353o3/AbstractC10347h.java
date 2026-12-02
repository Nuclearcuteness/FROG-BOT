package p353o3;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p058G5.AbstractC1302e;
import p129P.AbstractC3489c;
import p190W1.C5217e;
import p190W1.C5219g;
import p190W1.C5221i;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;

/* renamed from: o3.h */
/* loaded from: classes3.dex */
public abstract class AbstractC10347h {

    /* renamed from: a */
    public static final Pattern f44193a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*)?$");

    /* renamed from: b */
    public static final Pattern f44194b = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: c */
    public static final Map f44195c;

    /* renamed from: d */
    public static final Map f44196d;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f44195c = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f44196d = Collections.unmodifiableMap(hashMap2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static void m16565a(String str, C10344e c10344e, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        char c6;
        int i8;
        int i9;
        int i10;
        int i11 = c10344e.f44177b;
        int length = spannableStringBuilder.length();
        String str2 = c10344e.f44176a;
        str2.getClass();
        int i12 = -1;
        switch (str2.hashCode()) {
            case 0:
                if (str2.equals("")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case 98:
                if (str2.equals("b")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case 99:
                if (str2.equals("c")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case 105:
                if (str2.equals("i")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 117:
                if (str2.equals("u")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case 118:
                if (str2.equals("v")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            case 3314158:
                if (str2.equals("lang")) {
                    c6 = 6;
                    break;
                }
                c6 = 65535;
                break;
            case 3511770:
                if (str2.equals("ruby")) {
                    c6 = 7;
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
            case 6:
                break;
            case 1:
                spannableStringBuilder.setSpan(new StyleSpan(1), i11, length, 33);
                break;
            case 2:
                for (String str3 : c10344e.f44179d) {
                    Map map = f44195c;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i11, length, 33);
                    } else {
                        Map map2 = f44196d;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i11, length, 33);
                        }
                    }
                }
                break;
            case 3:
                spannableStringBuilder.setSpan(new StyleSpan(2), i11, length, 33);
                break;
            case 4:
                spannableStringBuilder.setSpan(new UnderlineSpan(), i11, length, 33);
                break;
            case 5:
                spannableStringBuilder.setSpan(new C5221i(c10344e.f44178c), i11, length, 33);
                break;
            case 7:
                int m16567c = m16567c(list2, str, c10344e);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, C10343d.f44173c);
                int i13 = c10344e.f44177b;
                int i14 = 0;
                int i15 = 0;
                while (i14 < arrayList.size()) {
                    if ("rt".equals(((C10343d) arrayList.get(i14)).f44174a.f44176a)) {
                        C10343d c10343d = (C10343d) arrayList.get(i14);
                        int m16567c2 = m16567c(list2, str, c10343d.f44174a);
                        if (m16567c2 == i12) {
                            m16567c2 = m16567c != i12 ? m16567c : 1;
                        }
                        int i16 = c10343d.f44174a.f44177b - i15;
                        int i17 = c10343d.f44175b - i15;
                        CharSequence subSequence = spannableStringBuilder.subSequence(i16, i17);
                        spannableStringBuilder.delete(i16, i17);
                        spannableStringBuilder.setSpan(new C5219g(subSequence.toString(), m16567c2), i13, i16, 33);
                        i15 = subSequence.length() + i15;
                        i13 = i16;
                    }
                    i14++;
                    i12 = -1;
                }
                break;
            default:
                return;
        }
        ArrayList m16566b = m16566b(list2, str, c10344e);
        for (int i18 = 0; i18 < m16566b.size(); i18++) {
            C10341b c10341b = ((C10345f) m16566b.get(i18)).f44181n;
            int i19 = c10341b.f44164l;
            if (i19 == -1 && c10341b.f44165m == -1) {
                i8 = -1;
            } else {
                i8 = (c10341b.f44165m == 1 ? (char) 2 : (char) 0) | (i19 == 1 ? (char) 1 : (char) 0);
            }
            if (i8 != -1) {
                int i20 = c10341b.f44164l;
                if (i20 == -1 && c10341b.f44165m == -1) {
                    i10 = -1;
                    i9 = 1;
                } else {
                    i9 = 1;
                    i10 = (i20 == 1 ? 1 : 0) | (c10341b.f44165m == 1 ? 2 : 0);
                }
                AbstractC1302e.m2729i(spannableStringBuilder, new StyleSpan(i10), i11, length);
            } else {
                i9 = 1;
            }
            if (c10341b.f44162j == i9) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i11, length, 33);
            }
            if (c10341b.f44163k == i9) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i11, length, 33);
            }
            if (c10341b.f44159g) {
                if (!c10341b.f44159g) {
                    throw new IllegalStateException("Font color not defined");
                }
                AbstractC1302e.m2729i(spannableStringBuilder, new ForegroundColorSpan(c10341b.f44158f), i11, length);
            }
            if (c10341b.f44161i) {
                if (!c10341b.f44161i) {
                    throw new IllegalStateException("Background color not defined.");
                }
                AbstractC1302e.m2729i(spannableStringBuilder, new BackgroundColorSpan(c10341b.f44160h), i11, length);
            }
            if (c10341b.f44157e != null) {
                AbstractC1302e.m2729i(spannableStringBuilder, new TypefaceSpan(c10341b.f44157e), i11, length);
            }
            int i21 = c10341b.f44166n;
            if (i21 == 1) {
                AbstractC1302e.m2729i(spannableStringBuilder, new AbsoluteSizeSpan((int) c10341b.f44167o, true), i11, length);
            } else if (i21 == 2) {
                AbstractC1302e.m2729i(spannableStringBuilder, new RelativeSizeSpan(c10341b.f44167o), i11, length);
            } else if (i21 == 3) {
                AbstractC1302e.m2729i(spannableStringBuilder, new RelativeSizeSpan(c10341b.f44167o / 100.0f), i11, length);
            }
            if (c10341b.f44169q) {
                spannableStringBuilder.setSpan(new C5217e(), i11, length, 33);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static ArrayList m16566b(List list, String str, C10344e c10344e) {
        int i8;
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < list.size(); i9++) {
            C10341b c10341b = (C10341b) list.get(i9);
            String str2 = c10344e.f44176a;
            if (c10341b.f44153a.isEmpty() && c10341b.f44154b.isEmpty() && c10341b.f44155c.isEmpty() && c10341b.f44156d.isEmpty()) {
                i8 = TextUtils.isEmpty(str2);
            } else {
                int m16563a = C10341b.m16563a(C10341b.m16563a(C10341b.m16563a(0, 1073741824, c10341b.f44153a, str), 2, c10341b.f44154b, str2), 4, c10341b.f44156d, c10344e.f44178c);
                if (m16563a != -1) {
                    if (c10344e.f44179d.containsAll(c10341b.f44155c)) {
                        i8 = m16563a + (c10341b.f44155c.size() * 4);
                    }
                }
                i8 = 0;
            }
            if (i8 > 0) {
                arrayList.add(new C10345f(i8, c10341b));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: c */
    public static int m16567c(List list, String str, C10344e c10344e) {
        ArrayList m16566b = m16566b(list, str, c10344e);
        for (int i8 = 0; i8 < m16566b.size(); i8++) {
            int i9 = ((C10345f) m16566b.get(i8)).f44181n.f44168p;
            if (i9 != -1) {
                return i9;
            }
        }
        return -1;
    }

    /* renamed from: d */
    public static C10342c m16568d(String str, Matcher matcher, C5642y c5642y, ArrayList arrayList) {
        C10346g c10346g = new C10346g();
        try {
            String group = matcher.group(1);
            group.getClass();
            c10346g.f44182a = AbstractC10348i.m16574c(group);
            String group2 = matcher.group(2);
            group2.getClass();
            c10346g.f44183b = AbstractC10348i.m16574c(group2);
            String group3 = matcher.group(3);
            group3.getClass();
            m16569e(group3, c10346g);
            StringBuilder sb = new StringBuilder();
            c5642y.getClass();
            String m9421o = c5642y.m9421o(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(m9421o)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(m9421o.trim());
                m9421o = c5642y.m9421o(StandardCharsets.UTF_8);
            }
            c10346g.f44184c = m16570f(str, sb.toString(), arrayList);
            return new C10342c(c10346g.m16564a().m8695a(), c10346g.f44182a, c10346g.f44183b);
        } catch (IllegalArgumentException unused) {
            AbstractC5622e.m9364k("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: e */
    public static void m16569e(String str, C10346g c10346g) {
        int i8;
        char c6;
        int i9;
        int i10;
        Matcher matcher = f44194b.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            group.getClass();
            String group2 = matcher.group(2);
            group2.getClass();
            try {
                if ("line".equals(group)) {
                    m16571g(group2, c10346g);
                } else if ("align".equals(group)) {
                    switch (group2) {
                        case "center":
                        case "middle":
                            i8 = 2;
                            break;
                        case "end":
                            i8 = 3;
                            break;
                        case "left":
                            i8 = 4;
                            break;
                        case "right":
                            i8 = 5;
                            break;
                        case "start":
                            i8 = 1;
                            break;
                        default:
                            AbstractC5622e.m9364k("WebvttCueParser", "Invalid alignment value: ".concat(group2));
                            i8 = 2;
                            break;
                    }
                    c10346g.f44185d = i8;
                } else if ("position".equals(group)) {
                    int indexOf = group2.indexOf(44);
                    if (indexOf != -1) {
                        String substring = group2.substring(indexOf + 1);
                        substring.getClass();
                        switch (substring.hashCode()) {
                            case -1842484672:
                                if (substring.equals("line-left")) {
                                    c6 = 0;
                                    break;
                                }
                                c6 = 65535;
                                break;
                            case -1364013995:
                                if (substring.equals("center")) {
                                    c6 = 1;
                                    break;
                                }
                                c6 = 65535;
                                break;
                            case -1276788989:
                                if (substring.equals("line-right")) {
                                    c6 = 2;
                                    break;
                                }
                                c6 = 65535;
                                break;
                            case -1074341483:
                                if (substring.equals("middle")) {
                                    c6 = 3;
                                    break;
                                }
                                c6 = 65535;
                                break;
                            case 100571:
                                if (substring.equals("end")) {
                                    c6 = 4;
                                    break;
                                }
                                c6 = 65535;
                                break;
                            case 109757538:
                                if (substring.equals("start")) {
                                    c6 = 5;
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
                            case 5:
                                i9 = 0;
                                break;
                            case 1:
                            case 3:
                                i9 = 1;
                                break;
                            case 2:
                            case 4:
                                i9 = 2;
                                break;
                            default:
                                AbstractC5622e.m9364k("WebvttCueParser", "Invalid anchor value: ".concat(substring));
                                i9 = Integer.MIN_VALUE;
                                break;
                        }
                        c10346g.f44190i = i9;
                        group2 = group2.substring(0, indexOf);
                    }
                    c10346g.f44189h = AbstractC10348i.m16573b(group2);
                } else if ("size".equals(group)) {
                    c10346g.f44191j = AbstractC10348i.m16573b(group2);
                } else if ("vertical".equals(group)) {
                    if (group2.equals("lr")) {
                        i10 = 2;
                    } else if (group2.equals("rl")) {
                        i10 = 1;
                    } else {
                        AbstractC5622e.m9364k("WebvttCueParser", "Invalid 'vertical' value: ".concat(group2));
                        i10 = Integer.MIN_VALUE;
                    }
                    c10346g.f44192k = i10;
                } else {
                    AbstractC5622e.m9364k("WebvttCueParser", "Unknown cue setting " + group + ":" + group2);
                }
            } catch (NumberFormatException unused) {
                AbstractC5622e.m9364k("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x00ff. Please report as an issue. */
    /* renamed from: f */
    public static SpannedString m16570f(String str, String str2, List list) {
        char c6;
        char c8;
        char c9;
        int i8 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        while (true) {
            String str3 = "";
            if (i9 >= str2.length()) {
                while (!arrayDeque.isEmpty()) {
                    m16565a(str, (C10344e) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
                }
                m16565a(str, new C10344e("", 0, "", Collections.EMPTY_SET), Collections.EMPTY_LIST, spannableStringBuilder, list);
                return SpannedString.valueOf(spannableStringBuilder);
            }
            char charAt = str2.charAt(i9);
            if (charAt == '&') {
                i9++;
                int indexOf = str2.indexOf(59, i9);
                int indexOf2 = str2.indexOf(32, i9);
                if (indexOf == -1) {
                    indexOf = indexOf2;
                } else if (indexOf2 != -1) {
                    indexOf = Math.min(indexOf, indexOf2);
                }
                if (indexOf != -1) {
                    String substring = str2.substring(i9, indexOf);
                    substring.getClass();
                    switch (substring.hashCode()) {
                        case 3309:
                            if (substring.equals("gt")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 3464:
                            if (substring.equals("lt")) {
                                c6 = 1;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 96708:
                            if (substring.equals("amp")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 3374865:
                            if (substring.equals("nbsp")) {
                                c6 = 3;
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
                            spannableStringBuilder.append('>');
                            break;
                        case 1:
                            spannableStringBuilder.append('<');
                            break;
                        case 2:
                            spannableStringBuilder.append('&');
                            break;
                        case 3:
                            spannableStringBuilder.append(' ');
                            break;
                        default:
                            AbstractC5622e.m9364k("WebvttCueParser", "ignoring unsupported entity: '&" + substring + ";'");
                            break;
                    }
                    if (indexOf == indexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i9 = indexOf + 1;
                } else {
                    spannableStringBuilder.append(charAt);
                }
            } else if (charAt != '<') {
                spannableStringBuilder.append(charAt);
                i9++;
            } else {
                int i10 = i9 + 1;
                if (i10 < str2.length()) {
                    boolean z8 = str2.charAt(i10) == '/';
                    int indexOf3 = str2.indexOf(62, i10);
                    i10 = indexOf3 == -1 ? str2.length() : indexOf3 + 1;
                    int i11 = i10 - 2;
                    boolean z9 = str2.charAt(i11) == '/';
                    int i12 = i9 + (z8 ? 2 : 1);
                    if (!z9) {
                        i11 = i10 - 1;
                    }
                    String substring2 = str2.substring(i12, i11);
                    if (!substring2.trim().isEmpty()) {
                        String trim = substring2.trim();
                        AbstractC3489c.m6489z(!trim.isEmpty());
                        String str4 = AbstractC5617G.f22445a;
                        String str5 = trim.split("[ \\.]", i8)[0];
                        str5.getClass();
                        switch (str5.hashCode()) {
                            case 98:
                                if (str5.equals("b")) {
                                    c8 = 0;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case 99:
                                if (str5.equals("c")) {
                                    c8 = 1;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case 105:
                                if (str5.equals("i")) {
                                    c8 = 2;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case 117:
                                if (str5.equals("u")) {
                                    c8 = 3;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case 118:
                                if (str5.equals("v")) {
                                    c8 = 4;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case 3650:
                                if (str5.equals("rt")) {
                                    c8 = 5;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case 3314158:
                                if (str5.equals("lang")) {
                                    c8 = 6;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case 3511770:
                                if (str5.equals("ruby")) {
                                    c8 = 7;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            default:
                                c8 = 65535;
                                break;
                        }
                        switch (c8) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                if (z8) {
                                    while (!arrayDeque.isEmpty()) {
                                        C10344e c10344e = (C10344e) arrayDeque.pop();
                                        m16565a(str, c10344e, arrayList, spannableStringBuilder, list);
                                        if (arrayDeque.isEmpty()) {
                                            arrayList.clear();
                                        } else {
                                            arrayList.add(new C10343d(c10344e, spannableStringBuilder.length()));
                                        }
                                        if (c10344e.f44176a.equals(str5)) {
                                            break;
                                        }
                                    }
                                    break;
                                } else if (!z9) {
                                    int length = spannableStringBuilder.length();
                                    String trim2 = substring2.trim();
                                    AbstractC3489c.m6489z(!trim2.isEmpty());
                                    int indexOf4 = trim2.indexOf(" ");
                                    if (indexOf4 == -1) {
                                        c9 = 0;
                                    } else {
                                        str3 = trim2.substring(indexOf4).trim();
                                        c9 = 0;
                                        trim2 = trim2.substring(0, indexOf4);
                                    }
                                    String[] split = trim2.split("\\.", -1);
                                    String str6 = split[c9];
                                    HashSet hashSet = new HashSet();
                                    for (int i13 = 1; i13 < split.length; i13++) {
                                        hashSet.add(split[i13]);
                                    }
                                    arrayDeque.push(new C10344e(str6, length, str3, hashSet));
                                    break;
                                }
                                break;
                        }
                    }
                    i9 = i10;
                }
                i9 = i10;
            }
            i8 = 2;
        }
    }

    /* renamed from: g */
    public static void m16571g(String str, C10346g c10346g) {
        String substring;
        int i8 = 2;
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            substring = str.substring(indexOf + 1);
            substring.getClass();
            switch (substring) {
                case "center":
                case "middle":
                    i8 = 1;
                    break;
                case "end":
                    break;
                case "start":
                    i8 = 0;
                    break;
                default:
                    AbstractC5622e.m9364k("WebvttCueParser", "Invalid anchor value: ".concat(substring));
                    i8 = Integer.MIN_VALUE;
                    break;
            }
            c10346g.f44188g = i8;
            str = str.substring(0, indexOf);
        }
        if (str.endsWith("%")) {
            c10346g.f44186e = AbstractC10348i.m16573b(str);
            c10346g.f44187f = 0;
        } else {
            c10346g.f44186e = Integer.parseInt(str);
            c10346g.f44187f = 1;
        }
    }
}
