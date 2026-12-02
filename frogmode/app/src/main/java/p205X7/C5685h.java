package p205X7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import p003A2.C0070g0;
import p169T7.AbstractC4587d;
import p178U7.AbstractC4814i;
import p178U7.C4806a;
import p178U7.C4812g;
import p187V7.C5049a;
import p187V7.C5051c;
import p187V7.C5060l;
import p188W.AbstractC5147m;
import p304j$.util.Collection;

/* renamed from: X7.h */
/* loaded from: classes3.dex */
public final class C5685h extends AbstractC5693p {

    /* renamed from: a */
    public final /* synthetic */ int f22593a;

    /* renamed from: b */
    public final String f22594b;

    public /* synthetic */ C5685h(int i8, String str, boolean z8) {
        this.f22593a = i8;
        this.f22594b = str;
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: c */
    public int mo9469c() {
        switch (this.f22593a) {
            case 0:
                return 2;
            case 1:
                return 6;
            case 2:
                return 8;
            case 3:
            case 4:
            case 6:
            default:
                return super.mo9469c();
            case 5:
                return 10;
            case 7:
                return 10;
            case 8:
                return 2;
            case 9:
                return 1;
        }
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: d */
    public final boolean mo9474d(C5060l c5060l, C5060l c5060l2) {
        switch (this.f22593a) {
            case 0:
                return c5060l2.m8297t(this.f22594b);
            case 1:
                C5051c mo8268j = c5060l2.mo8268j();
                mo8268j.getClass();
                ArrayList arrayList = new ArrayList(mo8268j.f20461m);
                for (int i8 = 0; i8 < mo8268j.f20461m; i8++) {
                    String str = mo8268j.f20462n[i8];
                    if (!C5051c.m8224q(str)) {
                        arrayList.add(new C5049a(str, (String) mo8268j.f20463o[i8], mo8268j));
                    }
                }
                Iterator it = Collections.unmodifiableList(arrayList).iterator();
                while (it.hasNext()) {
                    if (C4806a.m7960c(((C5049a) it.next()).f20454m).startsWith(this.f22594b)) {
                        return true;
                    }
                }
                return false;
            case 2:
                C5051c c5051c = c5060l2.f20480r;
                if (c5051c == null) {
                    return false;
                }
                String m8229k = c5051c.m8229k("class");
                int length = m8229k.length();
                String str2 = this.f22594b;
                int length2 = str2.length();
                if (length == 0 || length < length2) {
                    return false;
                }
                if (length == length2) {
                    return str2.equalsIgnoreCase(m8229k);
                }
                boolean z8 = false;
                int i9 = 0;
                for (int i10 = 0; i10 < length; i10++) {
                    if (Character.isWhitespace(m8229k.charAt(i10))) {
                        if (!z8) {
                            continue;
                        } else {
                            if (i10 - i9 == length2 && m8229k.regionMatches(true, i9, str2, 0, length2)) {
                                return true;
                            }
                            z8 = false;
                        }
                    } else if (!z8) {
                        i9 = i10;
                        z8 = true;
                    }
                }
                if (z8 && length - i9 == length2) {
                    return m8229k.regionMatches(true, i9, str2, 0, length2);
                }
                return false;
            case 3:
                c5060l2.getClass();
                StringBuilder m7970c = AbstractC4814i.m7970c();
                c5060l2.m8293P(new C0070g0(5, m7970c));
                return C4806a.m7960c(AbstractC4814i.m7980m(m7970c)).contains(this.f22594b);
            case 4:
                return C4806a.m7960c(c5060l2.m8266b0()).contains(this.f22594b);
            case 5:
                return C4806a.m7960c(c5060l2.m8267c0()).contains(this.f22594b);
            case 6:
                return ((String) Collection.EL.stream(c5060l2.f20479q).map(new C4812g(2)).collect(AbstractC4814i.m7979l(""))).contains(this.f22594b);
            case 7:
                return ((String) c5060l2.m8301z().map(new C4812g(2)).collect(AbstractC4814i.m7979l(""))).contains(this.f22594b);
            case 8:
                C5051c c5051c2 = c5060l2.f20480r;
                return this.f22594b.equals(c5051c2 != null ? c5051c2.m8229k("id") : "");
            case 9:
                return c5060l2.m8298v(this.f22594b);
            case 10:
                return c5060l2.f20478p.m9054i().endsWith(this.f22594b);
            default:
                return c5060l2.f20478p.m9054i().startsWith(this.f22594b);
        }
    }

    public final String toString() {
        switch (this.f22593a) {
            case 0:
                return AbstractC5147m.m8448s(new StringBuilder("["), this.f22594b, "]");
            case 1:
                return AbstractC5147m.m8448s(new StringBuilder("[^"), this.f22594b, "]");
            case 2:
                return "." + this.f22594b;
            case 3:
                return AbstractC5147m.m8448s(new StringBuilder(":containsData("), this.f22594b, ")");
            case 4:
                return AbstractC5147m.m8448s(new StringBuilder(":containsOwn("), this.f22594b, ")");
            case 5:
                return AbstractC5147m.m8448s(new StringBuilder(":contains("), this.f22594b, ")");
            case 6:
                return AbstractC5147m.m8448s(new StringBuilder(":containsWholeOwnText("), this.f22594b, ")");
            case 7:
                return AbstractC5147m.m8448s(new StringBuilder(":containsWholeText("), this.f22594b, ")");
            case 8:
                return "#" + this.f22594b;
            case 9:
                return this.f22594b;
            case 10:
                return "*|" + this.f22594b;
            default:
                return AbstractC5147m.m8448s(new StringBuilder(), this.f22594b, "|*");
        }
    }

    public C5685h(String str, int i8) {
        this.f22593a = i8;
        switch (i8) {
            case 3:
                this.f22594b = C4806a.m7960c(str);
                break;
            case 4:
                StringBuilder m7970c = AbstractC4814i.m7970c();
                AbstractC4814i.m7969b(str, m7970c, false);
                this.f22594b = C4806a.m7960c(AbstractC4814i.m7980m(m7970c));
                break;
            case 5:
                StringBuilder m7970c2 = AbstractC4814i.m7970c();
                AbstractC4814i.m7969b(str, m7970c2, false);
                this.f22594b = C4806a.m7960c(AbstractC4814i.m7980m(m7970c2));
                break;
            default:
                AbstractC4587d.m7631I(str);
                this.f22594b = C4806a.m7960c(str);
                break;
        }
    }
}
