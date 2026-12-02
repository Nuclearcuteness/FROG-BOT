package p259d7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p008B.AbstractC0203L;
import p013B4.C0339a;
import p013B4.C0340b;
import p050F6.C1120B;
import p050F6.C1146o;
import p050F6.C1155x;
import p050F6.C1157z;
import p129P.AbstractC3489c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p228a5.C5963W;
import p442z0.AbstractC12295c;

/* renamed from: d7.o */
/* loaded from: classes.dex */
public abstract class AbstractC6904o extends AbstractC6905p {
    /* renamed from: A0 */
    public static InterfaceC6902m m12198A0(InterfaceC6902m interfaceC6902m, int i8) {
        if (i8 >= 0) {
            return i8 == 0 ? C6896g.f27689a : interfaceC6902m instanceof InterfaceC6895f ? ((InterfaceC6895f) interfaceC6902m).mo12189a(i8) : new C6894e(interfaceC6902m, i8, 1);
        }
        throw new IllegalArgumentException(AbstractC0203L.m513n("Requested element count ", i8, " is less than zero.").toString());
    }

    /* renamed from: B0 */
    public static List m12199B0(InterfaceC6902m interfaceC6902m) {
        AbstractC5444k.m9028h(interfaceC6902m, "<this>");
        Iterator it = interfaceC6902m.iterator();
        if (!it.hasNext()) {
            return C1157z.f3959m;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC4759u.m7871M(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* renamed from: C0 */
    public static ArrayList m12200C0(InterfaceC6902m interfaceC6902m) {
        ArrayList arrayList = new ArrayList();
        Iterator it = interfaceC6902m.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* renamed from: D0 */
    public static Set m12201D0(InterfaceC6902m interfaceC6902m) {
        Iterator it = interfaceC6902m.iterator();
        if (!it.hasNext()) {
            return C1120B.f3914m;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC12295c.m19518M(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }

    /* renamed from: o0 */
    public static InterfaceC6902m m12202o0(Iterator it) {
        AbstractC5444k.m9028h(it, "<this>");
        return m12203p0(new C1155x(1, it));
    }

    /* renamed from: p0 */
    public static InterfaceC6902m m12203p0(InterfaceC6902m interfaceC6902m) {
        return interfaceC6902m instanceof C6890a ? interfaceC6902m : new C6890a(interfaceC6902m);
    }

    /* renamed from: q0 */
    public static C6892c m12204q0(InterfaceC6902m interfaceC6902m, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(interfaceC5042c, "selector");
        return new C6892c(interfaceC6902m, interfaceC5042c);
    }

    /* renamed from: r0 */
    public static C6898i m12205r0(InterfaceC6902m interfaceC6902m, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(interfaceC6902m, "<this>");
        AbstractC5444k.m9028h(interfaceC5042c, "predicate");
        return new C6898i(interfaceC6902m, true, interfaceC5042c);
    }

    /* renamed from: s0 */
    public static Object m12206s0(C6898i c6898i) {
        C6897h c6897h = new C6897h(c6898i);
        if (c6897h.hasNext()) {
            return c6897h.next();
        }
        return null;
    }

    /* renamed from: t0 */
    public static InterfaceC6902m m12207t0(Object obj, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(interfaceC5042c, "nextFunction");
        return obj == null ? C6896g.f27689a : new C6892c(new C0339a(9, obj), interfaceC5042c);
    }

    /* renamed from: u0 */
    public static String m12208u0(InterfaceC6902m interfaceC6902m, String str, InterfaceC5042c interfaceC5042c, int i8) {
        if ((i8 & 32) != 0) {
            interfaceC5042c = null;
        }
        AbstractC5444k.m9028h(interfaceC6902m, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i9 = 0;
        for (Object obj : interfaceC6902m) {
            i9++;
            if (i9 > 1) {
                sb.append((CharSequence) str);
            }
            AbstractC3489c.m6481s(sb, obj, interfaceC5042c);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    /* renamed from: v0 */
    public static Object m12209v0(C6892c c6892c) {
        C6901l c6901l = new C6901l(c6892c);
        if (!c6901l.hasNext()) {
            return null;
        }
        Object next = c6901l.next();
        while (c6901l.hasNext()) {
            next = c6901l.next();
        }
        return next;
    }

    /* renamed from: w0 */
    public static C6911v m12210w0(InterfaceC6902m interfaceC6902m, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(interfaceC6902m, "<this>");
        AbstractC5444k.m9028h(interfaceC5042c, "transform");
        return new C6911v(interfaceC6902m, interfaceC5042c);
    }

    /* renamed from: x0 */
    public static C6898i m12211x0(InterfaceC6902m interfaceC6902m, InterfaceC5042c interfaceC5042c) {
        return new C6898i(new C6911v(interfaceC6902m, interfaceC5042c), false, new C0340b(21));
    }

    /* renamed from: y0 */
    public static C6900k m12212y0(InterfaceC6902m interfaceC6902m, InterfaceC6902m interfaceC6902m2) {
        InterfaceC6902m m12213z0 = m12213z0(interfaceC6902m, interfaceC6902m2);
        C5963W c5963w = new C5963W(13);
        if (!(m12213z0 instanceof C6911v)) {
            return new C6900k(m12213z0, new C5963W(14), c5963w);
        }
        C6911v c6911v = (C6911v) m12213z0;
        return new C6900k(c6911v.f27721a, c6911v.f27722b, c5963w);
    }

    /* renamed from: z0 */
    public static InterfaceC6902m m12213z0(Object... objArr) {
        return objArr.length == 0 ? C6896g.f27689a : new C1146o(0, objArr);
    }
}
