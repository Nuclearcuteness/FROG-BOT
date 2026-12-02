package p361p2;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p172U1.C4692i0;
import p172U1.C4711s;

/* renamed from: p2.o */
/* loaded from: classes3.dex */
public final class C10574o extends AbstractC10575p {

    /* renamed from: l */
    public static final C10574o f44855l;

    /* renamed from: d */
    public final List f44856d;

    /* renamed from: e */
    public final List f44857e;

    /* renamed from: f */
    public final List f44858f;

    /* renamed from: g */
    public final List f44859g;

    /* renamed from: h */
    public final C4711s f44860h;

    /* renamed from: i */
    public final List f44861i;

    /* renamed from: j */
    public final Map f44862j;

    /* renamed from: k */
    public final List f44863k;

    static {
        List list = Collections.EMPTY_LIST;
        f44855l = new C10574o("", list, list, list, list, list, list, null, list, false, Collections.EMPTY_MAP, list);
    }

    public C10574o(String str, List list, List list2, List list3, List list4, List list5, List list6, C4711s c4711s, List list7, boolean z8, Map map, List list8) {
        super(str, list, z8);
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < list2.size(); i8++) {
            Uri uri = ((C10573n) list2.get(i8)).f44849a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        m17085b(list3, arrayList);
        m17085b(list4, arrayList);
        m17085b(list5, arrayList);
        m17085b(list6, arrayList);
        this.f44856d = Collections.unmodifiableList(arrayList);
        this.f44857e = Collections.unmodifiableList(list2);
        Collections.unmodifiableList(list3);
        this.f44858f = Collections.unmodifiableList(list4);
        this.f44859g = Collections.unmodifiableList(list5);
        Collections.unmodifiableList(list6);
        this.f44860h = c4711s;
        this.f44861i = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f44862j = Collections.unmodifiableMap(map);
        this.f44863k = Collections.unmodifiableList(list8);
    }

    /* renamed from: b */
    public static void m17085b(List list, ArrayList arrayList) {
        for (int i8 = 0; i8 < list.size(); i8++) {
            Uri uri = ((C10572m) list.get(i8)).f44845a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
    }

    /* renamed from: c */
    public static ArrayList m17086c(int i8, List list, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i9 = 0; i9 < list.size(); i9++) {
            Object obj = list.get(i9);
            int i10 = 0;
            while (true) {
                if (i10 < list2.size()) {
                    C4692i0 c4692i0 = (C4692i0) list2.get(i10);
                    if (c4692i0.f18362n == i8 && c4692i0.f18363o == i9) {
                        arrayList.add(obj);
                        break;
                    }
                    i10++;
                }
            }
        }
        return arrayList;
    }

    @Override // p395t2.InterfaceC10998u
    /* renamed from: a */
    public final Object mo15049a(List list) {
        ArrayList m17086c = m17086c(0, this.f44857e, list);
        List list2 = Collections.EMPTY_LIST;
        return new C10574o(this.f44864a, this.f44865b, m17086c, list2, m17086c(1, this.f44858f, list), m17086c(2, this.f44859g, list), list2, this.f44860h, this.f44861i, this.f44866c, this.f44862j, this.f44863k);
    }
}
