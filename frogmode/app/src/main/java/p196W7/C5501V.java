package p196W7;

import java.util.ArrayList;
import java.util.Arrays;
import p169T7.C4588e;
import p178U7.AbstractC4814i;
import p187V7.AbstractC5062n;
import p187V7.EnumC5061m;
import p403u3.C11272S;

/* renamed from: W7.V */
/* loaded from: classes3.dex */
public final class C5501V {

    /* renamed from: u */
    public static final char[] f22221u;

    /* renamed from: v */
    public static final int[] f22222v = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};

    /* renamed from: a */
    public final C5511a f22223a;

    /* renamed from: b */
    public final C5466D f22224b;

    /* renamed from: h */
    public final C5490P f22230h;

    /* renamed from: i */
    public final C5488O f22231i;

    /* renamed from: j */
    public AbstractC5492Q f22232j;

    /* renamed from: n */
    public final C5495S f22236n;

    /* renamed from: o */
    public String f22237o;

    /* renamed from: p */
    public String f22238p;

    /* renamed from: q */
    public int f22239q;

    /* renamed from: c */
    public EnumC5549m1 f22225c = EnumC5549m1.f22341m;

    /* renamed from: d */
    public AbstractC5497T f22226d = null;

    /* renamed from: e */
    public boolean f22227e = false;

    /* renamed from: f */
    public final C11272S f22228f = new C11272S(20, false);

    /* renamed from: k */
    public final C5480K f22233k = new C5480K();

    /* renamed from: l */
    public final C5484M f22234l = new C5484M();

    /* renamed from: m */
    public final C5482L f22235m = new C5482L();

    /* renamed from: r */
    public int f22240r = 0;

    /* renamed from: s */
    public final int[] f22241s = new int[1];

    /* renamed from: t */
    public final int[] f22242t = new int[2];

    /* renamed from: g */
    public final int f22229g = 1;

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        f22221u = cArr;
        Arrays.sort(cArr);
    }

    public C5501V(C5514b c5514b) {
        C5490P c5490p = new C5490P(2, c5514b);
        this.f22230h = c5490p;
        this.f22232j = c5490p;
        this.f22231i = new C5488O(3, c5514b);
        C5495S c5495s = new C5495S(6, c5514b);
        c5495s.f22215k = true;
        this.f22236n = c5495s;
        this.f22223a = c5514b.f22273b;
        this.f22224b = c5514b.f22272a.f22187n;
    }

    /* renamed from: a */
    public final void m9100a(EnumC5549m1 enumC5549m1) {
        m9114o(enumC5549m1);
        this.f22223a.m9131b();
    }

    /* renamed from: b */
    public final void m9101b(String str, Object... objArr) {
        C5466D c5466d = this.f22224b;
        if (c5466d.m9042a()) {
            c5466d.add(new C5464C(this.f22223a, String.format("Invalid character reference: ".concat(str), objArr)));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x01e1, code lost:
    
        if (r4.m9123M('=', '-', '_') == false) goto L116;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[] m9102c(Character ch, boolean z8) {
        String str;
        char c6;
        int[] iArr;
        int i8;
        C5511a c5511a = this.f22223a;
        if (!c5511a.m9118B() && (ch == null || ch.charValue() != c5511a.m9117A())) {
            char[] cArr = f22221u;
            c5511a.m9132c();
            if (c5511a.m9118B() || Arrays.binarySearch(cArr, c5511a.f22247o[c5511a.f22248p]) < 0) {
                if (c5511a.f22249q - c5511a.f22248p < 1024) {
                    c5511a.f22250r = 0;
                }
                c5511a.m9132c();
                c5511a.f22252t = c5511a.f22248p;
                boolean m9120F = c5511a.m9120F("#");
                str = "";
                int[] iArr2 = this.f22241s;
                if (m9120F) {
                    boolean m9121H = c5511a.m9121H("X");
                    if (m9121H) {
                        c5511a.m9132c();
                        int i9 = c5511a.f22248p;
                        int i10 = c5511a.f22249q;
                        char[] cArr2 = c5511a.f22247o;
                        int i11 = i9;
                        while (i11 < i10 && AbstractC4814i.m7976i(cArr2[i11])) {
                            i11++;
                        }
                        c5511a.f22248p = i11;
                        str = i11 > i9 ? C5511a.m9116e(c5511a.f22247o, c5511a.f22245m, i9, i11 - i9) : "";
                        iArr = null;
                    } else {
                        c5511a.m9132c();
                        int i12 = c5511a.f22248p;
                        int i13 = c5511a.f22249q;
                        char[] cArr3 = c5511a.f22247o;
                        int i14 = i12;
                        while (true) {
                            if (i14 >= i13) {
                                iArr = null;
                                break;
                            }
                            char c8 = cArr3[i14];
                            iArr = null;
                            if (c8 < '0' || c8 > '9') {
                                break;
                            }
                            i14++;
                        }
                        c5511a.f22248p = i14;
                        if (i14 > i12) {
                            str = C5511a.m9116e(c5511a.f22247o, c5511a.f22245m, i12, i14 - i12);
                        }
                    }
                    if (str.isEmpty()) {
                        m9101b("numeric reference with no numerals", new Object[0]);
                        c5511a.m9129U();
                        return iArr;
                    }
                    c5511a.f22252t = -1;
                    if (!c5511a.m9120F(";")) {
                        m9101b("missing semicolon on [&#%s]", str);
                    }
                    try {
                        i8 = Integer.valueOf(str, m9121H ? 16 : 10).intValue();
                    } catch (NumberFormatException unused) {
                        i8 = -1;
                    }
                    if (i8 == -1 || i8 > 1114111) {
                        m9101b("character [%s] outside of valid range", Integer.valueOf(i8));
                        iArr2[0] = 65533;
                    } else {
                        if (i8 >= 128 && i8 < 160) {
                            m9101b("character [%s] is not a valid unicode code point", Integer.valueOf(i8));
                            i8 = f22222v[i8 - 128];
                        }
                        iArr2[0] = i8;
                    }
                    return iArr2;
                }
                c5511a.m9132c();
                int i15 = c5511a.f22248p;
                while (true) {
                    int i16 = c5511a.f22248p;
                    if (i16 >= c5511a.f22249q || !AbstractC4814i.m7973f(c5511a.f22247o[i16])) {
                        break;
                    }
                    c5511a.f22248p++;
                }
                while (true) {
                    int i17 = c5511a.f22248p;
                    if (i17 < c5511a.f22249q && AbstractC4814i.m7975h(c5511a.f22247o[i17])) {
                        c5511a.f22248p++;
                    }
                }
                String m9116e = C5511a.m9116e(c5511a.f22247o, c5511a.f22245m, i15, c5511a.f22248p - i15);
                boolean m9122J = c5511a.m9122J(';');
                char[] cArr4 = AbstractC5062n.f20489a;
                EnumC5061m enumC5061m = EnumC5061m.f20482r;
                int binarySearch = Arrays.binarySearch(enumC5061m.f20485m, m9116e);
                if ((binarySearch >= 0 ? enumC5061m.f20486n[binarySearch] : -1) == -1) {
                    EnumC5061m enumC5061m2 = EnumC5061m.f20483s;
                    int binarySearch2 = Arrays.binarySearch(enumC5061m2.f20485m, m9116e);
                    if ((binarySearch2 >= 0 ? enumC5061m2.f20486n[binarySearch2] : -1) == -1 || !m9122J) {
                        c5511a.m9129U();
                        if (m9122J) {
                            m9101b("invalid named reference [%s]", m9116e);
                        }
                        if (z8) {
                            return null;
                        }
                        ArrayList arrayList = AbstractC5062n.f20491c;
                        int size = arrayList.size();
                        int i18 = 0;
                        while (true) {
                            if (i18 >= size) {
                                break;
                            }
                            Object obj = arrayList.get(i18);
                            i18++;
                            String str2 = (String) obj;
                            if (m9116e.startsWith(str2)) {
                                str = str2;
                                break;
                            }
                        }
                        if (str.isEmpty()) {
                            return null;
                        }
                        c5511a.m9120F(str);
                        m9116e = str;
                    }
                }
                if (z8) {
                    if (!c5511a.m9124O()) {
                        if (!(c5511a.m9118B() ? false : AbstractC4814i.m7975h(c5511a.f22247o[c5511a.f22248p]))) {
                        }
                    }
                    c5511a.m9129U();
                    return null;
                }
                c5511a.f22252t = -1;
                if (!c5511a.m9120F(";")) {
                    m9101b("missing semicolon on [&%s]", m9116e);
                }
                String str3 = (String) AbstractC5062n.f20490b.get(m9116e);
                int[] iArr3 = this.f22242t;
                if (str3 != null) {
                    iArr3[0] = str3.codePointAt(0);
                    iArr3[1] = str3.codePointAt(1);
                    c6 = 2;
                } else {
                    EnumC5061m enumC5061m3 = EnumC5061m.f20483s;
                    int binarySearch3 = Arrays.binarySearch(enumC5061m3.f20485m, m9116e);
                    int i19 = binarySearch3 >= 0 ? enumC5061m3.f20486n[binarySearch3] : -1;
                    if (i19 != -1) {
                        iArr3[0] = i19;
                        c6 = 1;
                    } else {
                        c6 = 0;
                    }
                }
                if (c6 == 1) {
                    iArr2[0] = iArr3[0];
                    return iArr2;
                }
                if (c6 == 2) {
                    return iArr3;
                }
                throw new C4588e("Unexpected characters returned for ".concat(m9116e));
            }
        }
        return null;
    }

    /* renamed from: d */
    public final AbstractC5492Q m9103d(boolean z8) {
        AbstractC5492Q abstractC5492Q;
        if (z8) {
            abstractC5492Q = this.f22230h;
            abstractC5492Q.mo9077f();
        } else {
            abstractC5492Q = this.f22231i;
            abstractC5492Q.mo9077f();
        }
        this.f22232j = abstractC5492Q;
        return abstractC5492Q;
    }

    /* renamed from: e */
    public final void m9104e() {
        this.f22228f.m18511R();
    }

    /* renamed from: f */
    public final void m9105f(char c6) {
        C5480K c5480k = this.f22233k;
        c5480k.f22201d.m18520w(c6);
        c5480k.f22217b = this.f22240r;
        c5480k.f22218c = this.f22223a.m9127S();
    }

    /* renamed from: g */
    public final void m9106g(AbstractC5497T abstractC5497T) {
        if (this.f22227e) {
            throw new C4588e("Must be false");
        }
        this.f22226d = abstractC5497T;
        this.f22227e = true;
        abstractC5497T.f22217b = this.f22239q;
        C5511a c5511a = this.f22223a;
        abstractC5497T.f22218c = c5511a.m9127S();
        this.f22240r = c5511a.m9127S();
        int i8 = abstractC5497T.f22216a;
        if (i8 == 2) {
            this.f22237o = ((C5490P) abstractC5497T).f22208d.m18515V();
            this.f22238p = null;
        } else if (i8 == 3) {
            C5488O c5488o = (C5488O) abstractC5497T;
            if (c5488o.f22211g != null) {
                Object[] objArr = {c5488o.m9085l()};
                C5466D c5466d = this.f22224b;
                if (c5466d.m9042a()) {
                    c5466d.add(new C5464C(c5511a, "Attributes incorrectly present on end tag [/%s]", objArr));
                }
            }
        }
    }

    /* renamed from: h */
    public final void m9107h(String str) {
        C5480K c5480k = this.f22233k;
        c5480k.f22201d.m18521y(str);
        c5480k.f22217b = this.f22240r;
        c5480k.f22218c = this.f22223a.m9127S();
    }

    /* renamed from: i */
    public final void m9108i() {
        m9106g(this.f22235m);
    }

    /* renamed from: j */
    public final void m9109j() {
        m9106g(this.f22234l);
    }

    /* renamed from: k */
    public final void m9110k() {
        AbstractC5492Q abstractC5492Q = this.f22232j;
        if (abstractC5492Q.f22212h.m18503J()) {
            abstractC5492Q.m9084k();
        }
        m9106g(this.f22232j);
    }

    /* renamed from: l */
    public final void m9111l(EnumC5549m1 enumC5549m1) {
        C5466D c5466d = this.f22224b;
        if (c5466d.m9042a()) {
            c5466d.add(new C5464C(this.f22223a, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{enumC5549m1}));
        }
    }

    /* renamed from: m */
    public final void m9112m(EnumC5549m1 enumC5549m1) {
        C5466D c5466d = this.f22224b;
        if (c5466d.m9042a()) {
            C5511a c5511a = this.f22223a;
            c5466d.add(new C5464C(c5511a, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(c5511a.m9117A()), enumC5549m1}));
        }
    }

    /* renamed from: n */
    public final boolean m9113n() {
        return this.f22237o != null && this.f22232j.f22208d.m18515V().equalsIgnoreCase(this.f22237o);
    }

    /* renamed from: o */
    public final void m9114o(EnumC5549m1 enumC5549m1) {
        if (enumC5549m1 == EnumC5549m1.f22355t) {
            this.f22239q = this.f22223a.m9127S();
        }
        this.f22225c = enumC5549m1;
    }
}
