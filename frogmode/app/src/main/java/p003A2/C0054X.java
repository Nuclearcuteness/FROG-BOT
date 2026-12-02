package p003A2;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p037E2.C0723e;
import p101L5.C2967i;
import p172U1.AbstractC4706p0;
import p172U1.C4644B;
import p172U1.C4648D;
import p172U1.C4652F;
import p172U1.C4654G;
import p172U1.C4658I;
import p172U1.C4662M;
import p172U1.C4665P;
import p199X1.AbstractC5617G;
import p225a2.InterfaceC5874I;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8342h0;
import p301i6.C8344i0;
import p301i6.C8354n0;
import p301i6.C8375y;

/* renamed from: A2.X */
/* loaded from: classes3.dex */
public final class C0054X extends AbstractC0081m {

    /* renamed from: E */
    public static final C4662M f122E;

    /* renamed from: A */
    public final C2967i f123A;

    /* renamed from: B */
    public int f124B;

    /* renamed from: C */
    public long[][] f125C;

    /* renamed from: D */
    public C0052V f126D;

    /* renamed from: w */
    public final AbstractC0057a[] f127w;

    /* renamed from: x */
    public final ArrayList f128x;

    /* renamed from: y */
    public final AbstractC4706p0[] f129y;

    /* renamed from: z */
    public final ArrayList f130z;

    static {
        C4644B c4644b = new C4644B();
        C8316O c8316o = AbstractC8318Q.f35904n;
        C8354n0 c8354n0 = C8354n0.f35980q;
        List list = Collections.EMPTY_LIST;
        C8354n0 c8354n02 = C8354n0.f35980q;
        C4652F c4652f = new C4652F();
        f122E = new C4662M("MergingMediaSource", new C4648D(c4644b), null, new C4654G(c4652f), C4665P.f18163K, C4658I.f18085d);
    }

    public C0054X(AbstractC0057a... abstractC0057aArr) {
        C2967i c2967i = new C2967i(1);
        this.f127w = abstractC0057aArr;
        this.f123A = c2967i;
        this.f130z = new ArrayList(Arrays.asList(abstractC0057aArr));
        this.f124B = -1;
        this.f128x = new ArrayList(abstractC0057aArr.length);
        for (int i8 = 0; i8 < abstractC0057aArr.length; i8++) {
            this.f128x.add(new ArrayList());
        }
        this.f129y = new AbstractC4706p0[abstractC0057aArr.length];
        this.f125C = new long[0][];
        new HashMap();
        AbstractC8367u.m13979g(8, "expectedKeys");
        AbstractC8367u.m13979g(2, "expectedValuesPerKey");
        new C8344i0(C8375y.m14000c(8)).f35960r = new C8342h0();
    }

