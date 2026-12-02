package p217Z2;

import com.google.android.gms.internal.cast.AbstractC6581D;
import p008B.AbstractC0203L;
import p172U1.C4664O;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p241b7.AbstractC6437i;

/* renamed from: Z2.a */
/* loaded from: classes3.dex */
public final class C5789a implements InterfaceC4666Q {

    /* renamed from: a */
    public final String f22902a;

    /* renamed from: b */
    public final String f22903b;

    public C5789a(String str, String str2) {
        this.f22902a = AbstractC6581D.m11774B(str);
        this.f22903b = str2;
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: a */
    public final void mo7207a(C4664O c4664o) {
        String str;
        String str2 = this.f22902a;
        str2.getClass();
        str = this.f22903b;
        switch (str2) {
            case "TOTALTRACKS":
                Integer m11027Q = AbstractC6437i.m11027Q(str);
                if (m11027Q != null) {
                    c4664o.f18151o = m11027Q;
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer m11027Q2 = AbstractC6437i.m11027Q(str);
                if (m11027Q2 != null) {
                    c4664o.f18130C = m11027Q2;
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer m11027Q3 = AbstractC6437i.m11027Q(str);
                if (m11027Q3 != null) {
                    c4664o.f18150n = m11027Q3;
                    break;
                }
                break;
            case "ALBUM":
                c4664o.f18139c = str;
                break;
            case "GENRE":
                c4664o.f18131D = str;
                break;
            case "TITLE":
                c4664o.f18137a = str;
                break;
            case "DESCRIPTION":
                c4664o.f18143g = str;
                break;
            case "DISCNUMBER":
                Integer m11027Q4 = AbstractC6437i.m11027Q(str);
                if (m11027Q4 != null) {
                    c4664o.f18129B = m11027Q4;
                    break;
                }
                break;
            case "ALBUMARTIST":
                c4664o.f18140d = str;
                break;
            case "ARTIST":
                c4664o.f18138b = str;
                break;
        }
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: b */
    public final /* synthetic */ C4711s mo7208b() {
        return null;
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: c */
    public final /* synthetic */ byte[] mo7209c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5789a.class == obj.getClass()) {
            C5789a c5789a = (C5789a) obj;
            if (this.f22902a.equals(c5789a.f22902a) && this.f22903b.equals(c5789a.f22903b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f22903b.hashCode() + AbstractC0203L.m503d(527, 31, this.f22902a);
    }

    public final String toString() {
        return "VC: " + this.f22902a + "=" + this.f22903b;
    }
}
