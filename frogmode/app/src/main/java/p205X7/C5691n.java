package p205X7;

import java.util.ArrayList;
import p187V7.AbstractC5065q;
import p187V7.C5056h;
import p187V7.C5060l;

/* renamed from: X7.n */
/* loaded from: classes3.dex */
public class C5691n extends AbstractC5693p {

    /* renamed from: a */
    public final int f22602a;

    /* renamed from: b */
    public final int f22603b;

    /* renamed from: c */
    public final /* synthetic */ int f22604c;

    public C5691n(int i8, int i9, int i10) {
        this.f22604c = i10;
        this.f22602a = i8;
        this.f22603b = i9;
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: d */
    public final boolean mo9474d(C5060l c5060l, C5060l c5060l2) {
        int m8261W;
        C5060l c5060l3 = c5060l2.f20497m;
        if (c5060l3 == null || (c5060l3 instanceof C5056h)) {
            return false;
        }
        switch (this.f22604c) {
            case 0:
                m8261W = c5060l2.m8261W() + 1;
                break;
            case 1:
                C5060l c5060l4 = c5060l2.f20497m;
                if (c5060l4 != null) {
                    m8261W = (c5060l4.f20479q.size() != 0 ? c5060l4.m8260U().size() : 0) - c5060l2.m8261W();
                    break;
                }
                break;
            case 2:
                m8261W = 0;
                if (c5060l2.f20497m != null) {
                    for (C5060l c5060l5 = c5060l2; c5060l5 != null; c5060l5 = c5060l5.m8299w()) {
                        if (c5060l5.f20478p.f22193o.equals(c5060l2.f20478p.f22193o)) {
                            m8261W++;
                        }
                    }
                    break;
                }
                break;
            default:
                C5060l c5060l6 = c5060l2.f20497m;
                m8261W = 0;
                if (c5060l6 != null) {
                    int size = c5060l6.f20479q.size();
                    int i8 = 0;
                    while (m8261W < size) {
                        AbstractC5065q abstractC5065q = (AbstractC5065q) ((ArrayList) c5060l6.mo8273q()).get(m8261W);
                        if (abstractC5065q.mo8255B().equals(c5060l2.f20478p.f22193o)) {
                            i8++;
                        }
                        if (abstractC5065q == c5060l2) {
                            m8261W = i8;
                            break;
                        } else {
                            m8261W++;
                        }
                    }
                    m8261W = i8;
                }
                break;
        }
        int i9 = this.f22603b;
        int i10 = this.f22602a;
        if (i10 == 0) {
            return m8261W == i9;
        }
        int i11 = m8261W - i9;
        return i11 * i10 >= 0 && i11 % i10 == 0;
    }

    public String toString() {
        String str;
        int i8 = this.f22603b;
        int i9 = this.f22602a;
        String str2 = i9 == 0 ? ":%s(%3$d)" : i8 == 0 ? ":%s(%2$dn)" : ":%s(%2$dn%3$+d)";
        switch (this.f22604c) {
            case 0:
                str = "nth-child";
                break;
            case 1:
                str = "nth-last-child";
                break;
            case 2:
                str = "nth-last-of-type";
                break;
            default:
                str = "nth-of-type";
                break;
        }
        return String.format(str2, str, Integer.valueOf(i9), Integer.valueOf(i8));
    }
}