    @Override // p003A2.AbstractC0081m
    /* renamed from: B */
    public final void mo60B(Object obj, AbstractC0057a abstractC0057a, AbstractC4706p0 abstractC4706p0) {
        Integer num = (Integer) obj;
        if (this.f126D != null) {
            return;
        }
        if (this.f124B == -1) {
            this.f124B = abstractC4706p0.mo41h();
        } else if (abstractC4706p0.mo41h() != this.f124B) {
            this.f126D = new C0052V();
            return;
        }
        int length = this.f125C.length;
        AbstractC4706p0[] abstractC4706p0Arr = this.f129y;
        if (length == 0) {
            this.f125C = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f124B, abstractC4706p0Arr.length);
        }
        ArrayList arrayList = this.f130z;
        arrayList.remove(abstractC0057a);
        abstractC4706p0Arr[num.intValue()] = abstractC4706p0;
        if (arrayList.isEmpty()) {
            m170p(abstractC4706p0Arr[0]);
        }
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: a */
    public final boolean mo50a(C4662M c4662m) {
        AbstractC0057a[] abstractC0057aArr = this.f127w;
        return abstractC0057aArr.length > 0 && abstractC0057aArr[0].mo50a(c4662m);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: c */
    public final InterfaceC0037F mo51c(C0039H c0039h, C0723e c0723e, long j8) {
        AbstractC0057a[] abstractC0057aArr = this.f127w;
        int length = abstractC0057aArr.length;
        InterfaceC0037F[] interfaceC0037FArr = new InterfaceC0037F[length];
        AbstractC4706p0[] abstractC4706p0Arr = this.f129y;
        int mo37b = abstractC4706p0Arr[0].mo37b(c0039h.f77a);
        for (int i8 = 0; i8 < length; i8++) {
            C0039H m84a = c0039h.m84a(abstractC4706p0Arr[i8].mo39l(mo37b));
            interfaceC0037FArr[i8] = abstractC0057aArr[i8].mo51c(m84a, c0723e, j8 - this.f125C[mo37b][i8]);
            ((List) this.f128x.get(i8)).add(new C0053W(m84a, interfaceC0037FArr[i8]));
        }
        return new C0051U(this.f123A, this.f125C[mo37b], interfaceC0037FArr);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: i */
    public final C4662M mo63i() {
        AbstractC0057a[] abstractC0057aArr = this.f127w;
        return abstractC0057aArr.length > 0 ? abstractC0057aArr[0].mo63i() : f122E;
    }

    @Override // p003A2.AbstractC0081m, p003A2.AbstractC0057a
    /* renamed from: l */
    public final void mo162l() {
        C0052V c0052v = this.f126D;
        if (c0052v != null) {
            throw c0052v;
        }
        super.mo162l();
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: o */
    public final void mo65o(InterfaceC5874I interfaceC5874I) {
        this.f288v = interfaceC5874I;
        this.f287u = AbstractC5617G.m9308n(null);
        int i8 = 0;
        while (true) {
            AbstractC0057a[] abstractC0057aArr = this.f127w;
            if (i8 >= abstractC0057aArr.length) {
                return;
            }
            m283C(Integer.valueOf(i8), abstractC0057aArr[i8]);
            i8++;
        }
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: r */
    public final void mo52r(InterfaceC0037F interfaceC0037F) {
        C0051U c0051u = (C0051U) interfaceC0037F;
        int i8 = 0;
        while (true) {
            AbstractC0057a[] abstractC0057aArr = this.f127w;
            if (i8 >= abstractC0057aArr.length) {
                return;
            }
            List list = (List) this.f128x.get(i8);
            boolean z8 = c0051u.f111n[i8];
            InterfaceC0037F[] interfaceC0037FArr = c0051u.f110m;
            InterfaceC0037F interfaceC0037F2 = z8 ? ((C0108z0) interfaceC0037FArr[i8]).f419m : interfaceC0037FArr[i8];
            int i9 = 0;
            while (true) {
                if (i9 >= list.size()) {
                    break;
                }
                if (((C0053W) list.get(i9)).f121b.equals(interfaceC0037F2)) {
                    list.remove(i9);
                    break;
                }
                i9++;
            }
            abstractC0057aArr[i8].mo52r(c0051u.f111n[i8] ? ((C0108z0) interfaceC0037FArr[i8]).f419m : interfaceC0037FArr[i8]);
            i8++;
        }
    }

    @Override // p003A2.AbstractC0081m, p003A2.AbstractC0057a
    /* renamed from: t */
    public final void mo53t() {
        super.mo53t();
        Arrays.fill(this.f129y, (Object) null);
        this.f124B = -1;
        this.f126D = null;
        ArrayList arrayList = this.f130z;
        arrayList.clear();
        Collections.addAll(arrayList, this.f127w);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: w */
    public final void mo54w(C4662M c4662m) {
        this.f127w[0].mo54w(c4662m);
    }

    @Override // p003A2.AbstractC0081m
    /* renamed from: x */
    public final C0039H mo66x(Object obj, C0039H c0039h) {
        ArrayList arrayList = this.f128x;
        List list = (List) arrayList.get(((Integer) obj).intValue());
        for (int i8 = 0; i8 < list.size(); i8++) {
            if (((C0053W) list.get(i8)).f120a.equals(c0039h)) {
                return ((C0053W) ((List) arrayList.get(0)).get(i8)).f120a;
            }
        }
        return null;
    }
}
