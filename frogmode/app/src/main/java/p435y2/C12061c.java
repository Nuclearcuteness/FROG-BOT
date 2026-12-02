package p435y2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p172U1.C4692i0;
import p172U1.C4711s;
import p395t2.InterfaceC10998u;

/* renamed from: y2.c */
/* loaded from: classes3.dex */
public final class C12061c implements InterfaceC10998u {

    /* renamed from: a */
    public final int f50872a;

    /* renamed from: b */
    public final int f50873b;

    /* renamed from: c */
    public final int f50874c;

    /* renamed from: d */
    public final boolean f50875d;

    /* renamed from: e */
    public final C12059a f50876e;

    /* renamed from: f */
    public final C12060b[] f50877f;

    /* renamed from: g */
    public final long f50878g;

    /* renamed from: h */
    public final long f50879h;

    public C12061c(int i8, int i9, long j8, long j9, int i10, boolean z8, C12059a c12059a, C12060b[] c12060bArr) {
        this.f50872a = i8;
        this.f50873b = i9;
        this.f50878g = j8;
        this.f50879h = j9;
        this.f50874c = i10;
        this.f50875d = z8;
        this.f50876e = c12059a;
        this.f50877f = c12060bArr;
    }

    @Override // p395t2.InterfaceC10998u
    /* renamed from: a */
    public final Object mo15049a(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        C12060b c12060b = null;
        int i8 = 0;
        while (i8 < arrayList.size()) {
            C4692i0 c4692i0 = (C4692i0) arrayList.get(i8);
            C12060b c12060b2 = this.f50877f[c4692i0.f18362n];
            if (c12060b2 != c12060b && c12060b != null) {
                arrayList2.add(c12060b.m19221b((C4711s[]) arrayList3.toArray(new C4711s[0])));
                arrayList3.clear();
            }
            arrayList3.add(c12060b2.f50865j[c4692i0.f18363o]);
            i8++;
            c12060b = c12060b2;
        }
        if (c12060b != null) {
            arrayList2.add(c12060b.m19221b((C4711s[]) arrayList3.toArray(new C4711s[0])));
        }
        C12060b[] c12060bArr = (C12060b[]) arrayList2.toArray(new C12060b[0]);
        return new C12061c(this.f50872a, this.f50873b, this.f50878g, this.f50879h, this.f50874c, this.f50875d, this.f50876e, c12060bArr);
    }
}
