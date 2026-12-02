package p004A3;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import androidx.lifecycle.EnumC6223p;
import androidx.lifecycle.InterfaceC6230w;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.chromium.net.UrlRequest;
import p000A.C0013n;
import p000A.InterfaceC0011l;
import p008B.C0191F;
import p008B.C0194G0;
import p008B.C0218a;
import p008B.InterfaceC0192F0;
import p008B.RunnableC0221b0;
import p009B0.C0292i;
import p009B0.C0307x;
import p025C7.C0471c;
import p025C7.C0476h;
import p028D1.C0543o;
import p035E.C0696n0;
import p041E6.C0900B;
import p041E6.C0911j;
import p043F.C0973l;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p062H0.C1353I;
import p068H7.C1493c;
import p070I0.C1544G1;
import p070I0.C1547H1;
import p070I0.C1607h0;
import p070I0.C1621m;
import p070I0.ChoreographerFrameCallbackC1610i0;
import p070I0.ComponentCallbacks2C1581Y;
import p070I0.ComponentCallbacks2C1583Z;
import p073I3.C1757c;
import p100L4.C2792A;
import p106M1.AbstractC2997b;
import p129P.AbstractC3489c;
import p166T3.AbstractC4520u;
import p170U.C4596H;
import p174U3.C4760v;
import p176U5.AbstractC4802a;
import p180V0.AbstractC4860i;
import p180V0.C4848C;
import p180V0.C4849D;
import p180V0.C4850E;
import p180V0.C4854c;
import p180V0.C4857f;
import p180V0.C4861j;
import p180V0.C4863l;
import p180V0.C4864m;
import p180V0.C4866o;
import p180V0.C4871t;
import p180V0.C4873v;
import p180V0.C4874w;
import p180V0.C4876y;
import p180V0.InterfaceC4851F;
import p180V0.InterfaceC4875x;
import p186V6.InterfaceC5042c;
import p188W.C5133f;
import p188W.C5135g;
import p188W.C5165v;
import p188W.C5168w0;
import p188W.EnumC5156q0;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p206Y.C5707d;
import p244c1.C6454i;
import p247c4.C6491A;
import p247c4.C6496e;
import p247c4.C6502k;
import p261e0.C6928a;
import p277g0.C7365r;
import p293h7.AbstractC7635F;
import p293h7.EnumC7633E;
import p295i0.C7743v;
import p300i5.AbstractC7972S3;
import p313j7.C8947e;
import p313j7.C8954l;
import p322k7.C9528m0;
import p339m6.InterfaceFutureC10167G;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p359p0.AbstractC10543s;
import p359p0.C10523c0;
import p359p0.C10535k;
import p359p0.C10541q;
import p375q7.C10724b;
import p375q7.C10725c;
import p384s.C10812C;
import p394t1.AbstractC10906B;
import p394t1.AbstractC10914J;
import p394t1.C10924U;
import p394t1.C10925V;
import p399u.C11148B;
import p407v.C11335G;
import p407v.C11341J;
import p407v.C11388o0;
import p407v.C11398t0;
import p407v.C11400u0;
import p408v0.C11424c;
import p432y.C12010h;
import p442z0.AbstractC12295c;
import p443z1.C12320X;
import p445z3.C12363D;

