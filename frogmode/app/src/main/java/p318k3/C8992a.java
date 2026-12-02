package p318k3;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p190W1.C5214b;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p199X1.InterfaceC5627j;
import p271f3.AbstractC7166j;
import p271f3.C7157a;
import p271f3.C7168l;
import p271f3.InterfaceC7160d;
import p271f3.InterfaceC7169m;
import p301i6.AbstractC8318Q;

/* renamed from: k3.a */
/* loaded from: classes3.dex */
public final class C8992a implements InterfaceC7169m {

    /* renamed from: p */
    public static final Pattern f37640p = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");

    /* renamed from: q */
    public static final Pattern f37641q = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: m */
    public final StringBuilder f37642m = new StringBuilder();

    /* renamed from: n */
    public final ArrayList f37643n = new ArrayList();

    /* renamed from: o */
    public final C5642y f37644o = new C5642y();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: a */
    public static C5214b m15093a(Spanned spanned, String str) {
        char c6;
        char c8;
        float f8;
        int i8;
        if (str == null) {
            return new C5214b(spanned, null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
        }
        switch (str.hashCode()) {
            case -685620710:
                if (str.equals("{\\an1}")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    c6 = 6;
                    break;
                }
                c6 = 65535;
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    c6 = 7;
                    break;
                }
                c6 = 65535;
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    c6 = '\b';
                    break;
                }
                c6 = 65535;
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        int i9 = (c6 == 0 || c6 == 1 || c6 == 2) ? 0 : (c6 == 3 || c6 == 4 || c6 == 5) ? 2 : 1;
        switch (str.hashCode()) {
            case -685620710:
                if (str.equals("{\\an1}")) {
                    c8 = 0;
                    break;
                }
                c8 = 65535;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    c8 = 1;
                    break;
                }
                c8 = 65535;
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    c8 = 2;
                    break;
                }
                c8 = 65535;
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    c8 = 6;
                    break;
                }
                c8 = 65535;
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    c8 = 7;
                    break;
                }
                c8 = 65535;
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    c8 = '\b';
                    break;
                }
                c8 = 65535;
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    c8 = 3;
                    break;
                }
                c8 = 65535;
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    c8 = 4;
                    break;
                }
                c8 = 65535;
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    c8 = 5;
                    break;
                }
                c8 = 65535;
                break;
            default:
                c8 = 65535;
                break;
        }
        int i10 = (c8 == 0 || c8 == 1 || c8 == 2) ? 2 : (c8 == 3 || c8 == 4 || c8 == 5) ? 0 : 1;
        float f9 = 0.92f;
        if (i9 == 0) {
            f8 = 0.08f;
        } else if (i9 == 1) {
            f8 = 0.5f;
        } else {
            if (i9 != 2) {
                throw new IllegalArgumentException();
            }
            f8 = 0.92f;
        }
        if (i10 == 0) {
            i8 = i10;
            f9 = 0.08f;
        } else if (i10 == 1) {
            i8 = i10;
            f9 = 0.5f;
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            i8 = i10;
        }
        return new C5214b(spanned, null, null, null, f9, 0, i8, f8, i9, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
    }

    /* renamed from: b */
    public static long m15094b(Matcher matcher, int i8) {
        String group = matcher.group(i8 + 1);
        long parseLong = group != null ? Long.parseLong(group) * 3600000 : 0L;
        String group2 = matcher.group(i8 + 2);
        group2.getClass();
        long parseLong2 = (Long.parseLong(group2) * 60000) + parseLong;
        String group3 = matcher.group(i8 + 3);
        group3.getClass();
        long parseLong3 = (Long.parseLong(group3) * 1000) + parseLong2;
        String group4 = matcher.group(i8 + 4);
        if (group4 != null) {
            parseLong3 += Long.parseLong(group4);
        }
        return parseLong3 * 1000;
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

    @Override // p271f3.InterfaceC7169m
    /* renamed from: l */
    public final void mo216l(byte[] bArr, int i8, int i9, C7168l c7168l, InterfaceC5627j interfaceC5627j) {
        String m9421o;
        String str;
        C8992a c8992a = this;
        C5642y c5642y = c8992a.f37644o;
        c5642y.m9406L(i8 + i9, bArr);
        c5642y.m9408N(i8);
        Charset m9404J = c5642y.m9404J();
        if (m9404J == null) {
            m9404J = StandardCharsets.UTF_8;
        }
        long j8 = c7168l.f28846a;
        long j9 = -9223372036854775807L;
        ArrayList arrayList = (j8 == -9223372036854775807L || !c7168l.f28847b) ? null : new ArrayList();
        while (true) {
            String m9421o2 = c5642y.m9421o(m9404J);
            if (m9421o2 == null) {
                break;
            }
            if (!m9421o2.isEmpty()) {
                try {
                    Integer.parseInt(m9421o2);
                    m9421o = c5642y.m9421o(m9404J);
                } catch (NumberFormatException unused) {
                    AbstractC5622e.m9364k("SubripParser", "Skipping invalid index: ".concat(m9421o2));
                }
                if (m9421o == null) {
                    AbstractC5622e.m9364k("SubripParser", "Unexpected end");
                    break;
                }
                Matcher matcher = f37640p.matcher(m9421o);
                if (matcher.matches()) {
                    long m15094b = m15094b(matcher, 1);
                    long m15094b2 = m15094b(matcher, 6);
                    StringBuilder sb = c8992a.f37642m;
                    sb.setLength(0);
                    ArrayList arrayList2 = c8992a.f37643n;
                    arrayList2.clear();
                    String m9421o3 = c5642y.m9421o(m9404J);
                    while (!TextUtils.isEmpty(m9421o3)) {
                        long j10 = j9;
                        if (sb.length() > 0) {
                            sb.append("<br>");
                        }
                        String trim = m9421o3.trim();
                        StringBuilder sb2 = new StringBuilder(trim);
                        Matcher matcher2 = f37641q.matcher(trim);
                        int i10 = 0;
                        while (matcher2.find()) {
                            String group = matcher2.group();
                            arrayList2.add(group);
                            int start = matcher2.start() - i10;
                            int length = group.length();
                            sb2.replace(start, start + length, "");
                            i10 += length;
                            j8 = j8;
                        }
                        sb.append(sb2.toString());
                        m9421o3 = c5642y.m9421o(m9404J);
                        j9 = j10;
                        j8 = j8;
                    }
                    long j11 = j8;
                    long j12 = j9;
                    Spanned fromHtml = Html.fromHtml(sb.toString());
                    int i11 = 0;
                    while (true) {
                        if (i11 >= arrayList2.size()) {
                            str = null;
                            break;
                        }
                        str = (String) arrayList2.get(i11);
                        if (str.matches("\\{\\\\an[1-9]\\}")) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                    if (j11 == j12 || m15094b2 >= j11) {
                        interfaceC5627j.accept(new C7157a(m15094b, m15094b2 - m15094b, AbstractC8318Q.m13924t(m15093a(fromHtml, str))));
                    } else if (arrayList != null) {
                        arrayList.add(new C7157a(m15094b, m15094b2 - m15094b, AbstractC8318Q.m13924t(m15093a(fromHtml, str))));
                    }
                    c8992a = this;
                    j9 = j12;
                    j8 = j11;
                } else {
                    AbstractC5622e.m9364k("SubripParser", "Skipping invalid timing: ".concat(m9421o));
                    c8992a = this;
                }
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                interfaceC5627j.accept((C7157a) obj);
            }
        }
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: v */
    public final int mo226v() {
        return 1;
    }
}
