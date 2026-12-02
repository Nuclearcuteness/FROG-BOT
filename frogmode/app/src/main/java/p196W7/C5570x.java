package p196W7;

import java.util.ArrayList;
import java.util.Iterator;
import org.chromium.net.UrlRequest;
import p159S4.AbstractC4069E1;
import p169T7.AbstractC4587d;
import p178U7.AbstractC4814i;
import p187V7.AbstractC5065q;
import p187V7.C5049a;
import p187V7.C5050b;
import p187V7.C5051c;
import p187V7.C5060l;
import p407v.AbstractC11375i;
import p442z0.AbstractC12295c;

/* renamed from: W7.x */
/* loaded from: classes3.dex */
public enum C5570x extends EnumC5462B {
    public C5570x() {
        super("InBody", 6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(17:80|(2:81|(2:83|(1:86)(1:85))(2:183|184))|87|88|(14:89|(1:91)(1:182)|(0)(1:(2:96|(3:145|(2:147|148)(2:150|(2:175|176)(8:152|(1:154)(1:174)|155|(1:157)(1:173)|158|(4:160|(2:161|(2:163|(1:166)(1:165))(2:169|170))|167|168)|171|172))|149)(2:100|101))(1:177))|103|(5:105|(1:107)(1:127)|108|(4:111|(5:120|121|(1:123)|124|125)(5:113|114|(1:116)|117|118)|119|109)|126)|128|(2:131|129)|132|133|134|135|136|(2:138|139)(2:141|142)|140)|102|103|(0)|128|(1:129)|132|133|134|135|136|(0)(0)|140) */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x03f7, code lost:
    
        r33.f22289r.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x02cc, code lost:
    
        r16 = r3;
        r17 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0374, code lost:
    
        r33.m9169k(r31);
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03de A[LOOP:6: B:129:0x03d8->B:131:0x03de, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0277 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:580:0x0c35  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0289  */
    @Override // p196W7.EnumC5462B
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo9041d(AbstractC5497T abstractC5497T, C5514b c5514b) {
        char c6;
        C5060l c5060l;
        C5060l c5060l2;
        String[] strArr;
        String str;
        char c8;
        C5060l c5060l3;
        C5060l c5060l4;
        int size;
        Iterator it;
        int lastIndexOf;
        int m18602c = AbstractC11375i.m18602c(abstractC5497T.f22216a);
        if (m18602c == 0) {
            c5514b.m9169k(this);
            return false;
        }
        C5564u c5564u = EnumC5462B.f22167p;
        String[] strArr2 = AbstractC5460A.f22135i;
        String[] strArr3 = AbstractC5460A.f22138l;
        if (m18602c != 1) {
            String[] strArr4 = AbstractC5460A.f22142p;
            if (m18602c == 2) {
                C5488O c5488o = (C5488O) abstractC5497T;
                String m9085l = c5488o.m9085l();
                m9085l.getClass();
                String[] strArr5 = C5514b.f22271z;
                C5544l c5544l = EnumC5462B.f22157E;
                switch (m9085l.hashCode()) {
                    case -1321546630:
                        str = "template";
                        if (m9085l.equals(str)) {
                            c8 = 0;
                            break;
                        }
                        c8 = 65535;
                        break;
                    case 112:
                        if (m9085l.equals("p")) {
                            str = "template";
                            c8 = 1;
                            break;
                        }
                        str = "template";
                        c8 = 65535;
                        break;
                    case 3152:
                        if (m9085l.equals("br")) {
                            str = "template";
                            c8 = 2;
                            break;
                        }
                        str = "template";
                        c8 = 65535;
                        break;
                    case 3200:
                        if (m9085l.equals("dd")) {
                            str = "template";
                            c8 = 3;
                            break;
                        }
                        str = "template";
                        c8 = 65535;
                        break;
                    case 3216:
                        if (m9085l.equals("dt")) {
                            str = "template";
                            c8 = 4;
                            break;
                        }
                        str = "template";
                        c8 = 65535;
                        break;
                    case 3273:
                        if (m9085l.equals("h1")) {
                            str = "template";
                            c8 = 5;
                            break;
                        }
                        str = "template";
                        c8 = 65535;
                        break;
                    case 3274:
                        if (m9085l.equals("h2")) {
                            str = "template";
                            c8 = 6;
                            break;
                        }
                        str = "template";
                        c8 = 65535;
                        break;
                    case 3275:
                        if (m9085l.equals("h3")) {
                            str = "template";
                            c8 = 7;
                            break;
                        }
                        str = "template";
                        c8 = 65535;
                        break;
                    case 3276:
                        if (m9085l.equals("h4")) {
                            str = "template";
                            c8 = '\b';
                            break;
                        }
                        str = "template";
                        c8 = 65535;
                        break;
                    case 3277:
                        if (m9085l.equals("h5")) {
                            str = "template";
                            c8 = '\t';
                            break;
                        }
                        str = "template";
                        c8 = 65535;
                        break;
                    case 3278:
                        if (m9085l.equals("h6")) {
                            str = "template";
                            c8 = '\n';
                            break;
                        }
                        str = "template";
                        c8 = 65535;
                        break;
                    case 3453:
                        if (m9085l.equals("li")) {
                            str = "template";
                            c8 = 11;
                            break;
                        }
                        str = "template";
                        c8 = 65535;
                        break;
                    case 3029410:
                        if (m9085l.equals("body")) {
                            str = "template";
                            c8 = '\f';
                            break;
                        }
                        str = "template";
                        c8 = 65535;
                        break;
                    case 3148996:
                        if (m9085l.equals("form")) {
                            str = "template";
                            c8 = '\r';
                            break;
                        }
                        str = "template";
                        c8 = 65535;
                        break;
                    case 3213227:
                        if (m9085l.equals("html")) {
                            str = "template";
                            c8 = 14;
                            break;
                        }
                        str = "template";
                        c8 = 65535;
                        break;
                    case 3536714:
                        if (m9085l.equals("span")) {
                            str = "template";
                            c8 = 15;
                            break;
                        }
                        str = "template";
                        c8 = 65535;
                        break;
                    case 1869063452:
                        if (m9085l.equals("sarcasm")) {
                            str = "template";
                            c8 = 16;
                            break;
                        }
                        str = "template";
                        c8 = 65535;
                        break;
                    default:
                        str = "template";
                        c8 = 65535;
                        break;
                }
                switch (c8) {
                    case 0:
                        c5564u.mo9041d(abstractC5497T, c5514b);
                        return true;
                    case 1:
                        if (!c5514b.m9174p(m9085l)) {
                            c5514b.m9169k(this);
                            c5514b.m9151L(m9085l);
                            return c5514b.m9149J(c5488o);
                        }
                        c5514b.m9171m(m9085l);
                        if (!c5514b.m9167i(m9085l)) {
                            c5514b.m9169k(this);
                        }
                        c5514b.m9147H(m9085l);
                        return true;
                    case 2:
                        c5514b.m9169k(this);
                        c5514b.m9151L("br");
                        return false;
                    case 3:
                    case 4:
                        if (!c5514b.m9175q(m9085l)) {
                            c5514b.m9169k(this);
                            return false;
                        }
                        c5514b.m9171m(m9085l);
                        if (!c5514b.m9167i(m9085l)) {
                            c5514b.m9169k(this);
                        }
                        c5514b.m9147H(m9085l);
                        return true;
                    case 5:
                    case 6:
                    case 7:
                    case '\b':
                    case '\t':
                    case '\n':
                        if (!c5514b.m9177s(strArr2, strArr5, null)) {
                            c5514b.m9169k(this);
                            return false;
                        }
                        c5514b.m9171m(m9085l);
                        if (!c5514b.m9167i(m9085l)) {
                            c5514b.m9169k(this);
                        }
                        for (int size2 = c5514b.f22276e.size() - 1; size2 >= 0; size2--) {
                            C5060l m9146G = c5514b.m9146G();
                            if (AbstractC4814i.m7972e(m9146G.f20478p.f22193o, strArr2) && "http://www.w3.org/1999/xhtml".equals(m9146G.f20478p.f22191m)) {
                                break;
                            }
                        }
                        break;
                    case 11:
                        String[] strArr6 = C5514b.f22260C;
                        String[] strArr7 = c5514b.f22296y;
                        strArr7[0] = m9085l;
                        if (!c5514b.m9177s(strArr7, strArr5, strArr6)) {
                            c5514b.m9169k(this);
                            return false;
                        }
                        c5514b.m9171m(m9085l);
                        if (!c5514b.m9167i(m9085l)) {
                            c5514b.m9169k(this);
                        }
                        c5514b.m9147H(m9085l);
                        return true;
                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                        if (!c5514b.m9175q("body")) {
                            c5514b.m9169k(this);
                            return false;
                        }
                        if (c5514b.m9145F(strArr4)) {
                            c5514b.m9169k(this);
                        }
                        c5514b.m9173o("body");
                        c5514b.f22283l = c5544l;
                        return true;
                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                        if (c5514b.m9144D(str)) {
                            if (!c5514b.m9175q(m9085l)) {
                                c5514b.m9169k(this);
                                return false;
                            }
                            c5514b.m9172n(false);
                            if (!c5514b.m9167i(m9085l)) {
                                c5514b.m9169k(this);
                            }
                            c5514b.m9147H(m9085l);
                            return true;
                        }
                        C5060l c5060l5 = c5514b.f22287p;
                        c5514b.f22287p = null;
                        if (c5060l5 == null || !c5514b.m9175q(m9085l)) {
                            c5514b.m9169k(this);
                            return false;
                        }
                        c5514b.m9172n(false);
                        if (!c5514b.m9167i(m9085l)) {
                            c5514b.m9169k(this);
                        }
                        c5514b.m9155P(c5060l5);
                        return true;
                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                        if (!c5514b.m9144D("body")) {
                            c5514b.m9169k(this);
                            return false;
                        }
                        if (c5514b.m9145F(strArr4)) {
                            c5514b.m9169k(this);
                        }
                        c5514b.f22283l = c5544l;
                        return c5514b.m9149J(abstractC5497T);
                    case AbstractC12295c.f51960e /* 15 */:
                    case 16:
                        return m9190e(abstractC5497T, c5514b);
                    default:
                        if (AbstractC4814i.m7972e(m9085l, AbstractC5460A.f22143q)) {
                            String str2 = c5488o.f22209e;
                            if (c5514b.m9166h().f20478p.f22193o.equals(str2)) {
                                if (!C5514b.m9141E(c5514b.f22289r, c5514b.m9166h())) {
                                    c5514b.m9146G();
                                    return true;
                                }
                            }
                            int i8 = 0;
                            while (true) {
                                if (i8 < 8) {
                                    int i9 = i8 + 1;
                                    for (int size3 = c5514b.f22289r.size() - 1; size3 >= 0; size3--) {
                                        c5060l3 = (C5060l) c5514b.f22289r.get(size3);
                                        if (c5060l3 == null) {
                                            c5060l3 = null;
                                            if (c5060l3 == null) {
                                                return m9190e(abstractC5497T, c5514b);
                                            }
                                            if (C5514b.m9141E(c5514b.f22276e, c5060l3)) {
                                                C5472G c5472g = c5060l3.f20478p;
                                                if (!c5514b.m9175q(c5472g.f22193o)) {
                                                    c5514b.m9169k(this);
                                                    return false;
                                                }
                                                if (c5514b.m9166h() != c5060l3) {
                                                    c5514b.m9169k(this);
                                                }
                                                ArrayList arrayList = c5514b.f22276e;
                                                int lastIndexOf2 = arrayList.lastIndexOf(c5060l3);
                                                if (lastIndexOf2 != -1) {
                                                    for (int i10 = lastIndexOf2 + 1; i10 < arrayList.size(); i10++) {
                                                        c5060l4 = (C5060l) arrayList.get(i10);
                                                        if (C5514b.m9140C(c5060l4)) {
                                                            if (c5060l4 != null) {
                                                                while (c5514b.m9166h() != c5060l3) {
                                                                    c5514b.m9146G();
                                                                }
                                                                c5514b.m9146G();
                                                                c5514b.m9154O(c5060l3);
                                                            } else {
                                                                C5060l m9159a = c5514b.m9159a(c5060l3);
                                                                if (m9159a == null) {
                                                                    c5514b.m9169k(this);
                                                                } else {
                                                                    int i11 = 0;
                                                                    while (true) {
                                                                        if (i11 >= c5514b.f22289r.size()) {
                                                                            i11 = -1;
                                                                        } else if (c5060l3 != c5514b.f22289r.get(i11)) {
                                                                            i11++;
                                                                        }
                                                                    }
                                                                    C5060l c5060l6 = c5060l4;
                                                                    AbstractC5065q abstractC5065q = c5060l6;
                                                                    int i12 = 0;
                                                                    while (true) {
                                                                        i12++;
                                                                        c5060l6 = !C5514b.m9141E(c5514b.f22276e, c5060l6) ? c5060l6.f20497m : c5514b.m9159a(c5060l6);
                                                                        if (c5060l6 != null && !c5060l6.m8298v("body")) {
                                                                            if (c5060l6 != c5060l3) {
                                                                                if (i12 > 3 && C5514b.m9141E(c5514b.f22289r, c5060l6)) {
                                                                                    c5514b.m9154O(c5060l6);
                                                                                } else if (!C5514b.m9141E(c5514b.f22289r, c5060l6)) {
                                                                                    c5514b.m9155P(c5060l6);
                                                                                } else if (C5514b.m9141E(c5514b.f22276e, c5060l6)) {
                                                                                    String str3 = str2;
                                                                                    int i13 = i9;
                                                                                    C5060l c5060l7 = new C5060l(c5514b.f22280i.m9076s(c5060l6.mo8242y(), c5060l6.f20478p.f22193o, "http://www.w3.org/1999/xhtml", true), c5514b.f22277f, null);
                                                                                    ArrayList arrayList2 = c5514b.f22289r;
                                                                                    int lastIndexOf3 = arrayList2.lastIndexOf(c5060l6);
                                                                                    AbstractC4587d.m7625C(lastIndexOf3 != -1);
                                                                                    arrayList2.set(lastIndexOf3, c5060l7);
                                                                                    ArrayList arrayList3 = c5514b.f22276e;
                                                                                    int lastIndexOf4 = arrayList3.lastIndexOf(c5060l6);
                                                                                    AbstractC4587d.m7625C(lastIndexOf4 != -1);
                                                                                    arrayList3.set(lastIndexOf4, c5060l7);
                                                                                    if (abstractC5065q == c5060l4) {
                                                                                        int i14 = 0;
                                                                                        while (true) {
                                                                                            if (i14 >= c5514b.f22289r.size()) {
                                                                                                i14 = -1;
                                                                                            } else if (c5060l7 != c5514b.f22289r.get(i14)) {
                                                                                                i14++;
                                                                                            }
                                                                                        }
                                                                                        i11 = i14 + 1;
                                                                                    }
                                                                                    c5060l7.m8257Q(abstractC5065q);
                                                                                    c5060l6 = c5060l7;
                                                                                    abstractC5065q = c5060l6;
                                                                                    str2 = str3;
                                                                                    i9 = i13;
                                                                                    i12 = i12;
                                                                                } else {
                                                                                    c5514b.m9169k(this);
                                                                                    c5514b.m9154O(c5060l6);
                                                                                }
                                                                            }
                                                                        }
                                                                        m9159a.m8257Q(abstractC5065q);
                                                                        C5060l c5060l8 = new C5060l(c5472g, c5514b.f22277f, null);
                                                                        C5051c mo8268j = c5060l8.mo8268j();
                                                                        C5051c mo8268j2 = c5060l3.mo8268j();
                                                                        mo8268j.getClass();
                                                                        size = mo8268j2.size();
                                                                        if (size != 0) {
                                                                            mo8268j.m8226b(mo8268j.f20461m + size);
                                                                            boolean z8 = mo8268j.f20461m != 0;
                                                                            C5050b c5050b = new C5050b(mo8268j2);
                                                                            while (c5050b.hasNext()) {
                                                                                C5049a c5049a = (C5049a) c5050b.next();
                                                                                if (z8) {
                                                                                    String str4 = c5049a.f20455n;
                                                                                    mo8268j.m8235s(c5049a.f20454m, str4 != null ? str4 : "");
                                                                                    c5049a.f20456o = mo8268j;
                                                                                } else {
                                                                                    String str5 = c5049a.f20455n;
                                                                                    mo8268j.m8225a(c5049a.f20454m, str5 != null ? str5 : "");
                                                                                }
                                                                            }
                                                                        }
                                                                        it = c5060l4.m8295m().iterator();
                                                                        while (it.hasNext()) {
                                                                            c5060l8.m8257Q((AbstractC5065q) it.next());
                                                                        }
                                                                        c5060l4.m8257Q(c5060l8);
                                                                        c5514b.m9154O(c5060l3);
                                                                        c5514b.m9160b(c5060l8);
                                                                        c5514b.f22289r.add(i11, c5060l8);
                                                                        c5514b.m9155P(c5060l3);
                                                                        lastIndexOf = c5514b.f22276e.lastIndexOf(c5060l4);
                                                                        if (lastIndexOf != -1) {
                                                                            c5514b.m9170l("Did not find element on stack to insert after", null);
                                                                            c5514b.f22276e.add(c5060l8);
                                                                        } else {
                                                                            c5514b.f22276e.add(lastIndexOf + 1, c5060l8);
                                                                        }
                                                                        str2 = r16;
                                                                        i8 = r17;
                                                                    }
                                                                    String str6 = str2;
                                                                    int i15 = i9;
                                                                    m9159a.m8257Q(abstractC5065q);
                                                                    C5060l c5060l82 = new C5060l(c5472g, c5514b.f22277f, null);
                                                                    C5051c mo8268j3 = c5060l82.mo8268j();
                                                                    C5051c mo8268j22 = c5060l3.mo8268j();
                                                                    mo8268j3.getClass();
                                                                    size = mo8268j22.size();
                                                                    if (size != 0) {
                                                                    }
                                                                    it = c5060l4.m8295m().iterator();
                                                                    while (it.hasNext()) {
                                                                    }
                                                                    c5060l4.m8257Q(c5060l82);
                                                                    c5514b.m9154O(c5060l3);
                                                                    c5514b.m9160b(c5060l82);
                                                                    c5514b.f22289r.add(i11, c5060l82);
                                                                    c5514b.m9155P(c5060l3);
                                                                    lastIndexOf = c5514b.f22276e.lastIndexOf(c5060l4);
                                                                    if (lastIndexOf != -1) {
                                                                    }
                                                                    str2 = str6;
                                                                    i8 = i15;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                c5060l4 = null;
                                                if (c5060l4 != null) {
                                                }
                                            } else {
                                                c5514b.m9169k(this);
                                                c5514b.m9154O(c5060l3);
                                            }
                                        } else if (c5060l3.f20478p.f22193o.equals(str2)) {
                                            if (c5060l3 == null) {
                                            }
                                        }
                                    }
                                    c5060l3 = null;
                                    if (c5060l3 == null) {
                                    }
                                }
                            }
                            return true;
                        }
                        if (AbstractC4814i.m7972e(m9085l, AbstractC5460A.f22141o)) {
                            if (!c5514b.m9175q(m9085l)) {
                                c5514b.m9169k(this);
                                return false;
                            }
                            c5514b.m9172n(false);
                            if (!c5514b.m9167i(m9085l)) {
                                c5514b.m9169k(this);
                            }
                            c5514b.m9147H(m9085l);
                            return true;
                        }
                        if (!AbstractC4814i.m7972e(m9085l, strArr3)) {
                            return m9190e(abstractC5497T, c5514b);
                        }
                        if (!c5514b.m9175q("name")) {
                            if (!c5514b.m9175q(m9085l)) {
                                c5514b.m9169k(this);
                                return false;
                            }
                            c5514b.m9172n(false);
                            if (!c5514b.m9167i(m9085l)) {
                                c5514b.m9169k(this);
                            }
                            c5514b.m9147H(m9085l);
                            c5514b.m9161c();
                            return true;
                        }
                        break;
                }
            } else {
                if (m18602c == 3) {
                    c5514b.m9182x((C5482L) abstractC5497T);
                    return true;
                }
                if (m18602c == 4) {
                    C5480K c5480k = (C5480K) abstractC5497T;
                    if (c5514b.f22293v && EnumC5462B.m9038a(c5480k)) {
                        c5514b.m9153N();
                        c5514b.m9180v(c5480k, false);
                        return true;
                    }
                    c5514b.m9153N();
                    c5514b.m9180v(c5480k, false);
                    c5514b.f22293v = false;
                    return true;
                }
                if (m18602c != 6) {
                    throw new IllegalStateException("Unexpected state: ".concat(AbstractC4069E1.m7214A(abstractC5497T.f22216a)));
                }
                if (c5514b.f22290s.size() > 0) {
                    return EnumC5462B.f22156D.mo9041d(abstractC5497T, c5514b);
                }
                if (c5514b.m9145F(strArr4)) {
                    c5514b.m9169k(this);
                    return true;
                }
            }
        } else {
            C5490P c5490p = (C5490P) abstractC5497T;
            String m9085l2 = c5490p.m9085l();
            m9085l2.getClass();
            String[] strArr8 = AbstractC5460A.f22136j;
            C5574z c5574z = EnumC5462B.f22172u;
            switch (m9085l2.hashCode()) {
                case -1644953643:
                    if (m9085l2.equals("frameset")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1377687758:
                    if (m9085l2.equals("button")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1191214428:
                    if (m9085l2.equals("iframe")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1134665583:
                    if (m9085l2.equals("keygen")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1010136971:
                    if (m9085l2.equals("option")) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1003243718:
                    if (m9085l2.equals("textarea")) {
                        c6 = 5;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -906021636:
                    if (m9085l2.equals("select")) {
                        c6 = 6;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -891985998:
                    if (m9085l2.equals("strike")) {
                        c6 = 7;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -891980137:
                    if (m9085l2.equals("strong")) {
                        c6 = '\b';
                        break;
                    }
                    c6 = 65535;
                    break;
                case -80773204:
                    if (m9085l2.equals("optgroup")) {
                        c6 = '\t';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 97:
                    if (m9085l2.equals("a")) {
                        c6 = '\n';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 98:
                    if (m9085l2.equals("b")) {
                        c6 = 11;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 105:
                    if (m9085l2.equals("i")) {
                        c6 = '\f';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 115:
                    if (m9085l2.equals("s")) {
                        c6 = '\r';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 117:
                    if (m9085l2.equals("u")) {
                        c6 = 14;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3152:
                    if (m9085l2.equals("br")) {
                        c6 = 15;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3200:
                    if (m9085l2.equals("dd")) {
                        c6 = 16;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3216:
                    if (m9085l2.equals("dt")) {
                        c6 = 17;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3240:
                    if (m9085l2.equals("em")) {
                        c6 = 18;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3273:
                    if (m9085l2.equals("h1")) {
                        c6 = 19;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3274:
                    if (m9085l2.equals("h2")) {
                        c6 = 20;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3275:
                    if (m9085l2.equals("h3")) {
                        c6 = 21;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3276:
                    if (m9085l2.equals("h4")) {
                        c6 = 22;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3277:
                    if (m9085l2.equals("h5")) {
                        c6 = 23;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3278:
                    if (m9085l2.equals("h6")) {
                        c6 = 24;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3338:
                    if (m9085l2.equals("hr")) {
                        c6 = 25;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3453:
                    if (m9085l2.equals("li")) {
                        c6 = 26;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3632:
                    if (m9085l2.equals("rb")) {
                        c6 = 27;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3646:
                    if (m9085l2.equals("rp")) {
                        c6 = 28;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3650:
                    if (m9085l2.equals("rt")) {
                        c6 = 29;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3712:
                    if (m9085l2.equals("tt")) {
                        c6 = 30;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 97536:
                    if (m9085l2.equals("big")) {
                        c6 = 31;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 104387:
                    if (m9085l2.equals("img")) {
                        c6 = ' ';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 111267:
                    if (m9085l2.equals("pre")) {
                        c6 = '!';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 113249:
                    if (m9085l2.equals("rtc")) {
                        c6 = '\"';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 114276:
                    if (m9085l2.equals("svg")) {
                        c6 = '#';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 117511:
                    if (m9085l2.equals("wbr")) {
                        c6 = '$';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 118811:
                    if (m9085l2.equals("xmp")) {
                        c6 = '%';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3002509:
                    if (m9085l2.equals("area")) {
                        c6 = '&';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3029410:
                    if (m9085l2.equals("body")) {
                        c6 = '\'';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3059181:
                    if (m9085l2.equals("code")) {
                        c6 = '(';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3148879:
                    if (m9085l2.equals("font")) {
                        c6 = ')';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3148996:
                    if (m9085l2.equals("form")) {
                        c6 = '*';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3213227:
                    if (m9085l2.equals("html")) {
                        c6 = '+';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3344136:
                    if (m9085l2.equals("math")) {
                        c6 = ',';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3386833:
                    if (m9085l2.equals("nobr")) {
                        c6 = '-';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3536714:
                    if (m9085l2.equals("span")) {
                        c6 = '.';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 96620249:
                    if (m9085l2.equals("embed")) {
                        c6 = '/';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 100313435:
                    if (m9085l2.equals("image")) {
                        c6 = '0';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 100358090:
                    if (m9085l2.equals("input")) {
                        c6 = '1';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 109548807:
                    if (m9085l2.equals("small")) {
                        c6 = '2';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 110115790:
                    if (m9085l2.equals("table")) {
                        c6 = '3';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 181975684:
                    if (m9085l2.equals("listing")) {
                        c6 = '4';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1973234167:
                    if (m9085l2.equals("plaintext")) {
                        c6 = '5';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2115613112:
                    if (m9085l2.equals("noembed")) {
                        c6 = '6';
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
                    c5514b.m9169k(this);
                    ArrayList arrayList4 = c5514b.f22276e;
                    if (arrayList4.size() < 2) {
                        return false;
                    }
                    if ((arrayList4.size() > 2 && !((C5060l) arrayList4.get(1)).m8298v("body")) || !c5514b.f22293v) {
                        return false;
                    }
                    C5060l c5060l9 = (C5060l) arrayList4.get(1);
                    if (c5060l9.f20497m != null) {
                        c5060l9.m8286H();
                    }
                    while (arrayList4.size() > 1) {
                        arrayList4.remove(arrayList4.size() - 1);
                    }
                    c5514b.m9183y(c5490p);
                    c5514b.f22283l = EnumC5462B.f22158F;
                    return true;
                case 1:
                    if (c5514b.m9174p("button")) {
                        c5514b.m9169k(this);
                        c5514b.m9150K("button");
                        c5514b.m9149J(c5490p);
                        return true;
                    }
                    c5514b.m9153N();
                    c5514b.m9183y(c5490p);
                    c5514b.f22293v = false;
                    return true;
                case 2:
                    c5514b.f22293v = false;
                    EnumC5462B.m9039b(c5490p, c5514b, c5514b.m9158S(c5490p).m9057l());
                    return true;
                case 3:
                case AbstractC12295c.f51960e /* 15 */:
                case ' ':
                case '$':
                case '&':
                case '/':
                    c5514b.m9153N();
                    c5514b.m9184z(c5490p);
                    c5514b.f22293v = false;
                    return true;
                case 4:
                case '\t':
                    if (c5514b.m9167i("option")) {
                        c5514b.m9150K("option");
                    }
                    c5514b.m9153N();
                    c5514b.m9183y(c5490p);
                    return true;
                case 5:
                    c5514b.f22293v = false;
                    EnumC5462B.m9039b(c5490p, c5514b, c5514b.m9158S(c5490p).m9057l());
                    return true;
                case 6:
                    c5514b.m9153N();
                    c5514b.m9183y(c5490p);
                    c5514b.f22293v = false;
                    if (c5490p.f22210f) {
                        return true;
                    }
                    EnumC5462B enumC5462B = c5514b.f22283l;
                    if (enumC5462B.equals(c5574z) || enumC5462B.equals(EnumC5462B.f22174w) || enumC5462B.equals(EnumC5462B.f22176y) || enumC5462B.equals(EnumC5462B.f22177z) || enumC5462B.equals(EnumC5462B.f22153A)) {
                        c5514b.f22283l = EnumC5462B.f22155C;
                        return true;
                    }
                    c5514b.f22283l = EnumC5462B.f22154B;
                    return true;
                case 7:
                case '\b':
                case 11:
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                case 18:
                case 30:
                case 31:
                case '(':
                case ')':
                case '2':
                    c5514b.m9153N();
                    C5060l m9183y = c5514b.m9183y(c5490p);
                    c5514b.m9160b(m9183y);
                    c5514b.f22289r.add(m9183y);
                    return true;
                case '\n':
                    int size4 = c5514b.f22289r.size();
                    do {
                        size4--;
                        if (size4 < 0 || (c5060l2 = (C5060l) c5514b.f22289r.get(size4)) == null) {
                            c5060l = null;
                        }
                        if (c5060l != null) {
                            c5514b.m9169k(this);
                            c5514b.m9150K("a");
                            C5060l m9173o = c5514b.m9173o("a");
                            if (m9173o != null) {
                                c5514b.m9154O(m9173o);
                                c5514b.m9155P(m9173o);
                            }
                        }
                        c5514b.m9153N();
                        C5060l m9183y2 = c5514b.m9183y(c5490p);
                        c5514b.m9160b(m9183y2);
                        c5514b.f22289r.add(m9183y2);
                        return true;
                    } while (!c5060l2.m8298v("a"));
                    c5060l = c5060l2;
                    if (c5060l != null) {
                    }
                    c5514b.m9153N();
                    C5060l m9183y22 = c5514b.m9183y(c5490p);
                    c5514b.m9160b(m9183y22);
                    c5514b.f22289r.add(m9183y22);
                    return true;
                case 16:
                case 17:
                    c5514b.f22293v = false;
                    ArrayList arrayList5 = c5514b.f22276e;
                    int size5 = arrayList5.size();
                    int i16 = size5 - 1;
                    int i17 = i16 >= 24 ? size5 - 25 : 0;
                    while (true) {
                        if (i16 >= i17) {
                            C5060l c5060l10 = (C5060l) arrayList5.get(i16);
                            boolean m7972e = AbstractC4814i.m7972e(c5060l10.f20478p.f22193o, AbstractC5460A.f22137k);
                            C5472G c5472g2 = c5060l10.f20478p;
                            if (m7972e) {
                                c5514b.m9150K(c5472g2.f22193o);
                            } else if (!C5514b.m9140C(c5060l10) || AbstractC4814i.m7972e(c5472g2.f22193o, strArr8)) {
                                i16--;
                            }
                        }
                    }
                    if (c5514b.m9174p("p")) {
                        c5514b.m9150K("p");
                    }
                    c5514b.m9183y(c5490p);
                    return true;
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    if (c5514b.m9174p("p")) {
                        c5514b.m9150K("p");
                    }
                    if (AbstractC4814i.m7972e(c5514b.m9166h().f20478p.f22193o, strArr2)) {
                        c5514b.m9169k(this);
                        c5514b.m9146G();
                    }
                    c5514b.m9183y(c5490p);
                    return true;
                case 25:
                    if (c5514b.m9174p("p")) {
                        c5514b.m9150K("p");
                    }
                    c5514b.m9184z(c5490p);
                    c5514b.f22293v = false;
                    return true;
                case 26:
                    c5514b.f22293v = false;
                    ArrayList arrayList6 = c5514b.f22276e;
                    int size6 = arrayList6.size() - 1;
                    while (true) {
                        if (size6 > 0) {
                            C5060l c5060l11 = (C5060l) arrayList6.get(size6);
                            if (c5060l11.m8298v("li")) {
                                c5514b.m9150K("li");
                            } else {
                                if (C5514b.m9140C(c5060l11)) {
                                    strArr = strArr8;
                                    if (!AbstractC4814i.m7972e(c5060l11.f20478p.f22193o, strArr)) {
                                    }
                                } else {
                                    strArr = strArr8;
                                }
                                size6--;
                                strArr8 = strArr;
                            }
                        }
                    }
                    if (c5514b.m9174p("p")) {
                        c5514b.m9150K("p");
                    }
                    c5514b.m9183y(c5490p);
                    return true;
                case 27:
                case '\"':
                    if (c5514b.m9175q("ruby")) {
                        c5514b.m9172n(false);
                        if (!c5514b.m9167i("ruby")) {
                            c5514b.m9169k(this);
                        }
                    }
                    c5514b.m9183y(c5490p);
                    return true;
                case 28:
                case 29:
                    if (c5514b.m9175q("ruby")) {
                        c5514b.m9171m("rtc");
                        if (!c5514b.m9167i("rtc") && !c5514b.m9167i("ruby")) {
                            c5514b.m9169k(this);
                        }
                    }
                    c5514b.m9183y(c5490p);
                    return true;
                case '!':
                case '4':
                    if (c5514b.m9174p("p")) {
                        c5514b.m9150K("p");
                    }
                    c5514b.m9183y(c5490p);
                    c5514b.f22273b.m9120F("\n");
                    c5514b.f22293v = false;
                    return true;
                case '#':
                    c5514b.m9153N();
                    c5514b.m9142A(c5490p, "http://www.w3.org/2000/svg");
                    return true;
                case '%':
                    if (c5514b.m9174p("p")) {
                        c5514b.m9150K("p");
                    }
                    c5514b.m9153N();
                    c5514b.f22293v = false;
                    EnumC5462B.m9039b(c5490p, c5514b, c5514b.m9158S(c5490p).m9057l());
                    return true;
                case '\'':
                    c5514b.m9169k(this);
                    ArrayList arrayList7 = c5514b.f22276e;
                    if (arrayList7.size() < 2) {
                        return false;
                    }
                    if ((arrayList7.size() > 2 && !((C5060l) arrayList7.get(1)).m8298v("body")) || c5514b.m9144D("template")) {
                        return false;
                    }
                    c5514b.f22293v = false;
                    C5060l m9173o2 = c5514b.m9173o("body");
                    if (m9173o2 != null) {
                        EnumC5462B.m9040c(c5490p, m9173o2);
                        return true;
                    }
                    break;
                case '*':
                    if (c5514b.f22287p != null && !c5514b.m9144D("template")) {
                        c5514b.m9169k(this);
                        return false;
                    }
                    if (c5514b.m9174p("p")) {
                        c5514b.m9171m("p");
                        if (!"p".equals(c5514b.m9166h().f20478p.f22193o)) {
                            c5514b.m9169k(c5514b.f22283l);
                        }
                        c5514b.m9147H("p");
                    }
                    c5514b.m9143B(c5490p, true, true);
                    return true;
                case '+':
                    c5514b.m9169k(this);
                    if (c5514b.m9144D("template")) {
                        return false;
                    }
                    if (c5514b.f22276e.size() > 0) {
                        EnumC5462B.m9040c(c5490p, (C5060l) c5514b.f22276e.get(0));
                        return true;
                    }
                    break;
                case ',':
                    c5514b.m9153N();
                    c5514b.m9142A(c5490p, "http://www.w3.org/1998/Math/MathML");
                    return true;
                case '-':
                    c5514b.m9153N();
                    if (c5514b.m9175q("nobr")) {
                        c5514b.m9169k(this);
                        c5514b.m9150K("nobr");
                        c5514b.m9153N();
                    }
                    C5060l m9183y3 = c5514b.m9183y(c5490p);
                    c5514b.m9160b(m9183y3);
                    c5514b.f22289r.add(m9183y3);
                    return true;
                case '.':
                    c5514b.m9153N();
                    c5514b.m9183y(c5490p);
                    return true;
                case AbstractC12295c.f51961f /* 48 */:
                    if (c5514b.m9173o("svg") == null) {
                        c5490p.m9083j("img");
                        return c5514b.m9149J(c5490p);
                    }
                    c5514b.m9183y(c5490p);
                    return true;
                case '1':
                    c5514b.m9153N();
                    if (c5514b.m9184z(c5490p).mo8283h("type").equalsIgnoreCase("hidden")) {
                        return true;
                    }
                    c5514b.f22293v = false;
                    return true;
                case '3':
                    if (c5514b.f22275d.f20472x != 2 && c5514b.m9174p("p")) {
                        c5514b.m9150K("p");
                    }
                    c5514b.m9183y(c5490p);
                    c5514b.f22293v = false;
                    c5514b.f22283l = c5574z;
                    return true;
                case '5':
                    if (c5514b.m9174p("p")) {
                        c5514b.m9150K("p");
                    }
                    c5514b.m9183y(c5490p);
                    c5514b.f22274c.m9114o(EnumC5549m1.f22353s);
                    return true;
                case '6':
                    EnumC5462B.m9039b(c5490p, c5514b, c5514b.m9158S(c5490p).m9057l());
                    return true;
                default:
                    C5472G m9158S = c5514b.m9158S(c5490p);
                    EnumC5549m1 m9057l = m9158S.m9057l();
                    if (m9057l != null) {
                        EnumC5462B.m9039b(c5490p, c5514b, m9057l);
                        return true;
                    }
                    if (!m9158S.m9051f()) {
                        c5514b.m9183y(c5490p);
                        return true;
                    }
                    if (AbstractC4814i.m7972e(m9085l2, AbstractC5460A.f22134h)) {
                        if (c5514b.m9174p("p")) {
                            c5514b.m9150K("p");
                        }
                        c5514b.m9183y(c5490p);
                        return true;
                    }
                    if (AbstractC4814i.m7972e(m9085l2, AbstractC5460A.f22133g)) {
                        return c5564u.mo9041d(abstractC5497T, c5514b);
                    }
                    if (AbstractC4814i.m7972e(m9085l2, strArr3)) {
                        c5514b.m9153N();
                        c5514b.m9183y(c5490p);
                        c5514b.f22289r.add(null);
                        c5514b.f22293v = false;
                        return true;
                    }
                    if (AbstractC4814i.m7972e(m9085l2, AbstractC5460A.f22139m)) {
                        c5514b.m9184z(c5490p);
                        return true;
                    }
                    if (AbstractC4814i.m7972e(m9085l2, AbstractC5460A.f22140n)) {
                        c5514b.m9169k(this);
                        return false;
                    }
                    c5514b.m9153N();
                    c5514b.m9183y(c5490p);
                    return true;
            }
        }
        return true;
    }

    /* renamed from: e */
    public final boolean m9190e(AbstractC5497T abstractC5497T, C5514b c5514b) {
        abstractC5497T.getClass();
        String str = ((C5488O) abstractC5497T).f22209e;
        ArrayList arrayList = c5514b.f22276e;
        if (c5514b.m9173o(str) == null) {
            c5514b.m9169k(this);
            return false;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C5060l c5060l = (C5060l) arrayList.get(size);
            if (c5060l.m8298v(str)) {
                c5514b.m9171m(str);
                if (!c5514b.m9167i(str)) {
                    c5514b.m9169k(this);
                }
                c5514b.m9147H(str);
                return true;
            }
            if (C5514b.m9140C(c5060l)) {
                c5514b.m9169k(this);
                return false;
            }
        }
        return true;
    }
}
