package p052G;

import p041E6.C0900B;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p206Y.C5707d;
import p350o0.C10334d;

/* renamed from: G.c */
/* loaded from: classes3.dex */
public final class C1168c {

    /* renamed from: a */
    public final C5707d f3987a = new C5707d(new C1169d[16]);

    /* JADX WARN: Code restructure failed: missing block: B:11:0x005d, code lost:
    
        if (r7 < r2) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0059 -> B:10:0x005c). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m2386a(C10334d c10334d, AbstractC3097c abstractC3097c) {
        C1167b c1167b;
        int i8;
        int i9;
        Object[] objArr;
        C10334d c10334d2;
        int i10;
        if (abstractC3097c instanceof C1167b) {
            c1167b = (C1167b) abstractC3097c;
            int i11 = c1167b.f3986v;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c1167b.f3986v = i11 - Integer.MIN_VALUE;
                Object obj = c1167b.f3984t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c1167b.f3986v;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C5707d c5707d = this.f3987a;
                    i9 = c5707d.f22632o;
                    if (i9 > 0) {
                        objArr = c5707d.f22630m;
                        c10334d2 = c10334d;
                        i10 = 0;
                        C1169d c1169d = (C1169d) objArr[i10];
                        c1167b.f3980p = c10334d2;
                        c1167b.f3981q = objArr;
                        c1167b.f3982r = i9;
                        c1167b.f3983s = i10;
                        c1167b.f3986v = 1;
                        if (AbstractC4759u.m7877U(c1169d, c10334d2, c1167b) == enumC2975a) {
                            return enumC2975a;
                        }
                        i10++;
                    }
                    return C0900B.f3255a;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = c1167b.f3983s;
                i9 = c1167b.f3982r;
                objArr = c1167b.f3981q;
                C10334d c10334d3 = c1167b.f3980p;
                AbstractC4759u.m7881Y(obj);
                c10334d2 = c10334d3;
                i10++;
            }
        }
        c1167b = new C1167b(this, abstractC3097c);
        Object obj2 = c1167b.f3984t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c1167b.f3986v;
        if (i8 != 0) {
        }
    }
}