/* renamed from: A3.E */
/* loaded from: classes.dex */
public final class C0113E extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f435n;

    /* renamed from: o */
    public final /* synthetic */ Object f436o;

    /* renamed from: p */
    public final /* synthetic */ Object f437p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0113E(Object obj, int i8, Object obj2) {
        super(1);
        this.f435n = i8;
        this.f436o = obj;
        this.f437p = obj2;
    }

    /* renamed from: f */
    private final Object m354f(Object obj) {
        C1607h0 c1607h0 = (C1607h0) this.f436o;
        ChoreographerFrameCallbackC1610i0 choreographerFrameCallbackC1610i0 = (ChoreographerFrameCallbackC1610i0) this.f437p;
        synchronized (c1607h0.f5641q) {
            c1607h0.f5643s.remove(choreographerFrameCallbackC1610i0);
        }
        return C0900B.f3255a;
    }

    /* renamed from: g */
    private final Object m355g(Object obj) {
        InterfaceC4851F interfaceC4851F = (InterfaceC4851F) obj;
        C6496e c6496e = (C6496e) this.f436o;
        C2792A c2792a = (C2792A) c6496e.f26225n;
        C4848C c4848c = (C4848C) this.f437p;
        synchronized (c2792a) {
            try {
                if (interfaceC4851F.mo8027b()) {
                    ((C1493c) c6496e.f26226o).m3202e(c4848c, interfaceC4851F);
                } else {
                    ((C1493c) c6496e.f26226o).m3205h(c4848c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return C0900B.f3255a;
    }

    /* renamed from: h */
    private final Object m356h(Object obj) {
        C5135g c5135g = (C5135g) this.f436o;
        Object obj2 = c5135g.f20669n;
        C5133f c5133f = (C5133f) this.f437p;
        synchronized (obj2) {
            c5135g.f20671p.remove(c5133f);
            if (c5135g.f20671p.isEmpty()) {
                c5135g.f20673r.set(0);
            }
        }
        return C0900B.f3255a;
    }

    /* renamed from: j */
    private final Object m357j(Object obj) {
        Throwable th = (Throwable) obj;
        C5168w0 c5168w0 = (C5168w0) this.f436o;
        Object obj2 = c5168w0.f20837b;
        Throwable th2 = (Throwable) this.f437p;
        synchronized (obj2) {
            if (th2 == null) {
                th2 = null;
            } else if (th != null) {
                try {
                    if (th instanceof CancellationException) {
                        th = null;
                    }
                    if (th != null) {
                        AbstractC7972S3.m13597l(th2, th);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            c5168w0.f20839d = th2;
            C9528m0 c9528m0 = c5168w0.f20853r;
            EnumC5156q0 enumC5156q0 = EnumC5156q0.f20767m;
            c9528m0.getClass();
            c9528m0.m15773k(null, enumC5156q0);
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0483  */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        AbstractC2997b mo3697h;
        ArrayList arrayList;
        int i8;
        int i9;
        C4850E c4850e;
        Object c4849d;
        C4850E c4850e2;
        Typeface m8663m;
        C0900B c0900b;
        C0900B c0900b2;
        switch (this.f435n) {
            case 0:
                C12363D c12363d = (C12363D) this.f436o;
                c12363d.getClass();
                InterfaceC6230w interfaceC6230w = (InterfaceC6230w) this.f437p;
                AbstractC5444k.m9028h(interfaceC6230w, "owner");
                if (!interfaceC6230w.equals(c12363d.f52212o)) {
                    InterfaceC6230w interfaceC6230w2 = c12363d.f52212o;
                    C1757c c1757c = c12363d.f52216s;
                    if (interfaceC6230w2 != null && (mo3697h = interfaceC6230w2.mo3697h()) != null) {
                        mo3697h.mo5286e(c1757c);
                    }
                    c12363d.f52212o = interfaceC6230w;
                    interfaceC6230w.mo3697h().mo5282a(c1757c);
                }
                return new C0112D(0);
            case 1:
                return new C0114F((InterfaceC5113U0) this.f436o, 0, (C0135i) this.f437p);
            case 2:
                C0194G0 c0194g0 = (C0194G0) this.f436o;
                int i10 = c0194g0.f685u;
                View view = (View) this.f437p;
                if (i10 == 0) {
                    WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                    RunnableC0221b0 runnableC0221b0 = c0194g0.f686v;
                    AbstractC10906B.m17745i(view, runnableC0221b0);
                    if (view.isAttachedToWindow()) {
                        view.requestApplyInsets();
                    }
                    view.addOnAttachStateChangeListener(runnableC0221b0);
                    if (Build.VERSION.SDK_INT >= 30) {
                        view.setWindowInsetsAnimationCallback(runnableC0221b0 != null ? new C10925V(runnableC0221b0) : null);
                    } else {
                        C10924U.m17790j(view, runnableC0221b0);
                    }
                }
                c0194g0.f685u++;
                return new C0114F(c0194g0, 1, view);
            case 3:
                AbstractC5444k.m9028h((IOException) obj, "it");
                C0476h c0476h = (C0476h) this.f436o;
                C0471c c0471c = (C0471c) this.f437p;
                synchronized (c0476h) {
                    c0471c.m1182d();
                }
                return C0900B.f3255a;
            case 4:
                C0696n0 c0696n0 = (C0696n0) this.f436o;
                LinkedHashSet linkedHashSet = c0696n0.f2454c;
                Object obj2 = this.f437p;
                linkedHashSet.remove(obj2);
                return new C0114F(c0696n0, 2, obj2);
            case 5:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                ArrayList arrayList2 = (ArrayList) this.f436o;
                int size = arrayList2.size();
                for (int i11 = 0; i11 < size; i11++) {
                    C0973l c0973l = (C0973l) arrayList2.get(i11);
                    if (c0973l.f3540n == Integer.MIN_VALUE) {
                        throw new IllegalArgumentException("position() should be called first");
                    }
                    List list = c0973l.f3529c;
                    int size2 = list.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        AbstractC1007U abstractC1007U = (AbstractC1007U) list.get(i12);
                        int i13 = i12 * 2;
                        int[] iArr = c0973l.f3538l;
                        long m6465j = AbstractC3489c.m6465j(iArr[i13], iArr[i13 + 1]);
                        boolean z8 = c0973l.f3535i;
                        boolean z9 = c0973l.f3536j;
                        if (z8) {
                            if (z9) {
                                arrayList = arrayList2;
                                i8 = (int) (m6465j >> 32);
                            } else {
                                arrayList = arrayList2;
                                i8 = (c0973l.f3540n - ((int) (m6465j >> 32))) - (z9 ? abstractC1007U.f3639n : abstractC1007U.f3638m);
                            }
                            m6465j = AbstractC3489c.m6465j(i8, z9 ? (c0973l.f3540n - ((int) (m6465j & 4294967295L))) - (z9 ? abstractC1007U.f3639n : abstractC1007U.f3638m) : (int) (m6465j & 4294967295L));
                        } else {
                            arrayList = arrayList2;
                        }
                        long m11110d = C6454i.m11110d(m6465j, c0973l.f3530d);
                        if (z9) {
                            AbstractC1006T.m2114j(abstractC1006T, abstractC1007U, m11110d);
                        } else {
                            AbstractC1006T.m2112h(abstractC1006T, abstractC1007U, m11110d);
                        }
                        i12++;
                        arrayList2 = arrayList;
                    }
                }
                ((InterfaceC5122Z) this.f437p).getValue();
                return C0900B.f3255a;
            case 6:
                Context context = (Context) this.f436o;
                Context applicationContext = context.getApplicationContext();
                ComponentCallbacks2C1581Y componentCallbacks2C1581Y = (ComponentCallbacks2C1581Y) this.f437p;
                applicationContext.registerComponentCallbacks(componentCallbacks2C1581Y);
                return new C0114F(context, 3, componentCallbacks2C1581Y);
            case 7:
                Context context2 = (Context) this.f436o;
                Context applicationContext2 = context2.getApplicationContext();
                ComponentCallbacks2C1583Z componentCallbacks2C1583Z = (ComponentCallbacks2C1583Z) this.f437p;
                applicationContext2.registerComponentCallbacks(componentCallbacks2C1583Z);
                return new C0114F(context2, 4, componentCallbacks2C1583Z);
            case 8:
                return m354f(obj);
            case 9:
                C1621m c1621m = (C1621m) obj;
                C1547H1 c1547h1 = (C1547H1) this.f436o;
                if (!c1547h1.f5436o) {
                    AbstractC2997b mo3697h2 = c1621m.f5660a.mo3697h();
                    C6928a c6928a = (C6928a) this.f437p;
                    c1547h1.f5438q = c6928a;
                    if (c1547h1.f5437p == null) {
                        c1547h1.f5437p = mo3697h2;
                        mo3697h2.mo5282a(c1547h1);
                    } else if (mo3697h2.mo5283b().compareTo(EnumC6223p.f24878o) >= 0) {
                        c1547h1.f5435n.m8616j(new C6928a(new C1544G1(c1547h1, c6928a, 1), true, -2000640158));
                    }
                }
                return C0900B.f3255a;
            case 10:
                ((C4596H) this.f436o).f17828a.setValue(new C0191F((C0218a) this.f437p, (InterfaceC0192F0) obj));
                return C0900B.f3255a;
            case 11:
                Throwable th = (Throwable) obj;
                if (th instanceof C4760v) {
                    ((AbstractC4520u) this.f436o).f17474c.compareAndSet(-256, ((C4760v) th).f18830m);
                }
                ((InterfaceFutureC10167G) this.f437p).cancel(false);
                return C0900B.f3255a;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) obj;
                C4861j c4861j = (C4861j) this.f436o;
                C4866o c4866o = c4861j.f19453d;
                c4866o.getClass();
                C4848C c4848c = (C4848C) this.f437p;
                AbstractC4860i abstractC4860i = c4848c.f19423a;
                boolean z10 = abstractC4860i instanceof C4863l;
                int i14 = c4848c.f19425c;
                C4871t c4871t = c4848c.f19424b;
                if (z10) {
                    List list2 = ((C4863l) abstractC4860i).f19458p;
                    ArrayList arrayList3 = new ArrayList(list2.size());
                    int size3 = list2.size();
                    for (int i15 = 0; i15 < size3; i15++) {
                        Object obj3 = list2.get(i15);
                        if (AbstractC5444k.m9023c(((C4876y) obj3).m8036b(), c4871t) && i14 == 0) {
                            arrayList3.add(obj3);
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        ArrayList arrayList4 = new ArrayList(list2.size());
                        int size4 = list2.size();
                        for (int i16 = 0; i16 < size4; i16++) {
                            Object obj4 = list2.get(i16);
                            ((C4876y) obj4).getClass();
                            if (i14 == 0) {
                                arrayList4.add(obj4);
                            }
                        }
                        if (!arrayList4.isEmpty()) {
                            list2 = arrayList4;
                        }
                        List list3 = list2;
                        int compareTo = c4871t.compareTo(C4871t.f19467n);
                        int i17 = c4871t.f19477m;
                        if (compareTo < 0) {
                            int size5 = list3.size();
                            C4871t c4871t2 = null;
                            C4871t c4871t3 = null;
                            int i18 = 0;
                            while (true) {
                                if (i18 < size5) {
                                    C4871t m8036b = ((C4876y) list3.get(i18)).m8036b();
                                    int m9029i = AbstractC5444k.m9029i(m8036b.f19477m, i17);
                                    int i19 = size5;
                                    int i20 = m8036b.f19477m;
                                    if (m9029i < 0) {
                                        if (c4871t2 == null || AbstractC5444k.m9029i(i20, c4871t2.f19477m) > 0) {
                                            c4871t2 = m8036b;
                                        }
                                    } else if (AbstractC5444k.m9029i(i20, i17) <= 0) {
                                        c4871t2 = m8036b;
                                        c4871t3 = c4871t2;
                                    } else if (c4871t3 == null || AbstractC5444k.m9029i(i20, c4871t3.f19477m) < 0) {
                                        c4871t3 = m8036b;
                                    }
                                    i18++;
                                    size5 = i19;
                                }
                            }
                            if (c4871t2 == null) {
                                c4871t2 = c4871t3;
                            }
                            arrayList3 = new ArrayList(list3.size());
                            int size6 = list3.size();
                            for (int i21 = 0; i21 < size6; i21++) {
                                Object obj5 = list3.get(i21);
                                if (AbstractC5444k.m9023c(((C4876y) obj5).m8036b(), c4871t2)) {
                                    arrayList3.add(obj5);
                                }
                            }
                        } else {
                            C4871t c4871t4 = C4871t.f19468o;
                            if (c4871t.compareTo(c4871t4) > 0) {
                                int size7 = list3.size();
                                int i22 = 0;
                                C4871t c4871t5 = null;
                                C4871t c4871t6 = null;
                                while (true) {
                                    if (i22 < size7) {
                                        C4871t m8036b2 = ((C4876y) list3.get(i22)).m8036b();
                                        int m9029i2 = AbstractC5444k.m9029i(m8036b2.f19477m, i17);
                                        int i23 = size7;
                                        int i24 = m8036b2.f19477m;
                                        if (m9029i2 < 0) {
                                            if (c4871t5 == null || AbstractC5444k.m9029i(i24, c4871t5.f19477m) > 0) {
                                                c4871t5 = m8036b2;
                                            }
                                        } else if (AbstractC5444k.m9029i(i24, i17) <= 0) {
                                            c4871t5 = m8036b2;
                                            c4871t6 = c4871t5;
                                        } else if (c4871t6 == null || AbstractC5444k.m9029i(i24, c4871t6.f19477m) < 0) {
                                            c4871t6 = m8036b2;
                                        }
                                        i22++;
                                        size7 = i23;
                                    }
                                }
                                if (c4871t6 != null) {
                                    c4871t5 = c4871t6;
                                }
                                arrayList3 = new ArrayList(list3.size());
                                int size8 = list3.size();
                                for (int i25 = 0; i25 < size8; i25++) {
                                    Object obj6 = list3.get(i25);
                                    if (AbstractC5444k.m9023c(((C4876y) obj6).m8036b(), c4871t5)) {
                                        arrayList3.add(obj6);
                                    }
                                }
                            } else {
                                int size9 = list3.size();
                                int i26 = 0;
                                C4871t c4871t7 = null;
                                C4871t c4871t8 = null;
                                while (true) {
                                    if (i26 < size9) {
                                        C4871t m8036b3 = ((C4876y) list3.get(i26)).m8036b();
                                        int i27 = size9;
                                        int i28 = i26;
                                        if (AbstractC5444k.m9029i(m8036b3.f19477m, c4871t4.f19477m) <= 0) {
                                            int i29 = m8036b3.f19477m;
                                            if (AbstractC5444k.m9029i(i29, i17) < 0) {
                                                if (c4871t7 == null || AbstractC5444k.m9029i(i29, c4871t7.f19477m) > 0) {
                                                    c4871t7 = m8036b3;
                                                }
                                            } else if (AbstractC5444k.m9029i(i29, i17) <= 0) {
                                                c4871t7 = m8036b3;
                                                c4871t8 = c4871t7;
                                            } else if (c4871t8 == null || AbstractC5444k.m9029i(i29, c4871t8.f19477m) < 0) {
                                                c4871t8 = m8036b3;
                                            }
                                        }
                                        i26 = i28 + 1;
                                        size9 = i27;
                                    }
                                }
                                if (c4871t8 != null) {
                                    c4871t7 = c4871t8;
                                }
                                ArrayList arrayList5 = new ArrayList(list3.size());
                                int size10 = list3.size();
                                for (int i30 = 0; i30 < size10; i30++) {
                                    Object obj7 = list3.get(i30);
                                    if (AbstractC5444k.m9023c(((C4876y) obj7).m8036b(), c4871t7)) {
                                        arrayList5.add(obj7);
                                    }
                                }
                                if (arrayList5.isEmpty()) {
                                    C4871t c4871t9 = C4871t.f19468o;
                                    int size11 = list3.size();
                                    int i31 = 0;
                                    C4871t c4871t10 = null;
                                    C4871t c4871t11 = null;
                                    while (true) {
                                        if (i31 < size11) {
                                            C4871t m8036b4 = ((C4876y) list3.get(i31)).m8036b();
                                            int i32 = size11;
                                            if (c4871t9 != null) {
                                                i9 = i31;
                                                if (AbstractC5444k.m9029i(m8036b4.f19477m, c4871t9.f19477m) < 0) {
                                                    continue;
                                                    i31 = i9 + 1;
                                                    size11 = i32;
                                                }
                                            } else {
                                                i9 = i31;
                                            }
                                            int m9029i3 = AbstractC5444k.m9029i(m8036b4.f19477m, i17);
                                            int i33 = m8036b4.f19477m;
                                            if (m9029i3 < 0) {
                                                if (c4871t10 == null || AbstractC5444k.m9029i(i33, c4871t10.f19477m) > 0) {
                                                    c4871t10 = m8036b4;
                                                }
                                            } else if (AbstractC5444k.m9029i(i33, i17) <= 0) {
                                                c4871t10 = m8036b4;
                                                c4871t11 = c4871t10;
                                            } else if (c4871t11 == null || AbstractC5444k.m9029i(i33, c4871t11.f19477m) < 0) {
                                                c4871t11 = m8036b4;
                                            }
                                            i31 = i9 + 1;
                                            size11 = i32;
                                        }
                                    }
                                    if (c4871t11 != null) {
                                        c4871t10 = c4871t11;
                                    }
                                    arrayList3 = new ArrayList(list3.size());
                                    int size12 = list3.size();
                                    for (int i34 = 0; i34 < size12; i34++) {
                                        Object obj8 = list3.get(i34);
                                        if (AbstractC5444k.m9023c(((C4876y) obj8).m8036b(), c4871t10)) {
                                            arrayList3.add(obj8);
                                        }
                                    }
                                } else {
                                    arrayList3 = arrayList5;
                                }
                            }
                        }
                    }
                    C6491A c6491a = c4866o.f19462a;
                    C0543o c0543o = c4861j.f19450a;
                    C0911j m7931b = AbstractC4802a.m7931b(arrayList3, c4848c, c6491a, c0543o, c4861j.f19455f);
                    List list4 = (List) m7931b.f3268m;
                    Object obj9 = m7931b.f3269n;
                    if (list4 == null) {
                        c4849d = new C4850E(obj9, true);
                        c4850e = null;
                    } else {
                        C4854c c4854c = new C4854c(list4, obj9, c4848c, c4866o.f19462a, interfaceC5042c, c0543o);
                        c4850e = null;
                        AbstractC7635F.m13243x(c4866o.f19463b, null, EnumC7633E.f31446p, new C4864m(c4854c, null), 1);
                        c4849d = new C4849D(c4854c);
                    }
                } else {
                    c4849d = null;
                    c4850e = null;
                }
                if (c4849d != null) {
                    return c4849d;
                }
                C0307x c0307x = c4861j.f19454e;
                c0307x.getClass();
                boolean z11 = abstractC4860i == null ? true : abstractC4860i instanceof C4857f;
                InterfaceC4875x interfaceC4875x = (InterfaceC4875x) c0307x.f990n;
                if (z11) {
                    m8663m = interfaceC4875x.mo5121m(i14, c4871t);
                } else if (abstractC4860i instanceof C4873v) {
                    m8663m = interfaceC4875x.mo5120e((C4873v) abstractC4860i, c4871t, i14);
                } else {
                    if (!(abstractC4860i instanceof C4874w)) {
                        c4850e2 = c4850e;
                        if (c4850e2 == null) {
                            return c4850e2;
                        }
                        throw new IllegalStateException("Could not load font");
                    }
                    m8663m = ((C4874w) abstractC4860i).m8034a().m8663m();
                }
                c4850e2 = new C4850E(m8663m, true);
                if (c4850e2 == null) {
                }
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return m355g(obj);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return m356h(obj);
            case AbstractC12295c.f51960e /* 15 */:
                return m357j(obj);
            case 16:
                ((C5165v) this.f436o).m8630x(obj);
                C10812C c10812c = (C10812C) this.f437p;
                if (c10812c != null) {
                    c10812c.m17351a(obj);
                }
                return C0900B.f3255a;
            case 17:
                AbstractC1006T abstractC1006T2 = (AbstractC1006T) obj;
                float f8 = ((C7743v) this.f437p).f31646z;
                AbstractC1007U abstractC1007U2 = (AbstractC1007U) this.f436o;
                abstractC1006T2.getClass();
                long m6465j2 = AbstractC3489c.m6465j(0, 0);
                AbstractC1006T.m2107a(abstractC1006T2, abstractC1007U2);
                abstractC1007U2.mo2119e0(C6454i.m11110d(m6465j2, abstractC1007U2.f3642q), f8, null);
                return C0900B.f3255a;
            case 18:
                AbstractC1006T.m2113i((AbstractC1006T) obj, (AbstractC1007U) this.f436o, 0, 0, ((C10541q) this.f437p).f44707z, 4);
                return C0900B.f3255a;
            case 19:
                AbstractC1006T.m2113i((AbstractC1006T) obj, (AbstractC1007U) this.f436o, 0, 0, ((C10523c0) this.f437p).f44675K, 4);
                return C0900B.f3255a;
            case 20:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C10725c.f45663h;
                ((C10724b) this.f437p).getClass();
                C10725c c10725c = (C10725c) this.f436o;
                atomicReferenceFieldUpdater.set(c10725c, null);
                c10725c.m17201f(null);
                return C0900B.f3255a;
            case 21:
                AbstractC1006T abstractC1006T3 = (AbstractC1006T) obj;
                float m8386f = ((C11148B) this.f437p).f47454c.m8386f();
                AbstractC1007U abstractC1007U3 = (AbstractC1007U) this.f436o;
                abstractC1006T3.getClass();
                long m6465j3 = AbstractC3489c.m6465j(0, 0);
                AbstractC1006T.m2107a(abstractC1006T3, abstractC1007U3);
                abstractC1007U3.mo2119e0(C6454i.m11110d(m6465j3, abstractC1007U3.f3642q), m8386f, null);
                return C0900B.f3255a;
            case 22:
                C11341J c11341j = (C11341J) this.f436o;
                C5707d c5707d = c11341j.f48108a;
                C11335G c11335g = (C11335G) this.f437p;
                c5707d.m9502b(c11335g);
                c11341j.f48109b.setValue(Boolean.TRUE);
                return new C0114F(c11341j, 6, c11335g);
            case 23:
                AbstractC7635F.m13243x((C10207e) this.f436o, null, EnumC7633E.f31446p, new C11398t0((C11400u0) this.f437p, null), 1);
                return new C0112D(1);
            case 24:
                C11400u0 c11400u0 = (C11400u0) this.f436o;
                C7365r c7365r = c11400u0.f48383j;
                C11400u0 c11400u02 = (C11400u0) this.f437p;
                c7365r.add(c11400u02);
                return new C0114F(c11400u0, 7, c11400u02);
            case 25:
                return new C0114F((C11400u0) this.f436o, 8, (C11388o0) this.f437p);
            case 26:
                C1353I c1353i = (C1353I) obj;
                c1353i.m2900a();
                AbstractC10303E.m16455i(c1353i, (C10535k) this.f436o, (AbstractC10543s) this.f437p, 0.0f, null, 60);
                return C0900B.f3255a;
            case 27:
                ((C0013n) this.f436o).m8c((InterfaceC0011l) this.f437p);
                return C0900B.f3255a;
            case 28:
                ((C0292i) this.f436o).f952a.m9513m((C12010h) this.f437p);
                return C0900B.f3255a;
            default:
                Throwable th2 = (Throwable) obj;
                ((C11424c) this.f436o).mo350c(th2);
                C6502k c6502k = (C6502k) this.f437p;
                ((C8947e) c6502k.f26239o).m14932h(th2, false);
                do {
                    Object m14951a = C8954l.m14951a(((C8947e) c6502k.f26239o).mo14940p());
                    c0900b = C0900B.f3255a;
                    if (m14951a != null) {
                        ((C12320X) m14951a).f52067b.m13318n0(th2 == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th2);
                        c0900b2 = c0900b;
                    } else {
                        c0900b2 = null;
                    }
                } while (c0900b2 != null);
                return c0900b;
        }
    }
}
