package p091K4;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p349o.AbstractC10303E;

/* renamed from: K4.yc */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2698yc implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f9644m;

    /* renamed from: n */
    public final /* synthetic */ List f9645n;

    public /* synthetic */ C2698yc(int i8, List list) {
        this.f9644m = i8;
        this.f9645n = list;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x014f, code lost:
    
        if (r3 == null) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3i(Object obj, Object obj2) {
        int i8;
        int i9;
        int i10;
        Object obj3;
        C0911j c0911j;
        Object obj4;
        Object obj5;
        switch (this.f9644m) {
            case 0:
                int intValue = ((Integer) obj).intValue();
                C2020Bc c2020Bc = (C2020Bc) obj2;
                AbstractC5444k.m9028h(c2020Bc, "link");
                String str = (String) AbstractC1147p.m2302N0(intValue, this.f9645n);
                if (str != null) {
                    if (AbstractC7049p.m12354c1(str)) {
                        str = null;
                        break;
                    }
                }
                str = AbstractC10303E.m16467u(intValue + 1, "Server ");
                return C2020Bc.m4177a(c2020Bc, null, str, 5);
            default:
                CharSequence charSequence = (CharSequence) obj;
                int intValue2 = ((Integer) obj2).intValue();
                AbstractC5444k.m9028h(charSequence, "$this$DelimitedRangesSequence");
                List list = this.f9645n;
                if (list.size() == 1) {
                    List list2 = list;
                    if (list2 instanceof List) {
                        obj5 = AbstractC1147p.m2321g1(list2);
                    } else {
                        Iterator it = list2.iterator();
                        if (!it.hasNext()) {
                            throw new NoSuchElementException("Collection is empty.");
                        }
                        Object next = it.next();
                        if (it.hasNext()) {
                            throw new IllegalArgumentException("Collection has more than one element.");
                        }
                        obj5 = next;
                    }
                    String str2 = (String) obj5;
                    int m12352a1 = AbstractC7049p.m12352a1(charSequence, str2, intValue2, false, 4);
                    if (m12352a1 >= 0) {
                        c0911j = new C0911j(Integer.valueOf(m12352a1), str2);
                        if (c0911j == null) {
                            return null;
                        }
                        return new C0911j(c0911j.f3268m, Integer.valueOf(((String) c0911j.f3269n).length()));
                    }
                    c0911j = null;
                    if (c0911j == null) {
                    }
                } else {
                    if (intValue2 < 0) {
                        intValue2 = 0;
                    }
                    C6434f c6434f = new C6434f(intValue2, charSequence.length(), 1);
                    boolean z8 = charSequence instanceof String;
                    int i11 = c6434f.f25937o;
                    int i12 = c6434f.f25936n;
                    if (z8) {
                        if ((i11 > 0 && intValue2 <= i12) || (i11 < 0 && i12 <= intValue2)) {
                            int i13 = intValue2;
                            while (true) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        obj4 = it2.next();
                                        String str3 = (String) obj4;
                                        if (AbstractC7056w.m12386D0(0, i13, str3.length(), str3, (String) charSequence, false)) {
                                        }
                                    } else {
                                        obj4 = null;
                                    }
                                }
                                String str4 = (String) obj4;
                                if (str4 != null) {
                                    c0911j = new C0911j(Integer.valueOf(i13), str4);
                                } else if (i13 != i12) {
                                    i13 += i11;
                                }
                            }
                            if (c0911j == null) {
                            }
                        }
                        c0911j = null;
                        if (c0911j == null) {
                        }
                    } else {
                        if ((i11 > 0 && intValue2 <= i12) || (i11 < 0 && i12 <= intValue2)) {
                            while (true) {
                                Iterator it3 = list.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        obj3 = it3.next();
                                        int i14 = i12;
                                        String str5 = (String) obj3;
                                        int i15 = i11;
                                        i8 = intValue2;
                                        i9 = i15;
                                        i10 = i14;
                                        if (!AbstractC7049p.m12362k1(str5, 0, charSequence, i8, str5.length(), false)) {
                                            i11 = i9;
                                            intValue2 = i8;
                                            i12 = i10;
                                        }
                                    } else {
                                        int i16 = i11;
                                        i8 = intValue2;
                                        i9 = i16;
                                        i10 = i12;
                                        obj3 = null;
                                    }
                                }
                                String str6 = (String) obj3;
                                if (str6 != null) {
                                    c0911j = new C0911j(Integer.valueOf(i8), str6);
                                } else if (i8 != i10) {
                                    int i17 = i8 + i9;
                                    i11 = i9;
                                    intValue2 = i17;
                                    i12 = i10;
                                }
                            }
                        }
                        c0911j = null;
                        if (c0911j == null) {
                        }
                    }
                }
        }
    }
}
