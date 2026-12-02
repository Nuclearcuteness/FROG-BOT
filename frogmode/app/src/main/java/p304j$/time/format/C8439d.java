package p304j$.time.format;

import java.util.ArrayList;

/* renamed from: j$.time.format.d */
/* loaded from: classes2.dex */
public final class C8439d implements InterfaceC8440e {

    /* renamed from: a */
    public final InterfaceC8440e[] f36204a;

    /* renamed from: b */
    public final boolean f36205b;

    public C8439d(ArrayList arrayList, boolean z8) {
        this((InterfaceC8440e[]) arrayList.toArray(new InterfaceC8440e[arrayList.size()]), z8);
    }

    public C8439d(InterfaceC8440e[] interfaceC8440eArr, boolean z8) {
        this.f36204a = interfaceC8440eArr;
        this.f36205b = z8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002c, code lost:
    
        if (r2 != false) goto L11;
     */
    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo14288o(C8461z c8461z, StringBuilder sb) {
        int length = sb.length();
        boolean z8 = this.f36205b;
        if (z8) {
            c8461z.f36274c++;
        }
        try {
            for (InterfaceC8440e interfaceC8440e : this.f36204a) {
                if (!interfaceC8440e.mo14288o(c8461z, sb)) {
                    sb.setLength(length);
                }
            }
        } finally {
            if (z8) {
                c8461z.f36274c--;
            }
        }
    }

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: q */
    public final int mo14289q(C8458w c8458w, CharSequence charSequence, int i8) {
        boolean z8 = this.f36205b;
        InterfaceC8440e[] interfaceC8440eArr = this.f36204a;
        int i9 = 0;
        if (z8) {
            ArrayList arrayList = c8458w.f36266d;
            C8432E m14331c = c8458w.m14331c();
            m14331c.getClass();
            C8432E c8432e = new C8432E();
            c8432e.f36181a.putAll(m14331c.f36181a);
            c8432e.f36182b = m14331c.f36182b;
            c8432e.f36183c = m14331c.f36183c;
            c8432e.f36184d = m14331c.f36184d;
            arrayList.add(c8432e);
            int length = interfaceC8440eArr.length;
            int i10 = i8;
            while (i9 < length) {
                i10 = interfaceC8440eArr[i9].mo14289q(c8458w, charSequence, i10);
                if (i10 < 0) {
                    arrayList.remove(arrayList.size() - 1);
                    return i8;
                }
                i9++;
            }
            arrayList.remove(arrayList.size() - 2);
            return i10;
        }
        int length2 = interfaceC8440eArr.length;
        while (i9 < length2) {
            i8 = interfaceC8440eArr[i9].mo14289q(c8458w, charSequence, i8);
            if (i8 < 0) {
                return i8;
            }
            i9++;
        }
        return i8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        InterfaceC8440e[] interfaceC8440eArr = this.f36204a;
        if (interfaceC8440eArr != null) {
            boolean z8 = this.f36205b;
            sb.append(z8 ? "[" : "(");
            for (InterfaceC8440e interfaceC8440e : interfaceC8440eArr) {
                sb.append(interfaceC8440e);
            }
            sb.append(z8 ? "]" : ")");
        }
        return sb.toString();
    }
}
