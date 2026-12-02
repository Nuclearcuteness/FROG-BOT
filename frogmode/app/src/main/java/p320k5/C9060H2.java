package p320k5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1154w;
import p050F6.C1126H;
import p050F6.C1127I;

/* renamed from: k5.H2 */
/* loaded from: classes3.dex */
public final class C9060H2 {

    /* renamed from: b */
    public static final List f37922b;

    /* renamed from: c */
    public static final ArrayList f37923c;

    /* renamed from: a */
    public int f37924a;

    static {
        List m2345h0 = AbstractC1148q.m2345h0(EnumC9062H4.f37941v, EnumC9062H4.f37940u, EnumC9062H4.f37937r, EnumC9062H4.f37939t, EnumC9062H4.f37938s);
        f37922b = m2345h0;
        C1127I m2291C0 = AbstractC1147p.m2291C0(m2345h0);
        ArrayList arrayList = new ArrayList();
        Iterator it = m2291C0.iterator();
        while (true) {
            ListIterator listIterator = ((C1126H) it).f3918m;
            if (!listIterator.hasPrevious()) {
                f37923c = arrayList;
                return;
            } else {
                EnumC9062H4 enumC9062H4 = (EnumC9062H4) listIterator.previous();
                AbstractC1154w.m2361v0(arrayList, AbstractC1148q.m2345h0(enumC9062H4, enumC9062H4));
            }
        }
    }
}
