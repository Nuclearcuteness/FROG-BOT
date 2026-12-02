package p196W7;

import java.io.StringReader;
import java.util.ArrayList;
import org.chromium.net.UrlRequest;
import p169T7.AbstractC4587d;
import p169T7.C4588e;
import p178U7.AbstractC4814i;
import p178U7.C4806a;
import p187V7.C5051c;
import p187V7.C5052d;
import p187V7.C5053e;
import p187V7.C5054f;
import p187V7.C5056h;
import p187V7.C5060l;
import p187V7.C5063o;
import p187V7.C5072x;
import p188W.AbstractC5147m;
import p403u3.C11272S;

/* renamed from: W7.b */
/* loaded from: classes3.dex */
public final class C5514b {

    /* renamed from: a */
    public C5470F f22272a;

    /* renamed from: b */
    public C5511a f22273b;

    /* renamed from: c */
    public C5501V f22274c;

    /* renamed from: d */
    public C5056h f22275d;

    /* renamed from: e */
    public ArrayList f22276e;

    /* renamed from: f */
    public String f22277f;

    /* renamed from: g */
    public AbstractC5497T f22278g;

    /* renamed from: h */
    public C5468E f22279h;

    /* renamed from: i */
    public C5476I f22280i;

    /* renamed from: j */
    public C5490P f22281j;

    /* renamed from: l */
    public EnumC5462B f22283l;

    /* renamed from: m */
    public EnumC5462B f22284m;

    /* renamed from: n */
    public boolean f22285n;

    /* renamed from: o */
    public C5060l f22286o;

    /* renamed from: p */
    public C5063o f22287p;

    /* renamed from: q */
    public C5060l f22288q;

    /* renamed from: r */
    public ArrayList f22289r;

    /* renamed from: s */
    public ArrayList f22290s;

    /* renamed from: t */
    public ArrayList f22291t;

    /* renamed from: u */
    public C5488O f22292u;

    /* renamed from: v */
    public boolean f22293v;

    /* renamed from: w */
    public boolean f22294w;

    /* renamed from: x */
    public boolean f22295x;

    /* renamed from: z */
    public static final String[] f22271z = {"applet", "caption", "html", "marquee", "object", "table", "td", "template", "th"};

    /* renamed from: A */
    public static final String[] f22258A = {"annotation-xml", "mi", "mn", "mo", "ms", "mtext"};

    /* renamed from: B */
    public static final String[] f22259B = {"desc", "foreignobject", "title"};

    /* renamed from: C */
    public static final String[] f22260C = {"ol", "ul"};

    /* renamed from: D */
    public static final String[] f22261D = {"button"};

    /* renamed from: E */
    public static final String[] f22262E = {"html", "table"};

    /* renamed from: F */
    public static final String[] f22263F = {"optgroup", "option"};

    /* renamed from: G */
    public static final String[] f22264G = {"dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc"};

