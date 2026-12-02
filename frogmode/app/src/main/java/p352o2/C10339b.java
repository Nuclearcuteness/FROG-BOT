package p352o2;

import android.net.Uri;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import p037E2.InterfaceC0736r;
import p172U1.C4662M;
import p199X1.AbstractC5619b;
import p225a2.C5889m;
import p236b2.C6319e;
import p236b2.C6320f;
import p301i6.AbstractC8318Q;
import p361p2.AbstractC10575p;
import p361p2.C10568i;
import p361p2.C10571l;
import p361p2.C10574o;
import p395t2.AbstractC10977C;
import p395t2.C10975A;
import p395t2.C11001x;
import p395t2.InterfaceC10998u;
import p435y2.C12060b;
import p435y2.C12061c;

/* renamed from: o2.b */
/* loaded from: classes3.dex */
public final class C10339b extends AbstractC10977C {

    /* renamed from: m */
    public final /* synthetic */ int f44148m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10339b(C4662M c4662m, InterfaceC0736r interfaceC0736r, C6319e c6319e, Executor executor, long j8, long j9, int i8) {
        super(c4662m, interfaceC0736r, c6319e, executor, j8, j9);
        this.f44148m = i8;
    }

    /* renamed from: i */
    public static void m16559i(C10571l c10571l, C10568i c10568i, HashSet hashSet, ArrayList arrayList) {
        long j8 = c10571l.f44829h + c10568i.f44813q;
        String str = c10571l.f44864a;
        String str2 = c10568i.f44815s;
        if (str2 != null) {
            Uri m9326F = AbstractC5619b.m9326F(str, str2);
            if (hashSet.add(m9326F)) {
                arrayList.add(new C10975A(j8, AbstractC10977C.m17897d(m9326F)));
            }
        }
        arrayList.add(new C10975A(j8, new C5889m(AbstractC5619b.m9326F(str, c10568i.f44809m), c10568i.f44817u, c10568i.f44818v)));
    }

    @Override // p395t2.AbstractC10977C
    /* renamed from: e */
    public final ArrayList mo15867e(C6320f c6320f, InterfaceC10998u interfaceC10998u, boolean z8) {
        ArrayList arrayList;
        long j8;
        long j9;
        int i8;
        C12060b[] c12060bArr;
        C10339b c10339b = this;
        boolean z9 = z8;
        switch (c10339b.f44148m) {
            case 0:
                AbstractC10575p abstractC10575p = (AbstractC10575p) interfaceC10998u;
                ArrayList arrayList2 = new ArrayList();
                if (abstractC10575p instanceof C10574o) {
                    List list = ((C10574o) abstractC10575p).f44856d;
                    for (int i9 = 0; i9 < list.size(); i9++) {
                        arrayList2.add(AbstractC10977C.m17897d((Uri) list.get(i9)));
                    }
                } else {
                    arrayList2.add(AbstractC10977C.m17897d(Uri.parse(abstractC10575p.f44864a)));
                }
                ArrayList arrayList3 = new ArrayList();
                HashSet hashSet = new HashSet();
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    int i11 = i10 + 1;
                    C5889m c5889m = (C5889m) arrayList2.get(i10);
                    arrayList3.add(new C10975A(0L, c5889m));
                    try {
                    } catch (IOException e3) {
                        e = e3;
                    }
                    try {
                        C10571l c10571l = (C10571l) ((InterfaceC10998u) c10339b.m17901c(new C11001x(c10339b, c6320f, c5889m), z9));
                        AbstractC8318Q abstractC8318Q = c10571l.f44839r;
                        long j10 = z9 ? 0L : c10339b.f46620a;
                        if (z9) {
                            j9 = -9223372036854775807L;
                            j8 = -9223372036854775807L;
                        } else {
                            j8 = -9223372036854775807L;
                            j9 = c10339b.f46621b;
                        }
                        C10568i c10568i = null;
                        long j11 = j8;
                        int i12 = 0;
                        while (true) {
                            if (i12 < abstractC8318Q.size()) {
                                C10568i c10568i2 = (C10568i) abstractC8318Q.get(i12);
                                arrayList = arrayList2;
                                long j12 = c10571l.f44829h + c10568i2.f44813q;
                                if (j12 + c10568i2.f44811o > j10) {
                                    if (j9 == j11 || j12 < j10 + j9) {
                                        C10568i c10568i3 = c10568i2.f44810n;
                                        if (c10568i3 != null && c10568i3 != c10568i) {
                                            m16559i(c10571l, c10568i3, hashSet, arrayList3);
                                            c10568i = c10568i3;
                                        }
                                        m16559i(c10571l, c10568i2, hashSet, arrayList3);
                                    }
                                }
                                i12++;
                                arrayList2 = arrayList;
                            } else {
                                arrayList = arrayList2;
                            }
                        }
                    } catch (IOException e8) {
                        e = e8;
                        arrayList = arrayList2;
                        if (!z8) {
                            throw e;
                        }
                        c10339b = this;
                        z9 = z8;
                        i10 = i11;
                        arrayList2 = arrayList;
                    }
                    c10339b = this;
                    z9 = z8;
                    i10 = i11;
                    arrayList2 = arrayList;
                }
                return arrayList3;
            default:
                C12061c c12061c = (C12061c) interfaceC10998u;
                ArrayList arrayList4 = new ArrayList();
                long j13 = z9 ? 0L : c10339b.f46620a;
                long j14 = -9223372036854775807L;
                long j15 = z9 ? -9223372036854775807L : c10339b.f46621b;
                C12060b[] c12060bArr2 = c12061c.f50877f;
                int length = c12060bArr2.length;
                int i13 = 0;
                while (i13 < length) {
                    C12060b c12060b = c12060bArr2[i13];
                    int i14 = 0;
                    while (i14 < c12060b.f50865j.length) {
                        int i15 = 0;
                        while (i15 < c12060b.f50866k) {
                            long[] jArr = c12060b.f50870o;
                            long j16 = jArr[i15];
                            if (c12060b.m19222c(i15) + j16 <= j13) {
                                c12060bArr = c12060bArr2;
                                i8 = i13;
                            } else if (j15 == j14 || j16 < j13 + j15) {
                                i8 = i13;
                                c12060bArr = c12060bArr2;
                                arrayList4.add(new C10975A(jArr[i15], new C5889m(c12060b.m19220a(i14, i15))));
                            } else {
                                i14++;
                                i13 = i13;
                                c12060bArr2 = c12060bArr2;
                                j14 = -9223372036854775807L;
                            }
                            i15++;
                            i13 = i8;
                            c12060bArr2 = c12060bArr;
                            j14 = -9223372036854775807L;
                        }
                        i14++;
                        i13 = i13;
                        c12060bArr2 = c12060bArr2;
                        j14 = -9223372036854775807L;
                    }
                    i13++;
                    j14 = -9223372036854775807L;
                }
                return arrayList4;
        }
    }
}
