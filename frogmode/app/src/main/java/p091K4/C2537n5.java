package p091K4;

import java.util.ArrayList;
import java.util.List;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p266e7.AbstractC7049p;
import p266e7.C7047n;

/* renamed from: K4.n5 */
/* loaded from: classes3.dex */
public final class C2537n5 {

    /* renamed from: a */
    public static final C2537n5 f9147a = new C2537n5();

    /* renamed from: b */
    public static final C7047n f9148b = new C7047n("<loc>https://hstream\\.moe/hentai/([a-z0-9-]+)/?</loc>");

    /* renamed from: c */
    public static final C7047n f9149c = new C7047n("(.+)-(\\d+)");

    /* renamed from: d */
    public static final C7047n f9150d = new C7047n("<input[^>]*\\bid=\"e_id\"[^>]*\\bvalue=\"(\\d+)\"");

    /* renamed from: e */
    public static final C7047n f9151e = new C7047n("data-csrf=\"([^\"]+)\"");

    /* renamed from: f */
    public static final C7047n f9152f = new C7047n("<meta name=\"csrf-token\" content=\"([^\"]+)\"");

    /* renamed from: g */
    public static final C7047n f9153g = new C7047n("[a-z]{2,3}(?:-[A-Za-z]{2,4})?");

    /* renamed from: a */
    public static String m4758a(List list) {
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
        for (String str : list2) {
            arrayList.add(AbstractC7049p.m12333E1(AbstractC7049p.m12376y1(';', str, str)).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (AbstractC7049p.m12341P0((String) obj, '=')) {
                arrayList2.add(obj);
            }
        }
        return AbstractC1147p.m2306R0(arrayList2, "; ", null, null, 0, null, null, 62);
    }

    /* renamed from: b */
    public static final String m4759b(C2509l5 c2509l5, ArrayList arrayList, int i8, int i9, String str) {
        int i10 = i8 + i9;
        int size = arrayList.size();
        int i11 = i10 % size;
        if (i11 == 0) {
            i11 = 0;
        } else if ((((i10 ^ size) >> 31) | 1) <= 0) {
            i11 += size;
        }
        return ((String) arrayList.get(i11)) + "/" + c2509l5.f9061a + "/" + str;
    }
}
