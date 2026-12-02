package p384s;

import java.util.ConcurrentModificationException;
import p195W6.AbstractC5444k;
import p392t.AbstractC10901a;

/* renamed from: s.J */
/* loaded from: classes.dex */
public abstract class AbstractC10819J {

    /* renamed from: a */
    public static final Object f46030a = new Object();

    /* renamed from: a */
    public static final void m17383a(C10818I c10818i) {
        int i8 = c10818i.f46029p;
        int[] iArr = c10818i.f46027n;
        Object[] objArr = c10818i.f46028o;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            Object obj = objArr[i10];
            if (obj != f46030a) {
                if (i10 != i9) {
                    iArr[i9] = iArr[i10];
                    objArr[i9] = obj;
                    objArr[i10] = null;
                }
                i9++;
            }
        }
        c10818i.f46026m = false;
        c10818i.f46029p = i9;
    }

    /* renamed from: b */
    public static final void m17384b(C10826f c10826f, int i8) {
        AbstractC5444k.m9028h(c10826f, "<this>");
        c10826f.f46047m = new int[i8];
        c10826f.f46048n = new Object[i8];
    }

    /* renamed from: c */
    public static final int m17385c(C10826f c10826f, Object obj, int i8) {
        AbstractC5444k.m9028h(c10826f, "<this>");
        int i9 = c10826f.f46049o;
        if (i9 == 0) {
            return -1;
        }
        try {
            int m17734a = AbstractC10901a.m17734a(c10826f.f46049o, i8, c10826f.f46047m);
            if (m17734a < 0 || AbstractC5444k.m9023c(obj, c10826f.f46048n[m17734a])) {
                return m17734a;
            }
            int i10 = m17734a + 1;
            while (i10 < i9 && c10826f.f46047m[i10] == i8) {
                if (AbstractC5444k.m9023c(obj, c10826f.f46048n[i10])) {
                    return i10;
                }
                i10++;
            }
            for (int i11 = m17734a - 1; i11 >= 0 && c10826f.f46047m[i11] == i8; i11--) {
                if (AbstractC5444k.m9023c(obj, c10826f.f46048n[i11])) {
                    return i11;
                }
            }
            return ~i10;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
