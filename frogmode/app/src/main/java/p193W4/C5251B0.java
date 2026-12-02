package p193W4;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7056w;
import p266e7.C7047n;

/* renamed from: W4.B0 */
/* loaded from: classes3.dex */
public final class C5251B0 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f21156q;

    /* renamed from: r */
    public final /* synthetic */ C5379n2 f21157r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5251B0(C5379n2 c5379n2, InterfaceC2717d interfaceC2717d, int i8) {
        super(1, interfaceC2717d);
        this.f21156q = i8;
        this.f21157r = c5379n2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
        switch (this.f21156q) {
            case 0:
                return new C5251B0(this.f21157r, interfaceC2717d, 0).mo5p(C0900B.f3255a);
            case 1:
                return new C5251B0(this.f21157r, interfaceC2717d, 1).mo5p(C0900B.f3255a);
            default:
                return new C5251B0(this.f21157r, interfaceC2717d, 2).mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object obj2;
        Object obj3;
        Object obj4;
        C5379n2 c5379n2 = this.f21157r;
        switch (this.f21156q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                ArrayList arrayList = C5257D0.f21192m;
                int i8 = 0;
                if (arrayList == null) {
                    C5257D0 c5257d0 = C5257D0.f21180a;
                    List m8757d = C5257D0.m8757d(C5257D0.m8765m("https://tcbonepiecechapters.com/projects"));
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj5 : m8757d) {
                        if (AbstractC7056w.m12391I0((String) ((C0911j) obj5).f3269n, "/mangas/", false)) {
                            arrayList2.add(obj5);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj6 = arrayList2.get(i9);
                        i9++;
                        if (hashSet.add((String) ((C0911j) obj6).f3269n)) {
                            arrayList3.add(obj6);
                        }
                    }
                    C5257D0.f21192m = arrayList3;
                    arrayList = arrayList3;
                }
                int size2 = arrayList.size();
                while (true) {
                    if (i8 < size2) {
                        obj2 = arrayList.get(i8);
                        i8++;
                        C0911j c0911j = (C0911j) obj2;
                        C5257D0 c5257d02 = C5257D0.f21180a;
                        if (!C5257D0.m8772u((String) c0911j.f3268m, c5379n2.f21845b) && !C5257D0.m8772u((String) c0911j.f3268m, c5379n2.f21846c)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                C0911j c0911j2 = (C0911j) obj2;
                if (c0911j2 == null) {
                    return null;
                }
                return new C5359i2("TCB Scans", "https://tcbonepiecechapters.com" + c0911j2.f3269n, "tcb");
            case 1:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                String encode = URLEncoder.encode(c5379n2.f21845b, "UTF-8");
                C5257D0 c5257d03 = C5257D0.f21180a;
                Iterator it = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(C7047n.m12321c(new C7047n("<a href=\"(/manga/[^\"]+)\" title=\"([^\"]+)\""), C5257D0.m8765m("https://mangapark.one/search?q=" + encode)), new C5325a0(9))).iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj3 = it.next();
                        C0911j c0911j3 = (C0911j) obj3;
                        C5257D0 c5257d04 = C5257D0.f21180a;
                        if (!C5257D0.m8772u((String) c0911j3.f3268m, c5379n2.f21845b) && !C5257D0.m8772u((String) c0911j3.f3268m, c5379n2.f21846c)) {
                        }
                    } else {
                        obj3 = null;
                    }
                }
                C0911j c0911j4 = (C0911j) obj3;
                if (c0911j4 == null) {
                    return null;
                }
                return new C5359i2("MangaPark", "https://mangapark.one" + c0911j4.f3269n, "park");
            default:
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                String encode2 = URLEncoder.encode(c5379n2.f21845b, "UTF-8");
                C5257D0 c5257d05 = C5257D0.f21180a;
                Iterator it2 = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(C7047n.m12321c(new C7047n("<a href=\"(https://www\\.mangaread\\.org/manga/[^\"]+/)\" title=\"([^\"]+)\""), C5257D0.m8765m("https://www.mangaread.org/?s=" + encode2 + "&post_type=wp-manga")), new C5325a0(10))).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj4 = it2.next();
                        C0911j c0911j5 = (C0911j) obj4;
                        C5257D0 c5257d06 = C5257D0.f21180a;
                        if (!C5257D0.m8772u((String) c0911j5.f3268m, c5379n2.f21845b) && !C5257D0.m8772u((String) c0911j5.f3268m, c5379n2.f21846c)) {
                        }
                    } else {
                        obj4 = null;
                    }
                }
                C0911j c0911j6 = (C0911j) obj4;
                if (c0911j6 != null) {
                    return new C5359i2("MangaRead", (String) c0911j6.f3269n, "read");
                }
                return null;
        }
    }
}
