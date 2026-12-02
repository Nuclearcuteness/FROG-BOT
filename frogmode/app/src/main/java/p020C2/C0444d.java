package p020C2;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import p050F6.AbstractC1149r;
import p050F6.InterfaceC1121C;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p271f3.C7157a;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;
import p320k5.C9227a;
import p407v.AbstractC11393r;
import p407v.C11329D;
import p407v.InterfaceC11327C;
import p407v.InterfaceC11395s;
import p436y3.C12104p;

/* renamed from: C2.d */
/* loaded from: classes3.dex */
public final class C0444d implements InterfaceC0441a, InterfaceC1121C, InterfaceC11395s {

    /* renamed from: m */
    public final /* synthetic */ int f1550m;

    /* renamed from: n */
    public ArrayList f1551n;

    public /* synthetic */ C0444d(int i8, ArrayList arrayList) {
        this.f1550m = i8;
        this.f1551n = arrayList;
    }

    @Override // p020C2.InterfaceC0441a
    /* renamed from: a */
    public AbstractC8318Q mo1040a(long j8) {
        int m1054j = m1054j(j8);
        if (m1054j == 0) {
            C8316O c8316o = AbstractC8318Q.f35904n;
            return C8354n0.f35980q;
        }
        C7157a c7157a = (C7157a) this.f1551n.get(m1054j - 1);
        long j9 = c7157a.f28823d;
        if (j9 == -9223372036854775807L || j8 < j9) {
            return c7157a.f28820a;
        }
        C8316O c8316o2 = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }

    @Override // p050F6.InterfaceC1121C
    /* renamed from: b */
    public Object mo1050b(Object obj) {
        switch (this.f1550m) {
            case 1:
                return Integer.valueOf(((Number) obj).intValue());
            case 2:
            default:
                String lowerCase = ((String) obj).toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                return lowerCase;
            case 3:
                return (String) obj;
            case 4:
                return ((C9227a) obj).m15385b();
        }
    }

    @Override // p020C2.InterfaceC0441a
    /* renamed from: c */
    public long mo1041c(long j8) {
        ArrayList arrayList = this.f1551n;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j8 < ((C7157a) arrayList.get(0)).f28821b) {
            return ((C7157a) arrayList.get(0)).f28821b;
        }
        for (int i8 = 1; i8 < arrayList.size(); i8++) {
            C7157a c7157a = (C7157a) arrayList.get(i8);
            if (j8 < c7157a.f28821b) {
                long j9 = ((C7157a) arrayList.get(i8 - 1)).f28823d;
                long j10 = c7157a.f28821b;
                return (j9 == -9223372036854775807L || j9 <= j8 || j9 >= j10) ? j10 : j9;
            }
        }
        long j11 = ((C7157a) AbstractC8367u.m13987p(arrayList)).f28823d;
        if (j11 == -9223372036854775807L || j8 >= j11) {
            return Long.MIN_VALUE;
        }
        return j11;
    }

    @Override // p020C2.InterfaceC0441a
    public void clear() {
        this.f1551n.clear();
    }

    @Override // p020C2.InterfaceC0441a
    /* renamed from: d */
    public long mo1042d(long j8) {
        ArrayList arrayList = this.f1551n;
        if (arrayList.isEmpty() || j8 < ((C7157a) arrayList.get(0)).f28821b) {
            return -9223372036854775807L;
        }
        for (int i8 = 1; i8 < arrayList.size(); i8++) {
            long j9 = ((C7157a) arrayList.get(i8)).f28821b;
            if (j8 == j9) {
                return j9;
            }
            if (j8 < j9) {
                C7157a c7157a = (C7157a) arrayList.get(i8 - 1);
                long j10 = c7157a.f28823d;
                return (j10 == -9223372036854775807L || j10 > j8) ? c7157a.f28821b : j10;
            }
        }
        C7157a c7157a2 = (C7157a) AbstractC8367u.m13987p(arrayList);
        long j11 = c7157a2.f28823d;
        return (j11 == -9223372036854775807L || j8 < j11) ? c7157a2.f28821b : j11;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // p020C2.InterfaceC0441a
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo1043e(C7157a c7157a, long j8) {
        boolean z8;
        int size;
        long j9 = c7157a.f28821b;
        AbstractC3489c.m6489z(j9 != -9223372036854775807L);
        if (j9 <= j8) {
            long j10 = c7157a.f28823d;
            if (j10 == -9223372036854775807L || j8 < j10) {
                z8 = true;
                ArrayList arrayList = this.f1551n;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (j9 >= ((C7157a) arrayList.get(size)).f28821b) {
                        arrayList.add(size + 1, c7157a);
                        return z8;
                    }
                    if (((C7157a) arrayList.get(size)).f28821b <= j8) {
                        z8 = false;
                    }
                }
                arrayList.add(0, c7157a);
                return z8;
            }
        }
        z8 = false;
        ArrayList arrayList2 = this.f1551n;
        while (size >= 0) {
        }
        arrayList2.add(0, c7157a);
        return z8;
    }

    @Override // p050F6.InterfaceC1121C
    /* renamed from: f */
    public Iterator mo1051f() {
        switch (this.f1550m) {
        }
        return this.f1551n.iterator();
    }

    @Override // p020C2.InterfaceC0441a
    /* renamed from: g */
    public void mo1044g(long j8) {
        int m1054j = m1054j(j8);
        if (m1054j == 0) {
            return;
        }
        ArrayList arrayList = this.f1551n;
        long j9 = ((C7157a) arrayList.get(m1054j - 1)).f28823d;
        if (j9 == -9223372036854775807L || j9 >= j8) {
            m1054j--;
        }
        arrayList.subList(0, m1054j).clear();
    }

    @Override // p407v.InterfaceC11395s
    public InterfaceC11327C get(int i8) {
        return (C11329D) this.f1551n.get(i8);
    }

    /* renamed from: h */
    public void m1052h(Object obj) {
        if (obj == null) {
            return;
        }
        boolean z8 = obj instanceof Object[];
        ArrayList arrayList = this.f1551n;
        if (z8) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else {
            if (!(obj instanceof Iterator)) {
                throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
            }
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        }
    }

    /* renamed from: i */
    public C12104p m1053i() {
        if (this.f1551n == null) {
            return C12104p.f51059c;
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("controlCategories", this.f1551n);
        return new C12104p(bundle, this.f1551n);
    }

    /* renamed from: j */
    public int m1054j(long j8) {
        int i8 = 0;
        while (true) {
            ArrayList arrayList = this.f1551n;
            if (i8 >= arrayList.size()) {
                return arrayList.size();
            }
            if (j8 < ((C7157a) arrayList.get(i8)).f28821b) {
                return i8;
            }
            i8++;
        }
    }

    public C0444d(int i8) {
        this.f1550m = 2;
        this.f1551n = new ArrayList(i8);
    }

    public C0444d(int i8, byte b8) {
        this.f1550m = i8;
        switch (i8) {
            case 7:
                break;
            default:
                this.f1551n = new ArrayList();
                break;
        }
    }

    public C0444d(float f8, float f9, AbstractC11393r abstractC11393r) {
        this.f1550m = 6;
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, abstractC11393r.mo18609b());
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m6345m0, 10));
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            arrayList.add(new C11329D(f8, f9, abstractC11393r.mo18608a(it.mo2221a())));
        }
        this.f1551n = arrayList;
    }
}
