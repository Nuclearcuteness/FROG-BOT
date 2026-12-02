package p191W2;

import java.util.ArrayList;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0203L;
import p129P.AbstractC3489c;
import p172U1.C4664O;
import p199X1.AbstractC5617G;
import p241b7.AbstractC6437i;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p442z0.AbstractC12295c;

/* renamed from: W2.n */
/* loaded from: classes3.dex */
public final class C5235n extends AbstractC5230i {

    /* renamed from: b */
    public final String f21082b;

    /* renamed from: c */
    public final AbstractC8318Q f21083c;

    public C5235n(String str, String str2, C8354n0 c8354n0) {
        super(str);
        AbstractC3489c.m6489z(!c8354n0.isEmpty());
        this.f21082b = str2;
        AbstractC8318Q m13922p = AbstractC8318Q.m13922p(c8354n0);
        this.f21083c = m13922p;
    }

    /* renamed from: d */
    public static ArrayList m8723d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p191W2.AbstractC5230i, p172U1.InterfaceC4666Q
    /* renamed from: a */
    public final void mo7207a(C4664O c4664o) {
        char c6;
        String str = this.f21070a;
        AbstractC8318Q abstractC8318Q = this.f21083c;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c6 = 6;
                    break;
                }
                c6 = 65535;
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c6 = 7;
                    break;
                }
                c6 = 65535;
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c6 = '\b';
                    break;
                }
                c6 = 65535;
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c6 = '\t';
                    break;
                }
                c6 = 65535;
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c6 = '\n';
                    break;
                }
                c6 = 65535;
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c6 = 11;
                    break;
                }
                c6 = 65535;
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    c6 = '\f';
                    break;
                }
                c6 = 65535;
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c6 = '\r';
                    break;
                }
                c6 = 65535;
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c6 = 14;
                    break;
                }
                c6 = 65535;
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c6 = 15;
                    break;
                }
                c6 = 65535;
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c6 = 16;
                    break;
                }
                c6 = 65535;
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c6 = 17;
                    break;
                }
                c6 = 65535;
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c6 = 18;
                    break;
                }
                c6 = 65535;
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c6 = 19;
                    break;
                }
                c6 = 65535;
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c6 = 20;
                    break;
                }
                c6 = 65535;
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c6 = 21;
                    break;
                }
                c6 = 65535;
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c6 = 22;
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        try {
            switch (c6) {
                case 0:
                case '\n':
                    c4664o.f18139c = (CharSequence) abstractC8318Q.get(0);
                    break;
                case 1:
                case 11:
                    c4664o.f18162z = (CharSequence) abstractC8318Q.get(0);
                    break;
                case 2:
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    String str2 = (String) abstractC8318Q.get(0);
                    int parseInt = Integer.parseInt(str2.substring(2, 4));
                    int parseInt2 = Integer.parseInt(str2.substring(0, 2));
                    c4664o.f18156t = Integer.valueOf(parseInt);
                    c4664o.f18157u = Integer.valueOf(parseInt2);
                    break;
                case 3:
                case 18:
                    c4664o.f18138b = (CharSequence) abstractC8318Q.get(0);
                    break;
                case 4:
                case 19:
                    c4664o.f18140d = (CharSequence) abstractC8318Q.get(0);
                    break;
                case 5:
                case 20:
                    c4664o.f18128A = (CharSequence) abstractC8318Q.get(0);
                    break;
                case 6:
                case 21:
                    String str3 = (String) abstractC8318Q.get(0);
                    String str4 = AbstractC5617G.f22445a;
                    String[] split = str3.split("/", -1);
                    int parseInt3 = Integer.parseInt(split[0]);
                    Integer valueOf = split.length > 1 ? Integer.valueOf(Integer.parseInt(split[1])) : null;
                    c4664o.f18150n = Integer.valueOf(parseInt3);
                    c4664o.f18151o = valueOf;
                    break;
                case 7:
                case 17:
                    c4664o.f18137a = (CharSequence) abstractC8318Q.get(0);
                    break;
                case '\b':
                case 16:
                    c4664o.f18161y = (CharSequence) abstractC8318Q.get(0);
                    break;
                case '\t':
                case 22:
                    c4664o.f18155s = Integer.valueOf(Integer.parseInt((String) abstractC8318Q.get(0)));
                    break;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    Integer m11027Q = AbstractC6437i.m11027Q((String) abstractC8318Q.get(0));
                    if (m11027Q != null) {
                        String m8722a = AbstractC5231j.m8722a(m11027Q.intValue());
                        if (m8722a != null) {
                            c4664o.f18131D = m8722a;
                            break;
                        }
                    } else {
                        c4664o.f18131D = (CharSequence) abstractC8318Q.get(0);
                        break;
                    }
                    break;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    ArrayList m8723d = m8723d((String) abstractC8318Q.get(0));
                    int size = m8723d.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                c4664o.f18157u = (Integer) m8723d.get(2);
                            }
                        }
                        c4664o.f18156t = (Integer) m8723d.get(1);
                    }
                    c4664o.f18155s = (Integer) m8723d.get(0);
                    break;
                case AbstractC12295c.f51960e /* 15 */:
                    ArrayList m8723d2 = m8723d((String) abstractC8318Q.get(0));
                    int size2 = m8723d2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                c4664o.f18160x = (Integer) m8723d2.get(2);
                            }
                        }
                        c4664o.f18159w = (Integer) m8723d2.get(1);
                    }
                    c4664o.f18158v = (Integer) m8723d2.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5235n.class == obj.getClass()) {
            C5235n c5235n = (C5235n) obj;
            if (Objects.equals(this.f21070a, c5235n.f21070a) && Objects.equals(this.f21082b, c5235n.f21082b)) {
                AbstractC8318Q abstractC8318Q = this.f21083c;
                abstractC8318Q.getClass();
                if (AbstractC8367u.m13983l(abstractC8318Q, c5235n.f21083c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(527, 31, this.f21070a);
        String str = this.f21082b;
        return this.f21083c.hashCode() + ((m503d + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // p191W2.AbstractC5230i
    public final String toString() {
        return this.f21070a + ": description=" + this.f21082b + ": values=" + this.f21083c;
    }
}