    /* renamed from: H */
    public static final String[] f22265H = {"caption", "colgroup", "dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};

    /* renamed from: I */
    public static final String[] f22266I = {"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", "br", "button", "caption", "center", "col", "colgroup", "dd", "details", "dir", "div", "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", "head", "header", "hgroup", "hr", "html", "iframe", "img", "input", "keygen", "li", "link", "listing", "main", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "search", "section", "select", "source", "style", "summary", "table", "tbody", "td", "template", "textarea", "tfoot", "th", "thead", "title", "tr", "track", "ul", "wbr", "xmp"};

    /* renamed from: J */
    public static final String[] f22267J = {"annotation-xml", "mi", "mn", "mo", "ms", "mtext"};

    /* renamed from: K */
    public static final String[] f22268K = {"mi", "mn", "mo", "ms", "mtext"};

    /* renamed from: L */
    public static final String[] f22269L = {"desc", "foreignObject", "title"};

    /* renamed from: M */
    public static final String[] f22270M = {"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};

    /* renamed from: k */
    public final C5488O f22282k = new C5488O(3, this);

    /* renamed from: y */
    public final String[] f22296y = {null};

    /* renamed from: C */
    public static boolean m9140C(C5060l c5060l) {
        String m9054i;
        C5472G c5472g = c5060l.f20478p;
        String str = c5472g.f22191m;
        m9054i = c5472g.m9054i();
        str.getClass();
        switch (str) {
            case "http://www.w3.org/1999/xhtml":
                return AbstractC4814i.m7972e(m9054i, f22266I);
            case "http://www.w3.org/2000/svg":
                return AbstractC4814i.m7972e(m9054i, f22269L);
            case "http://www.w3.org/1998/Math/MathML":
                return AbstractC4814i.m7972e(m9054i, f22267J);
            default:
                return false;
        }
    }

    /* renamed from: E */
    public static boolean m9141E(ArrayList arrayList, C5060l c5060l) {
        int size = arrayList.size();
        int i8 = size - 1;
        int i9 = i8 >= 256 ? size - 257 : 0;
        while (i8 >= i9) {
            if (((C5060l) arrayList.get(i8)) == c5060l) {
                return true;
            }
            i8--;
        }
        return false;
    }

    /* renamed from: A */
    public final void m9142A(C5490P c5490p, String str) {
        C5060l m9165g = m9165g(c5490p, str, true);
        m9168j(m9165g);
        if (c5490p.f22210f) {
            m9165g.f20478p.f22194p |= 32;
            m9146G();
        }
    }

    /* renamed from: B */
    public final void m9143B(C5490P c5490p, boolean z8, boolean z9) {
        C5063o c5063o = (C5063o) m9165g(c5490p, "http://www.w3.org/1999/xhtml", false);
        if (!z9) {
            this.f22287p = c5063o;
        } else if (!m9144D("template")) {
            this.f22287p = c5063o;
        }
        m9168j(c5063o);
        if (z8) {
            return;
        }
        m9146G();
    }

    /* renamed from: D */
    public final boolean m9144D(String str) {
        return m9173o(str) != null;
    }

    /* renamed from: F */
    public final boolean m9145F(String[] strArr) {
        for (int size = this.f22276e.size() - 1; size >= 0; size--) {
            if (!AbstractC4814i.m7972e(((C5060l) this.f22276e.get(size)).f20478p.f22193o, strArr)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: G */
    public final C5060l m9146G() {
        return (C5060l) this.f22276e.remove(this.f22276e.size() - 1);
    }

    /* renamed from: H */
    public final void m9147H(String str) {
        for (int size = this.f22276e.size() - 1; size >= 0; size--) {
            C5472G c5472g = m9146G().f20478p;
            if (c5472g.m9054i().equals(str) && c5472g.m9053h().equals("http://www.w3.org/1999/xhtml")) {
                return;
            }
        }
    }

    /* renamed from: I */
    public final void m9148I() {
        if (this.f22290s.size() > 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        if ("malignmark".equals(r4.f22209e) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        if (r10.f22216a == 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a1, code lost:
    
        if (r0.equals("application/xhtml+xml") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00be, code lost:
    
        if (r10.f22216a != 5) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b4, code lost:
    
        if (p178U7.AbstractC4814i.m7971d(r3.f22192n, p196W7.C5514b.f22269L) != false) goto L44;
     */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m9149J(AbstractC5497T abstractC5497T) {
        boolean z8 = true;
        if (!this.f22276e.isEmpty()) {
            C5060l m9166h = m9166h();
            String str = m9166h.f20478p.f22191m;
            if (!"http://www.w3.org/1999/xhtml".equals(str)) {
                C5472G c5472g = m9166h.f20478p;
                if ("http://www.w3.org/1998/Math/MathML".equals(c5472g.f22191m) && AbstractC4814i.m7972e(c5472g.f22193o, f22268K)) {
                    if (abstractC5497T.m9092e()) {
                        C5490P c5490p = (C5490P) abstractC5497T;
                        if (!"mglyph".equals(c5490p.f22209e)) {
                        }
                    }
                }
                if (!"http://www.w3.org/1998/Math/MathML".equals(str) || !m9166h.m8298v("annotation-xml") || !abstractC5497T.m9092e() || !"svg".equals(((C5490P) abstractC5497T).f22209e)) {
                    String str2 = c5472g.f22191m;
                    if ("http://www.w3.org/1998/Math/MathML".equals(str2) && m9166h.m8298v("annotation-xml")) {
                        String m7961d = C4806a.m7961d(m9166h.mo8283h("encoding"));
                        if (!m7961d.equals("text/html")) {
                        }
                        if (!abstractC5497T.m9092e()) {
                        }
                    }
                    if ("http://www.w3.org/2000/svg".equals(str2)) {
                    }
                    z8 = abstractC5497T.m9090c();
                }
            }
        }
        return (z8 ? this.f22283l : EnumC5462B.f22162J).mo9041d(abstractC5497T, this);
    }

    /* renamed from: K */
    public final boolean m9150K(String str) {
        AbstractC5497T abstractC5497T = this.f22278g;
        C5488O c5488o = this.f22282k;
        if (abstractC5497T == c5488o) {
            C5488O c5488o2 = new C5488O(3, this);
            c5488o2.m9083j(str);
            return m9149J(c5488o2);
        }
        c5488o.mo9077f();
        c5488o.m9083j(str);
        return m9149J(c5488o);
    }

    /* renamed from: L */
    public final void m9151L(String str) {
        C5490P c5490p = this.f22281j;
        if (this.f22278g == c5490p) {
            C5490P c5490p2 = new C5490P(2, this);
            c5490p2.m9083j(str);
            m9149J(c5490p2);
        } else {
            c5490p.mo9077f();
            c5490p.m9083j(str);
            m9149J(c5490p);
        }
    }

    /* renamed from: M */
    public final void m9152M(EnumC5462B enumC5462B) {
        this.f22290s.add(enumC5462B);
    }

    /* renamed from: N */
    public final void m9153N() {
        if (this.f22276e.size() > 256) {
            return;
        }
        boolean z8 = true;
        C5060l c5060l = this.f22289r.size() > 0 ? (C5060l) AbstractC5147m.m8441l(1, this.f22289r) : null;
        if (c5060l == null || m9141E(this.f22276e, c5060l)) {
            return;
        }
        int size = this.f22289r.size();
        int i8 = size - 12;
        if (i8 < 0) {
            i8 = 0;
        }
        int i9 = size - 1;
        int i10 = i9;
        while (i10 != i8) {
            i10--;
            c5060l = (C5060l) this.f22289r.get(i10);
            if (c5060l == null || m9141E(this.f22276e, c5060l)) {
                z8 = false;
                break;
            }
        }
        while (true) {
            if (!z8) {
                i10++;
                c5060l = (C5060l) this.f22289r.get(i10);
            }
            AbstractC4587d.m7631I(c5060l);
            C5060l c5060l2 = new C5060l(this.f22280i.m9076s(c5060l.mo8242y(), c5060l.f20478p.f22193o, "http://www.w3.org/1999/xhtml", this.f22279h.f22184a), null, c5060l.mo8268j().clone());
            m9168j(c5060l2);
            this.f22289r.set(i10, c5060l2);
            if (i10 == i9) {
                return;
            } else {
                z8 = false;
            }
        }
    }

    /* renamed from: O */
    public final void m9154O(C5060l c5060l) {
        for (int size = this.f22289r.size() - 1; size >= 0; size--) {
            if (((C5060l) this.f22289r.get(size)) == c5060l) {
                this.f22289r.remove(size);
                return;
            }
        }
    }

    /* renamed from: P */
    public final void m9155P(C5060l c5060l) {
        for (int size = this.f22276e.size() - 1; size >= 0; size--) {
            if (((C5060l) this.f22276e.get(size)) == c5060l) {
                this.f22276e.remove(size);
                return;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x0110. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x014f A[SYNTHETIC] */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m9156Q() {
        char c6;
        int size = this.f22276e.size();
        int i8 = size - 1;
        int i9 = i8 >= 256 ? size - 257 : 0;
        EnumC5462B enumC5462B = this.f22283l;
        if (this.f22276e.size() == 0) {
            this.f22283l = EnumC5462B.f22170s;
        }
        boolean z8 = false;
        while (true) {
            if (i8 >= i9) {
                C5060l c5060l = (C5060l) this.f22276e.get(i8);
                if (i8 == i9) {
                    if (this.f22295x) {
                        c5060l = this.f22288q;
                    }
                    z8 = true;
                }
                String str = c5060l != null ? c5060l.f20478p.f22193o : "";
                if ("http://www.w3.org/1999/xhtml".equals(c5060l.f20478p.f22191m)) {
                    str.getClass();
                    switch (str.hashCode()) {
                        case -1644953643:
                            if (str.equals("frameset")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1321546630:
                            if (str.equals("template")) {
                                c6 = 1;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -906021636:
                            if (str.equals("select")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -636197633:
                            if (str.equals("colgroup")) {
                                c6 = 3;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 3696:
                            if (str.equals("td")) {
                                c6 = 4;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 3700:
                            if (str.equals("th")) {
                                c6 = 5;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 3710:
                            if (str.equals("tr")) {
                                c6 = 6;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 3029410:
                            if (str.equals("body")) {
                                c6 = 7;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 3198432:
                            if (str.equals("head")) {
                                c6 = '\b';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 3213227:
                            if (str.equals("html")) {
                                c6 = '\t';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 110115790:
                            if (str.equals("table")) {
                                c6 = '\n';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 110157846:
                            if (str.equals("tbody")) {
                                c6 = 11;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 110277346:
                            if (str.equals("tfoot")) {
                                c6 = '\f';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 110326868:
                            if (str.equals("thead")) {
                                c6 = '\r';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 552573414:
                            if (str.equals("caption")) {
                                c6 = 14;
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
                            this.f22283l = EnumC5462B.f22158F;
                            break;
                        case 1:
                            EnumC5462B enumC5462B2 = this.f22290s.size() > 0 ? (EnumC5462B) AbstractC5147m.m8441l(1, this.f22290s) : null;
                            AbstractC4587d.m7632J(enumC5462B2, "Bug: no template insertion mode on stack!");
                            this.f22283l = enumC5462B2;
                            break;
                        case 2:
                            this.f22283l = EnumC5462B.f22154B;
                            break;
                        case 3:
                            this.f22283l = EnumC5462B.f22175x;
                            break;
                        case 4:
                        case 5:
                            if (!z8) {
                                this.f22283l = EnumC5462B.f22153A;
                                break;
                            }
                            if (!z8) {
                                break;
                            } else {
                                this.f22283l = EnumC5462B.f22170s;
                                break;
                            }
                        case 6:
                            this.f22283l = EnumC5462B.f22177z;
                            break;
                        case 7:
                            this.f22283l = EnumC5462B.f22170s;
                            break;
                        case '\b':
                            if (!z8) {
                                this.f22283l = EnumC5462B.f22167p;
                                break;
                            }
                            if (!z8) {
                            }
                            break;
                        case '\t':
                            this.f22283l = this.f22286o == null ? EnumC5462B.f22166o : EnumC5462B.f22169r;
                            break;
                        case '\n':
                            this.f22283l = EnumC5462B.f22172u;
                            break;
                        case 11:
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            this.f22283l = EnumC5462B.f22176y;
                            break;
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            this.f22283l = EnumC5462B.f22174w;
                            break;
                        default:
                            if (!z8) {
                            }
                            break;
                    }
                }
                i8--;
            }
        }
        return this.f22283l != enumC5462B;
    }

    /* renamed from: R */
    public final void m9157R() {
        while (true) {
            if (this.f22278g.f22216a == 7) {
                ArrayList arrayList = this.f22276e;
                if (arrayList == null) {
                    break;
                } else if (arrayList.isEmpty()) {
                    this.f22276e = null;
                } else {
                    m9146G();
                }
            } else {
                C5501V c5501v = this.f22274c;
                while (!c5501v.f22227e) {
                    c5501v.f22225c.mo9037d(c5501v, c5501v.f22223a);
                }
                C5480K c5480k = c5501v.f22233k;
                boolean m18503J = c5480k.f22201d.m18503J();
                AbstractC5497T abstractC5497T = c5480k;
                if (!m18503J) {
                    c5501v.f22227e = false;
                    abstractC5497T = c5501v.f22226d;
                }
                this.f22278g = abstractC5497T;
                m9149J(abstractC5497T);
                abstractC5497T.mo9077f();
            }
        }
        C5511a c5511a = this.f22273b;
        if (c5511a == null) {
            return;
        }
        c5511a.close();
        this.f22273b = null;
        this.f22274c = null;
        this.f22276e = null;
    }

    /* renamed from: S */
    public final C5472G m9158S(C5490P c5490p) {
        return this.f22280i.m9076s(c5490p.f22208d.m18515V(), c5490p.f22209e, "http://www.w3.org/1999/xhtml", this.f22279h.f22184a);
    }

    /* renamed from: a */
    public final C5060l m9159a(C5060l c5060l) {
        if (!m9141E(this.f22276e, c5060l)) {
            return null;
        }
        for (int size = this.f22276e.size() - 1; size > 0; size--) {
            if (((C5060l) this.f22276e.get(size)) == c5060l) {
                return (C5060l) this.f22276e.get(size - 1);
            }
        }
        return null;
    }

    /* renamed from: b */
    public final void m9160b(C5060l c5060l) {
        int size = this.f22289r.size();
        int i8 = size - 13;
        int i9 = 0;
        if (i8 < 0) {
            i8 = 0;
        }
        for (int i10 = size - 1; i10 >= i8; i10--) {
            C5060l c5060l2 = (C5060l) this.f22289r.get(i10);
            if (c5060l2 == null) {
                return;
            }
            if (c5060l.f20478p.f22193o.equals(c5060l2.f20478p.f22193o) && c5060l.mo8268j().equals(c5060l2.mo8268j())) {
                i9++;
            }
            if (i9 == 3) {
                this.f22289r.remove(i10);
                return;
            }
        }
    }

    /* renamed from: c */
    public final void m9161c() {
        while (!this.f22289r.isEmpty()) {
            int size = this.f22289r.size();
            if ((size > 0 ? (C5060l) this.f22289r.remove(size - 1) : null) == null) {
                return;
            }
        }
    }

    /* renamed from: d */
    public final void m9162d(String... strArr) {
        for (int size = this.f22276e.size() - 1; size >= 0; size--) {
            C5060l c5060l = (C5060l) this.f22276e.get(size);
            if ("http://www.w3.org/1999/xhtml".equals(c5060l.f20478p.f22191m) && (AbstractC4814i.m7971d(c5060l.f20478p.f22193o, strArr) || c5060l.m8298v("html"))) {
                return;
            }
            m9146G();
        }
    }

    /* renamed from: e */
    public final void m9163e() {
        m9162d("table", "template");
    }

    /* renamed from: f */
    public final void m9164f() {
        m9162d("tr", "template");
    }

    /* renamed from: g */
    public final C5060l m9165g(C5490P c5490p, String str, boolean z8) {
        int i8;
        C5051c c5051c = c5490p.f22211g;
        if (c5051c != null && c5051c.size() != 0) {
            if (!z8 && !this.f22279h.f22185b) {
                for (int i9 = 0; i9 < c5051c.f20461m; i9++) {
                    String str2 = c5051c.f20462n[i9];
                    if (!C5051c.m8224q(str2)) {
                        c5051c.f20462n[i9] = C4806a.m7960c(str2);
                    }
                }
            }
            C5468E c5468e = this.f22279h;
            if (c5051c.f20461m == 0) {
                i8 = 0;
            } else {
                boolean z9 = c5468e.f22185b;
                int i10 = 0;
                i8 = 0;
                while (i10 < c5051c.f20461m) {
                    String str3 = c5051c.f20462n[i10];
                    i10++;
                    int i11 = i10;
                    while (i11 < c5051c.f20461m) {
                        if ((z9 && str3.equals(c5051c.f20462n[i11])) || (!z9 && str3.equalsIgnoreCase(c5051c.f20462n[i11]))) {
                            i8++;
                            c5051c.m8236t(i11);
                            i11--;
                        }
                        i11++;
                    }
                }
            }
            if (i8 > 0) {
                m9170l("Dropped duplicate attribute(s) in tag [%s]", c5490p.f22209e);
            }
        }
        C5472G m9076s = this.f22280i.m9076s(c5490p.f22208d.m18515V(), c5490p.f22209e, str, (z8 ? C5468E.f22183d : this.f22279h).f22184a);
        return m9076s.f22193o.equals("form") ? new C5063o(m9076s, c5051c) : new C5060l(m9076s, null, c5051c);
    }

    /* renamed from: h */
    public final C5060l m9166h() {
        int size = this.f22276e.size();
        return size > 0 ? (C5060l) this.f22276e.get(size - 1) : this.f22275d;
    }

    /* renamed from: i */
    public final boolean m9167i(String str) {
        C5060l m9166h;
        if (this.f22276e.size() == 0 || (m9166h = m9166h()) == null) {
            return false;
        }
        C5472G c5472g = m9166h.f20478p;
        return c5472g.f22193o.equals(str) && c5472g.f22191m.equals("http://www.w3.org/1999/xhtml");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e9  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9168j(C5060l c5060l) {
        C5060l c5060l2;
        boolean z8;
        int i8 = this.f22272a.f22190q;
        if (i8 != Integer.MAX_VALUE) {
            while (this.f22276e.size() >= i8) {
                C5060l m9146G = m9146G();
                if (m9146G == this.f22286o) {
                    this.f22286o = null;
                }
                if (m9146G == this.f22287p) {
                    this.f22287p = null;
                }
                m9154O(m9146G);
                if (m9146G.m8298v("template")) {
                    m9161c();
                    if (this.f22290s.size() > 0) {
                        m9148I();
                    }
                    m9156Q();
                }
            }
        }
        if (this.f22287p != null && c5060l.f20478p.f22191m.equals("http://www.w3.org/1999/xhtml") && AbstractC4814i.m7972e(c5060l.f20478p.f22193o, f22270M)) {
            this.f22287p.f20494v.add(c5060l);
        }
        if (this.f22272a.f22187n.m9042a() && c5060l.m8297t("xmlns")) {
            String mo8283h = c5060l.mo8283h("xmlns");
            C5472G c5472g = c5060l.f20478p;
            if (!mo8283h.equals(c5472g.f22191m)) {
                m9170l("Invalid xmlns attribute [%s] on tag [%s]", c5060l.mo8283h("xmlns"), c5472g.f22192n);
            }
        }
        if (this.f22294w && AbstractC4814i.m7972e(m9166h().f20478p.f22193o, AbstractC5460A.f22152z)) {
            C5060l m9173o = m9173o("table");
            if (m9173o != null) {
                c5060l2 = m9173o.f20497m;
                if (c5060l2 != null) {
                    z8 = true;
                    if (z8) {
                        c5060l2.m8257Q(c5060l);
                    } else {
                        AbstractC4587d.m7631I(m9173o);
                        AbstractC4587d.m7631I(m9173o.f20497m);
                        if (c5060l.f20497m == m9173o.f20497m) {
                            c5060l.m8286H();
                        }
                        m9173o.f20497m.m8294b(m9173o.m8292O(), c5060l);
                    }
                } else {
                    c5060l2 = m9159a(m9173o);
                }
            } else {
                c5060l2 = (C5060l) this.f22276e.get(0);
            }
            z8 = false;
            if (z8) {
            }
        } else {
            m9166h().m8257Q(c5060l);
        }
        this.f22276e.add(c5060l);
    }

    /* renamed from: k */
    public final void m9169k(EnumC5462B enumC5462B) {
        if (this.f22272a.f22187n.m9042a()) {
            this.f22272a.f22187n.add(new C5464C(this.f22273b, "Unexpected %s token [%s] when in state [%s]", new Object[]{this.f22278g.getClass().getSimpleName(), this.f22278g, enumC5462B}));
        }
    }

    /* renamed from: l */
    public final void m9170l(String str, Object... objArr) {
        C5466D c5466d = this.f22272a.f22187n;
        if (c5466d.m9042a()) {
            c5466d.add(new C5464C(this.f22273b, str, objArr));
        }
    }

    /* renamed from: m */
    public final void m9171m(String str) {
        while (AbstractC4814i.m7972e(m9166h().f20478p.m9054i(), f22264G)) {
            if (str != null && m9167i(str)) {
                return;
            } else {
                m9146G();
            }
        }
    }

    /* renamed from: n */
    public final void m9172n(boolean z8) {
        String[] strArr = z8 ? f22265H : f22264G;
        while ("http://www.w3.org/1999/xhtml".equals(m9166h().f20478p.f22191m) && AbstractC4814i.m7972e(m9166h().f20478p.f22193o, strArr)) {
            m9146G();
        }
    }

    /* renamed from: o */
    public final C5060l m9173o(String str) {
        int size = this.f22276e.size();
        int i8 = size - 1;
        int i9 = i8 >= 256 ? size - 257 : 0;
        while (i8 >= i9) {
            C5060l c5060l = (C5060l) this.f22276e.get(i8);
            C5472G c5472g = c5060l.f20478p;
            if (c5472g.m9054i().equals(str) && c5472g.m9053h().equals("http://www.w3.org/1999/xhtml")) {
                return c5060l;
            }
            i8--;
        }
        return null;
    }

    /* renamed from: p */
    public final boolean m9174p(String str) {
        String[] strArr = f22261D;
        String[] strArr2 = f22271z;
        String[] strArr3 = this.f22296y;
        strArr3[0] = str;
        return m9177s(strArr3, strArr2, strArr);
    }

    /* renamed from: q */
    public final boolean m9175q(String str) {
        String[] strArr = f22271z;
        String[] strArr2 = this.f22296y;
        strArr2[0] = str;
        return m9177s(strArr2, strArr, null);
    }

    /* renamed from: r */
    public final boolean m9176r(String str) {
        for (int size = this.f22276e.size() - 1; size >= 0; size--) {
            String str2 = ((C5060l) this.f22276e.get(size)).f20478p.f22193o;
            if (str2.equals(str)) {
                return true;
            }
            if (!AbstractC4814i.m7972e(str2, f22263F)) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: s */
    public final boolean m9177s(String[] strArr, String[] strArr2, String[] strArr3) {
        for (int size = this.f22276e.size() - 1; size >= 0; size--) {
            C5472G c5472g = ((C5060l) this.f22276e.get(size)).f20478p;
            String str = c5472g.f22193o;
            String str2 = c5472g.f22191m;
            if (str2.equals("http://www.w3.org/1999/xhtml")) {
                if (AbstractC4814i.m7972e(str, strArr)) {
                    return true;
                }
                if (AbstractC4814i.m7972e(str, strArr2)) {
                    return false;
                }
                if (strArr3 != null && AbstractC4814i.m7972e(str, strArr3)) {
                    return false;
                }
            } else if (strArr2 != f22271z) {
                continue;
            } else {
                if (str2.equals("http://www.w3.org/1998/Math/MathML") && AbstractC4814i.m7972e(str, f22258A)) {
                    return false;
                }
                if (str2.equals("http://www.w3.org/2000/svg") && AbstractC4814i.m7972e(str, f22259B)) {
                    return false;
                }
            }
        }
        return false;
    }

    /* renamed from: t */
    public final boolean m9178t(String str) {
        String[] strArr = f22262E;
        String[] strArr2 = this.f22296y;
        strArr2[0] = str;
        return m9177s(strArr2, strArr, null);
    }

    public final String toString() {
        return "TreeBuilder{currentToken=" + this.f22278g + ", state=" + this.f22283l + ", currentElement=" + m9166h() + '}';
    }

    /* renamed from: u */
    public final void m9179u(StringReader stringReader, String str, C5470F c5470f) {
        if (str == null) {
            throw new C4588e("The parameter 'baseUri' must not be null.");
        }
        c5470f.f22186m.getClass();
        C5056h c5056h = new C5056h(str);
        this.f22275d = c5056h;
        c5056h.f20471w = c5470f;
        this.f22272a = c5470f;
        this.f22279h = c5470f.f22188o;
        C5511a c5511a = new C5511a(stringReader);
        this.f22273b = c5511a;
        c5470f.f22187n.getClass();
        c5511a.f22254v = null;
        c5470f.f22187n.getClass();
        this.f22274c = new C5501V(this);
        this.f22276e = new ArrayList(32);
        this.f22280i = c5470f.m9045c();
        C5490P c5490p = new C5490P(2, this);
        this.f22281j = c5490p;
        this.f22278g = c5490p;
        this.f22277f = str;
        this.f22283l = EnumC5462B.f22164m;
        this.f22284m = null;
        this.f22285n = false;
        this.f22286o = null;
        this.f22287p = null;
        this.f22288q = null;
        this.f22289r = new ArrayList();
        this.f22290s = new ArrayList();
        this.f22291t = new ArrayList();
        this.f22292u = new C5488O(3, this);
        this.f22293v = true;
        this.f22294w = false;
        this.f22295x = false;
    }

    /* renamed from: v */
    public final void m9180v(C5480K c5480k, boolean z8) {
        C11272S c11272s = c5480k.f22201d;
        String m18515V = c11272s.m18515V();
        if (m18515V.indexOf(0) != -1) {
            String replace = z8 ? m18515V.replace((char) 0, (char) 65533) : m18515V.replace(C5480K.f22200e, "");
            c11272s.m18511R();
            c11272s.f47926n = replace;
        }
        m9181w(c5480k, m9166h());
    }

    /* renamed from: w */
    public final void m9181w(C5480K c5480k, C5060l c5060l) {
        String m18515V = c5480k.f22201d.m18515V();
        c5060l.m8257Q(c5480k instanceof C5478J ? new C5052d(m18515V) : c5060l.f20478p.m9048c(256) ? new C5054f(m18515V) : new C5072x(m18515V));
    }

    /* renamed from: x */
    public final void m9182x(C5482L c5482l) {
        m9166h().m8257Q(new C5053e(c5482l.f22202d.m18515V()));
    }

    /* renamed from: y */
    public final C5060l m9183y(C5490P c5490p) {
        C5060l m9165g = m9165g(c5490p, "http://www.w3.org/1999/xhtml", false);
        m9168j(m9165g);
        boolean z8 = c5490p.f22210f;
        C5472G c5472g = m9165g.f20478p;
        if (z8) {
            c5472g.f22194p |= 32;
            if (!c5472g.m9050e()) {
                if (c5472g.m9051f() && c5472g.m9052g()) {
                    this.f22274c.m9114o(EnumC5549m1.f22341m);
                    C5501V c5501v = this.f22274c;
                    C5488O c5488o = this.f22292u;
                    c5488o.mo9077f();
                    c5488o.m9083j(c5472g.f22192n);
                    c5501v.m9106g(c5488o);
                } else {
                    C5501V c5501v2 = this.f22274c;
                    Object[] objArr = {c5472g.f22193o};
                    C5466D c5466d = c5501v2.f22224b;
                    if (c5466d.m9042a()) {
                        c5466d.add(new C5464C(c5501v2.f22223a, "Tag [%s] cannot be self-closing; not a void tag", objArr));
                    }
                }
            }
        }
        if (c5472g.m9050e()) {
            m9146G();
        }
        return m9165g;
    }

    /* renamed from: z */
    public final C5060l m9184z(C5490P c5490p) {
        C5060l m9165g = m9165g(c5490p, "http://www.w3.org/1999/xhtml", false);
        m9168j(m9165g);
        m9146G();
        return m9165g;
    }
}
