package p205X7;

import p169T7.AbstractC4587d;
import p178U7.C4806a;
import p187V7.C5060l;
import p188W.AbstractC5147m;

/* renamed from: X7.i */
/* loaded from: classes3.dex */
public final class C5686i extends AbstractC5693p {

    /* renamed from: a */
    public final String f22595a;

    /* renamed from: b */
    public final String f22596b;

    /* renamed from: c */
    public final /* synthetic */ int f22597c;

    public C5686i(String str, int i8, String str2) {
        this.f22597c = i8;
        AbstractC4587d.m7629G(str);
        this.f22595a = C4806a.m7961d(str);
        if ((str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith("\"") && str2.endsWith("\""))) {
            AbstractC4587d.m7624B("Quoted value must have content", str2.length() > 1);
            str2 = str2.substring(1, str2.length() - 1);
        }
        this.f22596b = C4806a.m7960c(str2);
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: c */
    public final int mo9469c() {
        switch (this.f22597c) {
            case 0:
                return 3;
            case 1:
                return 6;
            case 2:
                return 4;
            case 3:
                return 3;
            default:
                return 4;
        }
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: d */
    public final boolean mo9474d(C5060l c5060l, C5060l c5060l2) {
        switch (this.f22597c) {
            case 0:
                String str = this.f22595a;
                return c5060l2.m8297t(str) && this.f22596b.equalsIgnoreCase(c5060l2.mo8283h(str));
            case 1:
                String str2 = this.f22595a;
                return c5060l2.m8297t(str2) && C4806a.m7960c(c5060l2.mo8283h(str2)).contains(this.f22596b);
            case 2:
                String str3 = this.f22595a;
                return c5060l2.m8297t(str3) && C4806a.m7960c(c5060l2.mo8283h(str3)).endsWith(this.f22596b);
            case 3:
                return !this.f22596b.equalsIgnoreCase(c5060l2.mo8283h(this.f22595a));
            default:
                String str4 = this.f22595a;
                return c5060l2.m8297t(str4) && C4806a.m7960c(c5060l2.mo8283h(str4)).startsWith(this.f22596b);
        }
    }

    public final String toString() {
        switch (this.f22597c) {
            case 0:
                StringBuilder sb = new StringBuilder("[");
                sb.append(this.f22595a);
                sb.append("=");
                return AbstractC5147m.m8448s(sb, this.f22596b, "]");
            case 1:
                StringBuilder sb2 = new StringBuilder("[");
                sb2.append(this.f22595a);
                sb2.append("*=");
                return AbstractC5147m.m8448s(sb2, this.f22596b, "]");
            case 2:
                StringBuilder sb3 = new StringBuilder("[");
                sb3.append(this.f22595a);
                sb3.append("$=");
                return AbstractC5147m.m8448s(sb3, this.f22596b, "]");
            case 3:
                StringBuilder sb4 = new StringBuilder("[");
                sb4.append(this.f22595a);
                sb4.append("!=");
                return AbstractC5147m.m8448s(sb4, this.f22596b, "]");
            default:
                StringBuilder sb5 = new StringBuilder("[");
                sb5.append(this.f22595a);
                sb5.append("^=");
                return AbstractC5147m.m8448s(sb5, this.f22596b, "]");
        }
    }
}
