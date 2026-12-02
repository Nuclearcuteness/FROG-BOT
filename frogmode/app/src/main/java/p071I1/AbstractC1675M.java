package p071I1;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C6208c0;
import androidx.lifecycle.EnumC6223p;
import com.anilili.MainActivity;
import com.frogmode.skeleton.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p002A1.C0027a;
import p008B.AbstractC0203L;
import p034D7.RunnableC0642c;
import p070I0.C1525A0;
import p073I3.C1760f;
import p079J1.AbstractC1900d;
import p095L.C2770w;
import p106M1.C2996a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p195W6.C5438e;
import p247c4.C6491A;
import p247c4.C6494c;
import p247c4.C6507p;
import p251d.C6786J;
import p251d.C6801k;
import p276g.C7337h;
import p304j$.util.DesugarCollections;
import p307j1.C8896h;
import p307j1.C8909u;
import p349o.AbstractC10303E;
import p386s1.InterfaceC10871a;

/* renamed from: I1.M */
/* loaded from: classes.dex */
public abstract class AbstractC1675M {

    /* renamed from: A */
    public final C1668F f5855A;

    /* renamed from: B */
    public final C0027a f5856B;

    /* renamed from: C */
    public C7337h f5857C;

    /* renamed from: D */
    public C7337h f5858D;

    /* renamed from: E */
    public C7337h f5859E;

    /* renamed from: F */
    public ArrayDeque f5860F;

    /* renamed from: G */
    public boolean f5861G;

    /* renamed from: H */
    public boolean f5862H;

    /* renamed from: I */
    public boolean f5863I;

    /* renamed from: J */
    public boolean f5864J;

    /* renamed from: K */
    public boolean f5865K;

    /* renamed from: L */
    public ArrayList f5866L;

    /* renamed from: M */
    public ArrayList f5867M;

    /* renamed from: N */
    public ArrayList f5868N;

    /* renamed from: O */
    public C1679Q f5869O;

    /* renamed from: P */
    public final RunnableC0642c f5870P;

    /* renamed from: b */
    public boolean f5872b;

    /* renamed from: e */
    public ArrayList f5875e;

    /* renamed from: g */
    public C6786J f5877g;

    /* renamed from: j */
    public final C1666D f5880j;

    /* renamed from: n */
    public final ArrayList f5884n;

    /* renamed from: o */
    public final C6494c f5885o;

    /* renamed from: p */
    public final CopyOnWriteArrayList f5886p;

    /* renamed from: q */
    public final C1664B f5887q;

    /* renamed from: r */
    public final C1664B f5888r;

    /* renamed from: s */
    public final C1664B f5889s;

    /* renamed from: t */
    public final C1664B f5890t;

    /* renamed from: u */
    public final C1667E f5891u;

    /* renamed from: v */
    public int f5892v;

    /* renamed from: w */
    public C1713x f5893w;

    /* renamed from: x */
    public AbstractC4759u f5894x;

    /* renamed from: y */
    public AbstractComponentCallbacksC1710u f5895y;

    /* renamed from: z */
    public AbstractComponentCallbacksC1710u f5896z;

    /* renamed from: a */
    public final ArrayList f5871a = new ArrayList();

    /* renamed from: c */
    public final C6507p f5873c = new C6507p(1);

    /* renamed from: d */
    public ArrayList f5874d = new ArrayList();

    /* renamed from: f */
    public final LayoutInflaterFactory2C1663A f5876f = new LayoutInflaterFactory2C1663A(this);

    /* renamed from: h */
    public C1688a f5878h = null;

    /* renamed from: i */
    public boolean f5879i = false;

    /* renamed from: k */
    public final AtomicInteger f5881k = new AtomicInteger();

    /* renamed from: l */
    public final Map f5882l = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: m */
    public final Map f5883m = DesugarCollections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v16, types: [I1.B] */
    /* JADX WARN: Type inference failed for: r0v17, types: [I1.B] */
    /* JADX WARN: Type inference failed for: r0v18, types: [I1.B] */
    /* JADX WARN: Type inference failed for: r0v19, types: [I1.B] */
    public AbstractC1675M() {
        final int i8 = 0;
        this.f5880j = new C1666D(i8, this);
        DesugarCollections.synchronizedMap(new HashMap());
        this.f5884n = new ArrayList();
        this.f5885o = new C6494c(this);
        this.f5886p = new CopyOnWriteArrayList();
        this.f5887q = new InterfaceC10871a(this) { // from class: I1.B

            /* renamed from: b */
            public final /* synthetic */ AbstractC1675M f5840b;

            {
                this.f5840b = this;
            }

            @Override // p386s1.InterfaceC10871a
            public final void accept(Object obj) {
                switch (i8) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        AbstractC1675M abstractC1675M = this.f5840b;
                        if (abstractC1675M.m3623L()) {
                            abstractC1675M.m3648i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        AbstractC1675M abstractC1675M2 = this.f5840b;
                        if (abstractC1675M2.m3623L() && num.intValue() == 80) {
                            abstractC1675M2.m3652m(false);
                            break;
                        }
                        break;
                    case 2:
                        C8896h c8896h = (C8896h) obj;
                        AbstractC1675M abstractC1675M3 = this.f5840b;
                        if (abstractC1675M3.m3623L()) {
                            c8896h.getClass();
                            abstractC1675M3.m3653n(false);
                            break;
                        }
                        break;
                    default:
                        C8909u c8909u = (C8909u) obj;
                        AbstractC1675M abstractC1675M4 = this.f5840b;
                        if (abstractC1675M4.m3623L()) {
                            c8909u.getClass();
                            abstractC1675M4.m3658s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i9 = 1;
        this.f5888r = new InterfaceC10871a(this) { // from class: I1.B

            /* renamed from: b */
            public final /* synthetic */ AbstractC1675M f5840b;

            {
                this.f5840b = this;
            }

            @Override // p386s1.InterfaceC10871a
            public final void accept(Object obj) {
                switch (i9) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        AbstractC1675M abstractC1675M = this.f5840b;
                        if (abstractC1675M.m3623L()) {
                            abstractC1675M.m3648i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        AbstractC1675M abstractC1675M2 = this.f5840b;
                        if (abstractC1675M2.m3623L() && num.intValue() == 80) {
                            abstractC1675M2.m3652m(false);
                            break;
                        }
                        break;
                    case 2:
                        C8896h c8896h = (C8896h) obj;
                        AbstractC1675M abstractC1675M3 = this.f5840b;
                        if (abstractC1675M3.m3623L()) {
                            c8896h.getClass();
                            abstractC1675M3.m3653n(false);
                            break;
                        }
                        break;
                    default:
                        C8909u c8909u = (C8909u) obj;
                        AbstractC1675M abstractC1675M4 = this.f5840b;
                        if (abstractC1675M4.m3623L()) {
                            c8909u.getClass();
                            abstractC1675M4.m3658s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i10 = 2;
        this.f5889s = new InterfaceC10871a(this) { // from class: I1.B

            /* renamed from: b */
            public final /* synthetic */ AbstractC1675M f5840b;

            {
                this.f5840b = this;
            }

            @Override // p386s1.InterfaceC10871a
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        AbstractC1675M abstractC1675M = this.f5840b;
                        if (abstractC1675M.m3623L()) {
                            abstractC1675M.m3648i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        AbstractC1675M abstractC1675M2 = this.f5840b;
                        if (abstractC1675M2.m3623L() && num.intValue() == 80) {
                            abstractC1675M2.m3652m(false);
                            break;
                        }
                        break;
                    case 2:
                        C8896h c8896h = (C8896h) obj;
                        AbstractC1675M abstractC1675M3 = this.f5840b;
                        if (abstractC1675M3.m3623L()) {
                            c8896h.getClass();
                            abstractC1675M3.m3653n(false);
                            break;
                        }
                        break;
                    default:
                        C8909u c8909u = (C8909u) obj;
                        AbstractC1675M abstractC1675M4 = this.f5840b;
                        if (abstractC1675M4.m3623L()) {
                            c8909u.getClass();
                            abstractC1675M4.m3658s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i11 = 3;
        this.f5890t = new InterfaceC10871a(this) { // from class: I1.B

            /* renamed from: b */
            public final /* synthetic */ AbstractC1675M f5840b;

            {
                this.f5840b = this;
            }

            @Override // p386s1.InterfaceC10871a
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        AbstractC1675M abstractC1675M = this.f5840b;
                        if (abstractC1675M.m3623L()) {
                            abstractC1675M.m3648i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        AbstractC1675M abstractC1675M2 = this.f5840b;
                        if (abstractC1675M2.m3623L() && num.intValue() == 80) {
                            abstractC1675M2.m3652m(false);
                            break;
                        }
                        break;
                    case 2:
                        C8896h c8896h = (C8896h) obj;
                        AbstractC1675M abstractC1675M3 = this.f5840b;
                        if (abstractC1675M3.m3623L()) {
                            c8896h.getClass();
                            abstractC1675M3.m3653n(false);
                            break;
                        }
                        break;
                    default:
                        C8909u c8909u = (C8909u) obj;
                        AbstractC1675M abstractC1675M4 = this.f5840b;
                        if (abstractC1675M4.m3623L()) {
                            c8909u.getClass();
                            abstractC1675M4.m3658s(false);
                            break;
                        }
                        break;
                }
            }
        };
        this.f5891u = new C1667E(this);
        this.f5892v = -1;
        this.f5855A = new C1668F(this);
        this.f5856B = new C0027a(12);
        this.f5860F = new ArrayDeque();
        this.f5870P = new RunnableC0642c(3, this);
    }

    /* renamed from: E */
    public static HashSet m3609E(C1688a c1688a) {
        HashSet hashSet = new HashSet();
        for (int i8 = 0; i8 < c1688a.f5954a.size(); i8++) {
            AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = ((C1683V) c1688a.f5954a.get(i8)).f5935b;
            if (abstractComponentCallbacksC1710u != null && c1688a.f5960g) {
                hashSet.add(abstractComponentCallbacksC1710u);
            }
        }
        return hashSet;
    }

    /* renamed from: J */
    public static boolean m3610J(int i8) {
        return Log.isLoggable("FragmentManager", i8);
    }

    /* renamed from: K */
    public static boolean m3611K(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        abstractComponentCallbacksC1710u.getClass();
        ArrayList m11382n = abstractComponentCallbacksC1710u.f6049H.f5873c.m11382n();
        int size = m11382n.size();
        boolean z8 = false;
        int i8 = 0;
        while (i8 < size) {
            Object obj = m11382n.get(i8);
            i8++;
            AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u2 = (AbstractComponentCallbacksC1710u) obj;
            if (abstractComponentCallbacksC1710u2 != null) {
                z8 = m3611K(abstractComponentCallbacksC1710u2);
            }
            if (z8) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: M */
    public static boolean m3612M(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        if (abstractComponentCallbacksC1710u == null) {
            return true;
        }
        if (abstractComponentCallbacksC1710u.f6057P) {
            return abstractComponentCallbacksC1710u.f6047F == null || m3612M(abstractComponentCallbacksC1710u.f6050I);
        }
        return false;
    }

    /* renamed from: N */
    public static boolean m3613N(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        if (abstractComponentCallbacksC1710u == null) {
            return true;
        }
        AbstractC1675M abstractC1675M = abstractComponentCallbacksC1710u.f6047F;
        return abstractComponentCallbacksC1710u.equals(abstractC1675M.f5896z) && m3613N(abstractC1675M.f5895y);
    }

    /* renamed from: b0 */
    public static void m3614b0(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        if (m3610J(2)) {
            Log.v("FragmentManager", "show: " + abstractComponentCallbacksC1710u);
        }
        if (abstractComponentCallbacksC1710u.f6054M) {
            abstractComponentCallbacksC1710u.f6054M = false;
            abstractComponentCallbacksC1710u.f6063V = !abstractComponentCallbacksC1710u.f6063V;
        }
    }

    /* renamed from: A */
    public final boolean m3615A(boolean z8) {
        boolean z9;
        C1688a c1688a;
        m3665z(z8);
        if (!this.f5879i && (c1688a = this.f5878h) != null) {
            c1688a.f5971r = false;
            c1688a.m3708d();
            if (m3610J(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f5878h + " as part of execPendingActions for actions " + this.f5871a);
            }
            this.f5878h.m3709e(false, false);
            this.f5871a.add(0, this.f5878h);
            ArrayList arrayList = this.f5878h.f5954a;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = ((C1683V) obj).f5935b;
                if (abstractComponentCallbacksC1710u != null) {
                    abstractComponentCallbacksC1710u.f6086y = false;
                }
            }
            this.f5878h = null;
        }
        boolean z10 = false;
        while (true) {
            ArrayList arrayList2 = this.f5866L;
            ArrayList arrayList3 = this.f5867M;
            synchronized (this.f5871a) {
                if (this.f5871a.isEmpty()) {
                    z9 = false;
                } else {
                    try {
                        int size2 = this.f5871a.size();
                        z9 = false;
                        for (int i9 = 0; i9 < size2; i9++) {
                            z9 |= ((InterfaceC1672J) this.f5871a.get(i9)).mo3608a(arrayList2, arrayList3);
                        }
                    } finally {
                    }
                }
            }
            if (!z9) {
                m3644e0();
                m3661v();
                ((HashMap) this.f5873c.f26250b).values().removeAll(Collections.singleton(null));
                return z10;
            }
            z10 = true;
            this.f5872b = true;
            try {
                m3629T(this.f5866L, this.f5867M);
            } finally {
                m3641d();
            }
        }
    }

    /* renamed from: B */
    public final void m3616B(ArrayList arrayList, ArrayList arrayList2, int i8, int i9) {
        int i10;
        boolean z8;
        int i11;
        boolean z9;
        int i12;
        boolean z10;
        int i13;
        int i14;
        int i15;
        int i16 = i8;
        boolean z11 = ((C1688a) arrayList.get(i16)).f5968o;
        ArrayList arrayList3 = this.f5868N;
        if (arrayList3 == null) {
            this.f5868N = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.f5868N;
        C6507p c6507p = this.f5873c;
        arrayList4.addAll(c6507p.m11383o());
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5896z;
        int i17 = i16;
        boolean z12 = false;
        while (true) {
            int i18 = 1;
            if (i17 >= i9) {
                boolean z13 = z11;
                boolean z14 = z12;
                this.f5868N.clear();
                if (!z13 && this.f5892v >= 1) {
                    for (int i19 = i16; i19 < i9; i19++) {
                        ArrayList arrayList5 = ((C1688a) arrayList.get(i19)).f5954a;
                        int size = arrayList5.size();
                        int i20 = 0;
                        while (i20 < size) {
                            Object obj = arrayList5.get(i20);
                            i20++;
                            AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u2 = ((C1683V) obj).f5935b;
                            if (abstractComponentCallbacksC1710u2 != null && abstractComponentCallbacksC1710u2.f6047F != null) {
                                c6507p.m11385q(m3646g(abstractComponentCallbacksC1710u2));
                            }
                        }
                    }
                }
                int i21 = i16;
                while (i21 < i9) {
                    C1688a c1688a = (C1688a) arrayList.get(i21);
                    if (((Boolean) arrayList2.get(i21)).booleanValue()) {
                        c1688a.m3707c(-1);
                        ArrayList arrayList6 = c1688a.f5954a;
                        boolean z15 = true;
                        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
                            C1683V c1683v = (C1683V) arrayList6.get(size2);
                            AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u3 = c1683v.f5935b;
                            if (abstractComponentCallbacksC1710u3 != null) {
                                if (abstractComponentCallbacksC1710u3.f6062U != null) {
                                    abstractComponentCallbacksC1710u3.m3748f().f6031a = z15;
                                }
                                int i22 = c1688a.f5959f;
                                int i23 = 8194;
                                if (i22 != 4097) {
                                    if (i22 != 8194) {
                                        i23 = 4100;
                                        if (i22 != 8197) {
                                            i23 = i22 != 4099 ? i22 != 4100 ? 0 : 8197 : 4099;
                                        }
                                    } else {
                                        i23 = 4097;
                                    }
                                }
                                if (abstractComponentCallbacksC1710u3.f6062U != null || i23 != 0) {
                                    abstractComponentCallbacksC1710u3.m3748f();
                                    abstractComponentCallbacksC1710u3.f6062U.f6036f = i23;
                                }
                                abstractComponentCallbacksC1710u3.m3748f();
                                abstractComponentCallbacksC1710u3.f6062U.getClass();
                            }
                            int i24 = c1683v.f5934a;
                            AbstractC1675M abstractC1675M = c1688a.f5970q;
                            switch (i24) {
                                case 1:
                                    abstractComponentCallbacksC1710u3.m3746C(c1683v.f5937d, c1683v.f5938e, c1683v.f5939f, c1683v.f5940g);
                                    z15 = true;
                                    abstractC1675M.m3633X(abstractComponentCallbacksC1710u3, true);
                                    abstractC1675M.m3628S(abstractComponentCallbacksC1710u3);
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + c1683v.f5934a);
                                case 3:
                                    abstractComponentCallbacksC1710u3.m3746C(c1683v.f5937d, c1683v.f5938e, c1683v.f5939f, c1683v.f5940g);
                                    abstractC1675M.m3636a(abstractComponentCallbacksC1710u3);
                                    z15 = true;
                                case 4:
                                    abstractComponentCallbacksC1710u3.m3746C(c1683v.f5937d, c1683v.f5938e, c1683v.f5939f, c1683v.f5940g);
                                    abstractC1675M.getClass();
                                    m3614b0(abstractComponentCallbacksC1710u3);
                                    z15 = true;
                                case 5:
                                    abstractComponentCallbacksC1710u3.m3746C(c1683v.f5937d, c1683v.f5938e, c1683v.f5939f, c1683v.f5940g);
                                    abstractC1675M.m3633X(abstractComponentCallbacksC1710u3, true);
                                    abstractC1675M.m3622I(abstractComponentCallbacksC1710u3);
                                    z15 = true;
                                case 6:
                                    abstractComponentCallbacksC1710u3.m3746C(c1683v.f5937d, c1683v.f5938e, c1683v.f5939f, c1683v.f5940g);
                                    abstractC1675M.m3639c(abstractComponentCallbacksC1710u3);
                                    z15 = true;
                                case 7:
                                    abstractComponentCallbacksC1710u3.m3746C(c1683v.f5937d, c1683v.f5938e, c1683v.f5939f, c1683v.f5940g);
                                    abstractC1675M.m3633X(abstractComponentCallbacksC1710u3, true);
                                    abstractC1675M.m3647h(abstractComponentCallbacksC1710u3);
                                    z15 = true;
                                case 8:
                                    abstractC1675M.m3635Z(null);
                                    z15 = true;
                                case 9:
                                    abstractC1675M.m3635Z(abstractComponentCallbacksC1710u3);
                                    z15 = true;
                                case 10:
                                    abstractC1675M.m3634Y(abstractComponentCallbacksC1710u3, c1683v.f5941h);
                                    z15 = true;
                            }
                        }
                    } else {
                        c1688a.m3707c(1);
                        ArrayList arrayList7 = c1688a.f5954a;
                        int size3 = arrayList7.size();
                        int i25 = 0;
                        while (i25 < size3) {
                            C1683V c1683v2 = (C1683V) arrayList7.get(i25);
                            AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u4 = c1683v2.f5935b;
                            if (abstractComponentCallbacksC1710u4 != null) {
                                if (abstractComponentCallbacksC1710u4.f6062U != null) {
                                    abstractComponentCallbacksC1710u4.m3748f().f6031a = false;
                                }
                                int i26 = c1688a.f5959f;
                                if (abstractComponentCallbacksC1710u4.f6062U != null || i26 != 0) {
                                    abstractComponentCallbacksC1710u4.m3748f();
                                    abstractComponentCallbacksC1710u4.f6062U.f6036f = i26;
                                }
                                abstractComponentCallbacksC1710u4.m3748f();
                                abstractComponentCallbacksC1710u4.f6062U.getClass();
                            }
                            int i27 = c1683v2.f5934a;
                            AbstractC1675M abstractC1675M2 = c1688a.f5970q;
                            switch (i27) {
                                case 1:
                                    i10 = i21;
                                    abstractComponentCallbacksC1710u4.m3746C(c1683v2.f5937d, c1683v2.f5938e, c1683v2.f5939f, c1683v2.f5940g);
                                    abstractC1675M2.m3633X(abstractComponentCallbacksC1710u4, false);
                                    abstractC1675M2.m3636a(abstractComponentCallbacksC1710u4);
                                    i25++;
                                    i21 = i10;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + c1683v2.f5934a);
                                case 3:
                                    i10 = i21;
                                    abstractComponentCallbacksC1710u4.m3746C(c1683v2.f5937d, c1683v2.f5938e, c1683v2.f5939f, c1683v2.f5940g);
                                    abstractC1675M2.m3628S(abstractComponentCallbacksC1710u4);
                                    i25++;
                                    i21 = i10;
                                case 4:
                                    i10 = i21;
                                    abstractComponentCallbacksC1710u4.m3746C(c1683v2.f5937d, c1683v2.f5938e, c1683v2.f5939f, c1683v2.f5940g);
                                    abstractC1675M2.m3622I(abstractComponentCallbacksC1710u4);
                                    i25++;
                                    i21 = i10;
                                case 5:
                                    i10 = i21;
                                    abstractComponentCallbacksC1710u4.m3746C(c1683v2.f5937d, c1683v2.f5938e, c1683v2.f5939f, c1683v2.f5940g);
                                    abstractC1675M2.m3633X(abstractComponentCallbacksC1710u4, false);
                                    m3614b0(abstractComponentCallbacksC1710u4);
                                    i25++;
                                    i21 = i10;
                                case 6:
                                    i10 = i21;
                                    abstractComponentCallbacksC1710u4.m3746C(c1683v2.f5937d, c1683v2.f5938e, c1683v2.f5939f, c1683v2.f5940g);
                                    abstractC1675M2.m3647h(abstractComponentCallbacksC1710u4);
                                    i25++;
                                    i21 = i10;
                                case 7:
                                    i10 = i21;
                                    abstractComponentCallbacksC1710u4.m3746C(c1683v2.f5937d, c1683v2.f5938e, c1683v2.f5939f, c1683v2.f5940g);
                                    abstractC1675M2.m3633X(abstractComponentCallbacksC1710u4, false);
                                    abstractC1675M2.m3639c(abstractComponentCallbacksC1710u4);
                                    i25++;
                                    i21 = i10;
                                case 8:
                                    abstractC1675M2.m3635Z(abstractComponentCallbacksC1710u4);
                                    i10 = i21;
                                    i25++;
                                    i21 = i10;
                                case 9:
                                    abstractC1675M2.m3635Z(null);
                                    i10 = i21;
                                    i25++;
                                    i21 = i10;
                                case 10:
                                    abstractC1675M2.m3634Y(abstractComponentCallbacksC1710u4, c1683v2.f5942i);
                                    i10 = i21;
                                    i25++;
                                    i21 = i10;
                            }
                        }
                    }
                    i21++;
                }
                boolean booleanValue = ((Boolean) arrayList2.get(i9 - 1)).booleanValue();
                ArrayList arrayList8 = this.f5884n;
                if (z14 && !arrayList8.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    int size4 = arrayList.size();
                    int i28 = 0;
                    while (i28 < size4) {
                        Object obj2 = arrayList.get(i28);
                        i28++;
                        linkedHashSet.addAll(m3609E((C1688a) obj2));
                    }
                    if (this.f5878h == null) {
                        int size5 = arrayList8.size();
                        int i29 = 0;
                        while (i29 < size5) {
                            Object obj3 = arrayList8.get(i29);
                            i29++;
                            AbstractC0203L.m524y(obj3);
                            Iterator it = linkedHashSet.iterator();
                            if (it.hasNext()) {
                                throw null;
                            }
                        }
                        int size6 = arrayList8.size();
                        int i30 = 0;
                        while (i30 < size6) {
                            Object obj4 = arrayList8.get(i30);
                            i30++;
                            AbstractC0203L.m524y(obj4);
                            Iterator it2 = linkedHashSet.iterator();
                            if (it2.hasNext()) {
                                throw null;
                            }
                        }
                    }
                }
                for (int i31 = i16; i31 < i9; i31++) {
                    C1688a c1688a2 = (C1688a) arrayList.get(i31);
                    if (booleanValue) {
                        for (int size7 = c1688a2.f5954a.size() - 1; size7 >= 0; size7--) {
                            AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u5 = ((C1683V) c1688a2.f5954a.get(size7)).f5935b;
                            if (abstractComponentCallbacksC1710u5 != null) {
                                m3646g(abstractComponentCallbacksC1710u5).m3683k();
                            }
                        }
                    } else {
                        ArrayList arrayList9 = c1688a2.f5954a;
                        int size8 = arrayList9.size();
                        int i32 = 0;
                        while (i32 < size8) {
                            Object obj5 = arrayList9.get(i32);
                            i32++;
                            AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u6 = ((C1683V) obj5).f5935b;
                            if (abstractComponentCallbacksC1710u6 != null) {
                                m3646g(abstractComponentCallbacksC1710u6).m3683k();
                            }
                        }
                    }
                }
                m3624O(this.f5892v, true);
                Iterator it3 = m3645f(arrayList, i16, i9).iterator();
                while (it3.hasNext()) {
                    C1701l c1701l = (C1701l) it3.next();
                    c1701l.m3729m(booleanValue);
                    c1701l.m3725i();
                    c1701l.m3722d();
                }
                while (i16 < i9) {
                    C1688a c1688a3 = (C1688a) arrayList.get(i16);
                    if (((Boolean) arrayList2.get(i16)).booleanValue() && c1688a3.f5972s >= 0) {
                        c1688a3.f5972s = -1;
                    }
                    if (c1688a3.f5969p != null) {
                        for (int i33 = 0; i33 < c1688a3.f5969p.size(); i33++) {
                            ((Runnable) c1688a3.f5969p.get(i33)).run();
                        }
                        c1688a3.f5969p = null;
                    }
                    i16++;
                }
                if (!z14 || arrayList8.size() <= 0) {
                    return;
                }
                AbstractC0203L.m524y(arrayList8.get(0));
                throw null;
            }
            C1688a c1688a4 = (C1688a) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                z8 = z11;
                i11 = i17;
                z9 = z12;
                int i34 = 1;
                ArrayList arrayList10 = this.f5868N;
                ArrayList arrayList11 = c1688a4.f5954a;
                int size9 = arrayList11.size() - 1;
                while (size9 >= 0) {
                    C1683V c1683v3 = (C1683V) arrayList11.get(size9);
                    int i35 = c1683v3.f5934a;
                    if (i35 != i34) {
                        if (i35 != 3) {
                            switch (i35) {
                                case 8:
                                    abstractComponentCallbacksC1710u = null;
                                    break;
                                case 9:
                                    abstractComponentCallbacksC1710u = c1683v3.f5935b;
                                    break;
                                case 10:
                                    c1683v3.f5942i = c1683v3.f5941h;
                                    break;
                            }
                            size9--;
                            i34 = 1;
                        }
                        arrayList10.add(c1683v3.f5935b);
                        size9--;
                        i34 = 1;
                    }
                    arrayList10.remove(c1683v3.f5935b);
                    size9--;
                    i34 = 1;
                }
            } else {
                ArrayList arrayList12 = this.f5868N;
                int i36 = 0;
                while (true) {
                    ArrayList arrayList13 = c1688a4.f5954a;
                    if (i36 < arrayList13.size()) {
                        C1683V c1683v4 = (C1683V) arrayList13.get(i36);
                        boolean z16 = z11;
                        int i37 = c1683v4.f5934a;
                        if (i37 != i18) {
                            i12 = i17;
                            if (i37 != 2) {
                                if (i37 == 3 || i37 == 6) {
                                    arrayList12.remove(c1683v4.f5935b);
                                    AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u7 = c1683v4.f5935b;
                                    if (abstractComponentCallbacksC1710u7 == abstractComponentCallbacksC1710u) {
                                        arrayList13.add(i36, new C1683V(9, abstractComponentCallbacksC1710u7));
                                        i36++;
                                        z10 = z12;
                                        abstractComponentCallbacksC1710u = null;
                                        i13 = 1;
                                    }
                                } else if (i37 != 7) {
                                    if (i37 == 8) {
                                        arrayList13.add(i36, new C1683V(9, abstractComponentCallbacksC1710u, 0));
                                        c1683v4.f5936c = true;
                                        i36++;
                                        abstractComponentCallbacksC1710u = c1683v4.f5935b;
                                    }
                                }
                                z10 = z12;
                                i13 = 1;
                            } else {
                                AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u8 = c1683v4.f5935b;
                                int i38 = abstractComponentCallbacksC1710u8.f6052K;
                                int size10 = arrayList12.size() - 1;
                                boolean z17 = false;
                                while (size10 >= 0) {
                                    int i39 = size10;
                                    AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u9 = (AbstractComponentCallbacksC1710u) arrayList12.get(size10);
                                    boolean z18 = z12;
                                    if (abstractComponentCallbacksC1710u9.f6052K != i38) {
                                        i14 = i38;
                                    } else if (abstractComponentCallbacksC1710u9 == abstractComponentCallbacksC1710u8) {
                                        i14 = i38;
                                        z17 = true;
                                    } else {
                                        if (abstractComponentCallbacksC1710u9 == abstractComponentCallbacksC1710u) {
                                            i14 = i38;
                                            i15 = 0;
                                            arrayList13.add(i36, new C1683V(9, abstractComponentCallbacksC1710u9, 0));
                                            i36++;
                                            abstractComponentCallbacksC1710u = null;
                                        } else {
                                            i14 = i38;
                                            i15 = 0;
                                        }
                                        C1683V c1683v5 = new C1683V(3, abstractComponentCallbacksC1710u9, i15);
                                        c1683v5.f5937d = c1683v4.f5937d;
                                        c1683v5.f5939f = c1683v4.f5939f;
                                        c1683v5.f5938e = c1683v4.f5938e;
                                        c1683v5.f5940g = c1683v4.f5940g;
                                        arrayList13.add(i36, c1683v5);
                                        arrayList12.remove(abstractComponentCallbacksC1710u9);
                                        i36++;
                                        abstractComponentCallbacksC1710u = abstractComponentCallbacksC1710u;
                                    }
                                    size10 = i39 - 1;
                                    i38 = i14;
                                    z12 = z18;
                                }
                                z10 = z12;
                                i13 = 1;
                                if (z17) {
                                    arrayList13.remove(i36);
                                    i36--;
                                } else {
                                    c1683v4.f5934a = 1;
                                    c1683v4.f5936c = true;
                                    arrayList12.add(abstractComponentCallbacksC1710u8);
                                }
                            }
                            i36 += i13;
                            z11 = z16;
                            i17 = i12;
                            z12 = z10;
                            i18 = 1;
                        } else {
                            i12 = i17;
                        }
                        z10 = z12;
                        i13 = 1;
                        arrayList12.add(c1683v4.f5935b);
                        i36 += i13;
                        z11 = z16;
                        i17 = i12;
                        z12 = z10;
                        i18 = 1;
                    } else {
                        z8 = z11;
                        i11 = i17;
                        z9 = z12;
                    }
                }
            }
            z12 = z9 || c1688a4.f5960g;
            i17 = i11 + 1;
            z11 = z8;
        }
    }

    /* renamed from: C */
    public final AbstractComponentCallbacksC1710u m3617C(int i8) {
        C6507p c6507p = this.f5873c;
        ArrayList arrayList = (ArrayList) c6507p.f26249a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = (AbstractComponentCallbacksC1710u) arrayList.get(size);
            if (abstractComponentCallbacksC1710u != null && abstractComponentCallbacksC1710u.f6051J == i8) {
                return abstractComponentCallbacksC1710u;
            }
        }
        for (C1682U c1682u : ((HashMap) c6507p.f26250b).values()) {
            if (c1682u != null) {
                AbstractComponentCallbacksC1710u m3682j = c1682u.m3682j();
                if (m3682j.f6051J == i8) {
                    return m3682j;
                }
            }
        }
        return null;
    }

    /* renamed from: D */
    public final AbstractComponentCallbacksC1710u m3618D(String str) {
        C6507p c6507p = this.f5873c;
        ArrayList arrayList = (ArrayList) c6507p.f26249a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = (AbstractComponentCallbacksC1710u) arrayList.get(size);
            if (abstractComponentCallbacksC1710u != null && str.equals(abstractComponentCallbacksC1710u.f6053L)) {
                return abstractComponentCallbacksC1710u;
            }
        }
        for (C1682U c1682u : ((HashMap) c6507p.f26250b).values()) {
            if (c1682u != null) {
                AbstractComponentCallbacksC1710u m3682j = c1682u.m3682j();
                if (str.equals(m3682j.f6053L)) {
                    return m3682j;
                }
            }
        }
        return null;
    }

    /* renamed from: F */
    public final ViewGroup m3619F(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        ViewGroup viewGroup = abstractComponentCallbacksC1710u.f6059R;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (abstractComponentCallbacksC1710u.f6052K <= 0 || !this.f5894x.mo3731P()) {
            return null;
        }
        View mo3730O = this.f5894x.mo3730O(abstractComponentCallbacksC1710u.f6052K);
        if (mo3730O instanceof ViewGroup) {
            return (ViewGroup) mo3730O;
        }
        return null;
    }

    /* renamed from: G */
    public final C1668F m3620G() {
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5895y;
        return abstractComponentCallbacksC1710u != null ? abstractComponentCallbacksC1710u.f6047F.m3620G() : this.f5855A;
    }

    /* renamed from: H */
    public final C0027a m3621H() {
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5895y;
        return abstractComponentCallbacksC1710u != null ? abstractComponentCallbacksC1710u.f6047F.m3621H() : this.f5856B;
    }

    /* renamed from: I */
    public final void m3622I(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        if (m3610J(2)) {
            Log.v("FragmentManager", "hide: " + abstractComponentCallbacksC1710u);
        }
        if (abstractComponentCallbacksC1710u.f6054M) {
            return;
        }
        abstractComponentCallbacksC1710u.f6054M = true;
        abstractComponentCallbacksC1710u.f6063V = true ^ abstractComponentCallbacksC1710u.f6063V;
        m3637a0(abstractComponentCallbacksC1710u);
    }

    /* renamed from: L */
    public final boolean m3623L() {
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5895y;
        if (abstractComponentCallbacksC1710u == null) {
            return true;
        }
        return abstractComponentCallbacksC1710u.f6048G != null && abstractComponentCallbacksC1710u.f6084w && abstractComponentCallbacksC1710u.m3752l().m3623L();
    }

    /* renamed from: O */
    public final void m3624O(int i8, boolean z8) {
        HashMap hashMap;
        C1713x c1713x;
        if (this.f5893w == null && i8 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z8 || i8 != this.f5892v) {
            this.f5892v = i8;
            C6507p c6507p = this.f5873c;
            ArrayList arrayList = (ArrayList) c6507p.f26249a;
            int size = arrayList.size();
            int i9 = 0;
            while (true) {
                hashMap = (HashMap) c6507p.f26250b;
                if (i9 >= size) {
                    break;
                }
                Object obj = arrayList.get(i9);
                i9++;
                C1682U c1682u = (C1682U) hashMap.get(((AbstractComponentCallbacksC1710u) obj).f6078q);
                if (c1682u != null) {
                    c1682u.m3683k();
                }
            }
            for (C1682U c1682u2 : hashMap.values()) {
                if (c1682u2 != null) {
                    c1682u2.m3683k();
                    AbstractComponentCallbacksC1710u m3682j = c1682u2.m3682j();
                    if (m3682j.f6085x && !m3682j.m3756p()) {
                        c6507p.m11386r(c1682u2);
                    }
                }
            }
            m3640c0();
            if (this.f5861G && (c1713x = this.f5893w) != null && this.f5892v == 7) {
                c1713x.f6096r.invalidateOptionsMenu();
                this.f5861G = false;
            }
        }
    }

    /* renamed from: P */
    public final void m3625P() {
        if (this.f5893w == null) {
            return;
        }
        this.f5862H = false;
        this.f5863I = false;
        this.f5869O.f5913g = false;
        for (AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u : this.f5873c.m11383o()) {
            if (abstractComponentCallbacksC1710u != null) {
                abstractComponentCallbacksC1710u.f6049H.m3625P();
            }
        }
    }

    /* renamed from: Q */
    public final boolean m3626Q() {
        m3615A(false);
        m3665z(true);
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5896z;
        if (abstractComponentCallbacksC1710u != null && abstractComponentCallbacksC1710u.m3749i().m3626Q()) {
            return true;
        }
        boolean m3627R = m3627R(this.f5866L, this.f5867M, -1, 0);
        if (m3627R) {
            this.f5872b = true;
            try {
                m3629T(this.f5866L, this.f5867M);
            } finally {
                m3641d();
            }
        }
        m3644e0();
        m3661v();
        ((HashMap) this.f5873c.f26250b).values().removeAll(Collections.singleton(null));
        return m3627R;
    }

    /* renamed from: R */
    public final boolean m3627R(ArrayList arrayList, ArrayList arrayList2, int i8, int i9) {
        boolean z8 = (i9 & 1) != 0;
        int i10 = -1;
        if (!this.f5874d.isEmpty()) {
            if (i8 < 0) {
                i10 = z8 ? 0 : this.f5874d.size() - 1;
            } else {
                int size = this.f5874d.size() - 1;
                while (size >= 0) {
                    C1688a c1688a = (C1688a) this.f5874d.get(size);
                    if (i8 >= 0 && i8 == c1688a.f5972s) {
                        break;
                    }
                    size--;
                }
                if (size < 0) {
                    i10 = size;
                } else if (z8) {
                    i10 = size;
                    while (i10 > 0) {
                        C1688a c1688a2 = (C1688a) this.f5874d.get(i10 - 1);
                        if (i8 < 0 || i8 != c1688a2.f5972s) {
                            break;
                        }
                        i10--;
                    }
                } else if (size != this.f5874d.size() - 1) {
                    i10 = size + 1;
                }
            }
        }
        if (i10 < 0) {
            return false;
        }
        for (int size2 = this.f5874d.size() - 1; size2 >= i10; size2--) {
            arrayList.add((C1688a) this.f5874d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* renamed from: S */
    public final void m3628S(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        if (m3610J(2)) {
            Log.v("FragmentManager", "remove: " + abstractComponentCallbacksC1710u + " nesting=" + abstractComponentCallbacksC1710u.f6046E);
        }
        boolean m3756p = abstractComponentCallbacksC1710u.m3756p();
        if (abstractComponentCallbacksC1710u.f6055N && m3756p) {
            return;
        }
        C6507p c6507p = this.f5873c;
        synchronized (((ArrayList) c6507p.f26249a)) {
            ((ArrayList) c6507p.f26249a).remove(abstractComponentCallbacksC1710u);
        }
        abstractComponentCallbacksC1710u.f6084w = false;
        if (m3611K(abstractComponentCallbacksC1710u)) {
            this.f5861G = true;
        }
        abstractComponentCallbacksC1710u.f6085x = true;
        m3637a0(abstractComponentCallbacksC1710u);
    }

    /* renamed from: T */
    public final void m3629T(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i8 < size) {
            if (!((C1688a) arrayList.get(i8)).f5968o) {
                if (i9 != i8) {
                    m3616B(arrayList, arrayList2, i9, i8);
                }
                i9 = i8 + 1;
                if (((Boolean) arrayList2.get(i8)).booleanValue()) {
                    while (i9 < size && ((Boolean) arrayList2.get(i9)).booleanValue() && !((C1688a) arrayList.get(i9)).f5968o) {
                        i9++;
                    }
                }
                m3616B(arrayList, arrayList2, i8, i9);
                i8 = i9 - 1;
            }
            i8++;
        }
        if (i9 != size) {
            m3616B(arrayList, arrayList2, i9, size);
        }
    }

    /* renamed from: U */
    public final void m3630U(Bundle bundle) {
        C6494c c6494c;
        int i8;
        Bundle bundle2;
        C1682U c1682u;
        Bundle bundle3;
        Bundle bundle4;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle4 = bundle.getBundle(str)) != null) {
                bundle4.setClassLoader(this.f5893w.f6093o.getClassLoader());
                this.f5883m.put(str.substring(7), bundle4);
            }
        }
        HashMap hashMap = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle3 = bundle.getBundle(str2)) != null) {
                bundle3.setClassLoader(this.f5893w.f6093o.getClassLoader());
                hashMap.put(str2.substring(9), bundle3);
            }
        }
        C6507p c6507p = this.f5873c;
        HashMap hashMap2 = (HashMap) c6507p.f26251c;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        C1677O c1677o = (C1677O) bundle.getParcelable("state");
        if (c1677o == null) {
            return;
        }
        HashMap hashMap3 = (HashMap) c6507p.f26250b;
        hashMap3.clear();
        ArrayList arrayList = c1677o.f5897m;
        int size = arrayList.size();
        int i9 = 0;
        while (true) {
            c6494c = this.f5885o;
            if (i9 >= size) {
                break;
            }
            Object obj = arrayList.get(i9);
            i9++;
            Bundle m11390v = c6507p.m11390v((String) obj, null);
            if (m11390v != null) {
                AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = (AbstractComponentCallbacksC1710u) this.f5869O.f5908b.get(((C1681T) m11390v.getParcelable("state")).f5916n);
                if (abstractComponentCallbacksC1710u != null) {
                    if (m3610J(2)) {
                        i8 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + abstractComponentCallbacksC1710u);
                    } else {
                        i8 = 2;
                    }
                    c1682u = new C1682U(c6494c, c6507p, abstractComponentCallbacksC1710u, m11390v);
                    bundle2 = m11390v;
                } else {
                    i8 = 2;
                    bundle2 = m11390v;
                    c1682u = new C1682U(this.f5885o, this.f5873c, this.f5893w.f6093o.getClassLoader(), m3620G(), m11390v);
                }
                AbstractComponentCallbacksC1710u m3682j = c1682u.m3682j();
                m3682j.f6075n = bundle2;
                m3682j.f6047F = this;
                if (m3610J(i8)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + m3682j.f6078q + "): " + m3682j);
                }
                c1682u.m3685m(this.f5893w.f6093o.getClassLoader());
                c6507p.m11385q(c1682u);
                c1682u.m3688p(this.f5892v);
            }
        }
        C1679Q c1679q = this.f5869O;
        c1679q.getClass();
        ArrayList arrayList2 = new ArrayList(c1679q.f5908b.values());
        int size2 = arrayList2.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList2.get(i10);
            i10++;
            AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u2 = (AbstractComponentCallbacksC1710u) obj2;
            if (hashMap3.get(abstractComponentCallbacksC1710u2.f6078q) == null) {
                if (m3610J(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + abstractComponentCallbacksC1710u2 + " that was not found in the set of active Fragments " + c1677o.f5897m);
                }
                this.f5869O.m3672h(abstractComponentCallbacksC1710u2);
                abstractComponentCallbacksC1710u2.f6047F = this;
                C1682U c1682u2 = new C1682U(c6494c, c6507p, abstractComponentCallbacksC1710u2);
                c1682u2.m3688p(1);
                c1682u2.m3683k();
                abstractComponentCallbacksC1710u2.f6085x = true;
                c1682u2.m3683k();
            }
        }
        ArrayList arrayList3 = c1677o.f5898n;
        ((ArrayList) c6507p.f26249a).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i11 = 0;
            while (i11 < size3) {
                Object obj3 = arrayList3.get(i11);
                i11++;
                String str3 = (String) obj3;
                AbstractComponentCallbacksC1710u m11377i = c6507p.m11377i(str3);
                if (m11377i == null) {
                    throw new IllegalStateException(AbstractC5147m.m8443n("No instantiated fragment for (", str3, ")"));
                }
                if (m3610J(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + m11377i);
                }
                c6507p.m11370b(m11377i);
            }
        }
        if (c1677o.f5899o != null) {
            this.f5874d = new ArrayList(c1677o.f5899o.length);
            int i12 = 0;
            while (true) {
                C1690b[] c1690bArr = c1677o.f5899o;
                if (i12 >= c1690bArr.length) {
                    break;
                }
                C1688a m3712a = c1690bArr[i12].m3712a(this);
                if (m3610J(2)) {
                    StringBuilder m16470x = AbstractC10303E.m16470x("restoreAllState: back stack #", i12, " (index ");
                    m16470x.append(m3712a.f5972s);
                    m16470x.append("): ");
                    m16470x.append(m3712a);
                    Log.v("FragmentManager", m16470x.toString());
                    PrintWriter printWriter = new PrintWriter(new C1685X());
                    m3712a.m3711g("  ", printWriter, false);
                    printWriter.close();
                }
                this.f5874d.add(m3712a);
                i12++;
            }
        } else {
            this.f5874d = new ArrayList();
        }
        this.f5881k.set(c1677o.f5900p);
        String str4 = c1677o.f5901q;
        if (str4 != null) {
            AbstractComponentCallbacksC1710u m11377i2 = c6507p.m11377i(str4);
            this.f5896z = m11377i2;
            m3657r(m11377i2);
        }
        ArrayList arrayList4 = c1677o.f5902r;
        if (arrayList4 != null) {
            for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                this.f5882l.put((String) arrayList4.get(i13), (C1692c) c1677o.f5903s.get(i13));
            }
        }
        this.f5860F = new ArrayDeque(c1677o.f5904t);
    }

    /* renamed from: V */
    public final Bundle m3631V() {
        int i8;
        C1690b[] c1690bArr;
        ArrayList arrayList;
        Bundle bundle = new Bundle();
        Iterator it = m3643e().iterator();
        while (it.hasNext()) {
            ((C1701l) it.next()).m3724f();
        }
        m3663x();
        m3615A(true);
        this.f5862H = true;
        this.f5869O.f5913g = true;
        C6507p c6507p = this.f5873c;
        c6507p.getClass();
        HashMap hashMap = (HashMap) c6507p.f26250b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        for (C1682U c1682u : hashMap.values()) {
            if (c1682u != null) {
                AbstractComponentCallbacksC1710u m3682j = c1682u.m3682j();
                c6507p.m11390v(m3682j.f6078q, c1682u.m3687o());
                arrayList2.add(m3682j.f6078q);
                if (m3610J(2)) {
                    Log.v("FragmentManager", "Saved state of " + m3682j + ": " + m3682j.f6075n);
                }
            }
        }
        HashMap hashMap2 = (HashMap) this.f5873c.f26251c;
        if (!hashMap2.isEmpty()) {
            C6507p c6507p2 = this.f5873c;
            synchronized (((ArrayList) c6507p2.f26249a)) {
                try {
                    c1690bArr = null;
                    if (((ArrayList) c6507p2.f26249a).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) c6507p2.f26249a).size());
                        ArrayList arrayList3 = (ArrayList) c6507p2.f26249a;
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj = arrayList3.get(i9);
                            i9++;
                            AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = (AbstractComponentCallbacksC1710u) obj;
                            arrayList.add(abstractComponentCallbacksC1710u.f6078q);
                            if (m3610J(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + abstractComponentCallbacksC1710u.f6078q + "): " + abstractComponentCallbacksC1710u);
                            }
                        }
                    }
                } finally {
                }
            }
            int size2 = this.f5874d.size();
            if (size2 > 0) {
                c1690bArr = new C1690b[size2];
                for (i8 = 0; i8 < size2; i8++) {
                    c1690bArr[i8] = new C1690b((C1688a) this.f5874d.get(i8));
                    if (m3610J(2)) {
                        StringBuilder m16470x = AbstractC10303E.m16470x("saveAllState: adding back stack #", i8, ": ");
                        m16470x.append(this.f5874d.get(i8));
                        Log.v("FragmentManager", m16470x.toString());
                    }
                }
            }
            C1677O c1677o = new C1677O();
            c1677o.f5897m = arrayList2;
            c1677o.f5898n = arrayList;
            c1677o.f5899o = c1690bArr;
            c1677o.f5900p = this.f5881k.get();
            AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u2 = this.f5896z;
            if (abstractComponentCallbacksC1710u2 != null) {
                c1677o.f5901q = abstractComponentCallbacksC1710u2.f6078q;
            }
            c1677o.f5902r.addAll(this.f5882l.keySet());
            c1677o.f5903s.addAll(this.f5882l.values());
            c1677o.f5904t = new ArrayList(this.f5860F);
            bundle.putParcelable("state", c1677o);
            for (String str : this.f5883m.keySet()) {
                bundle.putBundle(AbstractC5147m.m8427F("result_", str), (Bundle) this.f5883m.get(str));
            }
            for (String str2 : hashMap2.keySet()) {
                bundle.putBundle(AbstractC5147m.m8427F("fragment_", str2), (Bundle) hashMap2.get(str2));
            }
        } else if (m3610J(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    /* renamed from: W */
    public final void m3632W() {
        synchronized (this.f5871a) {
            try {
                if (this.f5871a.size() == 1) {
                    this.f5893w.f6094p.removeCallbacks(this.f5870P);
                    this.f5893w.f6094p.post(this.f5870P);
                    m3644e0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: X */
    public final void m3633X(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u, boolean z8) {
        ViewGroup m3619F = m3619F(abstractComponentCallbacksC1710u);
        if (m3619F == null || !(m3619F instanceof C1715z)) {
            return;
        }
        ((C1715z) m3619F).setDrawDisappearingViewsLast(!z8);
    }

    /* renamed from: Y */
    public final void m3634Y(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u, EnumC6223p enumC6223p) {
        if (abstractComponentCallbacksC1710u.equals(this.f5873c.m11377i(abstractComponentCallbacksC1710u.f6078q)) && (abstractComponentCallbacksC1710u.f6048G == null || abstractComponentCallbacksC1710u.f6047F == this)) {
            abstractComponentCallbacksC1710u.f6066Y = enumC6223p;
            return;
        }
        throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC1710u + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: Z */
    public final void m3635Z(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        if (abstractComponentCallbacksC1710u != null) {
            if (!abstractComponentCallbacksC1710u.equals(this.f5873c.m11377i(abstractComponentCallbacksC1710u.f6078q)) || (abstractComponentCallbacksC1710u.f6048G != null && abstractComponentCallbacksC1710u.f6047F != this)) {
                throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC1710u + " is not an active fragment of FragmentManager " + this);
            }
        }
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u2 = this.f5896z;
        this.f5896z = abstractComponentCallbacksC1710u;
        m3657r(abstractComponentCallbacksC1710u2);
        m3657r(this.f5896z);
    }

    /* renamed from: a */
    public final C1682U m3636a(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        String str = abstractComponentCallbacksC1710u.f6065X;
        if (str != null) {
            AbstractC1900d.m3936c(abstractComponentCallbacksC1710u, str);
        }
        if (m3610J(2)) {
            Log.v("FragmentManager", "add: " + abstractComponentCallbacksC1710u);
        }
        C1682U m3646g = m3646g(abstractComponentCallbacksC1710u);
        abstractComponentCallbacksC1710u.f6047F = this;
        C6507p c6507p = this.f5873c;
        c6507p.m11385q(m3646g);
        if (!abstractComponentCallbacksC1710u.f6055N) {
            c6507p.m11370b(abstractComponentCallbacksC1710u);
            abstractComponentCallbacksC1710u.f6085x = false;
            abstractComponentCallbacksC1710u.f6063V = false;
            if (m3611K(abstractComponentCallbacksC1710u)) {
                this.f5861G = true;
            }
        }
        return m3646g;
    }

    /* renamed from: a0 */
    public final void m3637a0(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        ViewGroup m3619F = m3619F(abstractComponentCallbacksC1710u);
        if (m3619F != null) {
            C1709t c1709t = abstractComponentCallbacksC1710u.f6062U;
            if ((c1709t == null ? 0 : c1709t.f6035e) + (c1709t == null ? 0 : c1709t.f6034d) + (c1709t == null ? 0 : c1709t.f6033c) + (c1709t == null ? 0 : c1709t.f6032b) > 0) {
                if (m3619F.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    m3619F.setTag(R.id.visible_removing_fragment_view_tag, abstractComponentCallbacksC1710u);
                }
                AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u2 = (AbstractComponentCallbacksC1710u) m3619F.getTag(R.id.visible_removing_fragment_view_tag);
                C1709t c1709t2 = abstractComponentCallbacksC1710u.f6062U;
                boolean z8 = c1709t2 != null ? c1709t2.f6031a : false;
                if (abstractComponentCallbacksC1710u2.f6062U == null) {
                    return;
                }
                abstractComponentCallbacksC1710u2.m3748f().f6031a = z8;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final void m3638b(C1713x c1713x, AbstractC4759u abstractC4759u, AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        if (this.f5893w != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f5893w = c1713x;
        this.f5894x = abstractC4759u;
        this.f5895y = abstractComponentCallbacksC1710u;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5886p;
        if (abstractComponentCallbacksC1710u != 0) {
            copyOnWriteArrayList.add(new C1669G(abstractComponentCallbacksC1710u));
        } else if (c1713x != null) {
            copyOnWriteArrayList.add(c1713x);
        }
        if (this.f5895y != null) {
            m3644e0();
        }
        if (c1713x != null) {
            C6786J mo3759a = c1713x.f6096r.mo3759a();
            this.f5877g = mo3759a;
            mo3759a.m12111a(abstractComponentCallbacksC1710u != 0 ? abstractComponentCallbacksC1710u : c1713x, this.f5880j);
        }
        if (abstractComponentCallbacksC1710u != 0) {
            C1679Q c1679q = abstractComponentCallbacksC1710u.f6047F.f5869O;
            HashMap hashMap = c1679q.f5909c;
            C1679Q c1679q2 = (C1679Q) hashMap.get(abstractComponentCallbacksC1710u.f6078q);
            if (c1679q2 == null) {
                c1679q2 = new C1679Q(c1679q.f5911e);
                hashMap.put(abstractComponentCallbacksC1710u.f6078q, c1679q2);
            }
            this.f5869O = c1679q2;
        } else if (c1713x != null) {
            C6208c0 mo3696g = c1713x.f6096r.mo3696g();
            C1678P c1678p = C1679Q.f5907h;
            C2996a c2996a = C2996a.f10825b;
            AbstractC5444k.m9028h(c2996a, "defaultCreationExtras");
            C6491A c6491a = new C6491A(mo3696g, c1678p, c2996a);
            C5438e m9035a = AbstractC5458y.m9035a(C1679Q.class);
            String m9016b = m9035a.m9016b();
            if (m9016b == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.f5869O = (C1679Q) c6491a.m11272D(m9035a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(m9016b));
        } else {
            this.f5869O = new C1679Q(false);
        }
        C1679Q c1679q3 = this.f5869O;
        c1679q3.f5913g = this.f5862H || this.f5863I;
        this.f5873c.f26252d = c1679q3;
        C1713x c1713x2 = this.f5893w;
        if (c1713x2 != null && abstractComponentCallbacksC1710u == 0) {
            C1760f mo3691b = c1713x2.mo3691b();
            mo3691b.m3841c("android:support:fragments", new C1525A0(2, (C1676N) this));
            Bundle m3839a = mo3691b.m3839a("android:support:fragments");
            if (m3839a != null) {
                m3630U(m3839a);
            }
        }
        C1713x c1713x3 = this.f5893w;
        if (c1713x3 != null) {
            MainActivity mainActivity = c1713x3.f6096r;
            String m8427F = AbstractC5147m.m8427F("FragmentManager:", abstractComponentCallbacksC1710u != 0 ? AbstractC5147m.m8448s(new StringBuilder(), abstractComponentCallbacksC1710u.f6078q, ":") : "");
            String m8442m = AbstractC5147m.m8442m(m8427F, "StartActivityForResult");
            C1670H c1670h = new C1670H(3);
            C1676N c1676n = (C1676N) this;
            C1665C c1665c = new C1665C(c1676n, 1);
            C6801k c6801k = mainActivity.f27276u;
            this.f5857C = c6801k.m12126c(m8442m, c1670h, c1665c);
            this.f5858D = c6801k.m12126c(AbstractC5147m.m8442m(m8427F, "StartIntentSenderForResult"), new C1670H(0), new C1665C(c1676n, 2));
            this.f5859E = c6801k.m12126c(AbstractC5147m.m8442m(m8427F, "RequestPermissions"), new C1670H(1), new C1665C(c1676n, 0));
        }
        C1713x c1713x4 = this.f5893w;
        if (c1713x4 != null) {
            c1713x4.f6096r.m12130j(this.f5887q);
        }
        C1713x c1713x5 = this.f5893w;
        if (c1713x5 != null) {
            MainActivity mainActivity2 = c1713x5.f6096r;
            C1664B c1664b = this.f5888r;
            mainActivity2.getClass();
            AbstractC5444k.m9028h(c1664b, "listener");
            mainActivity2.f27278w.add(c1664b);
        }
        C1713x c1713x6 = this.f5893w;
        if (c1713x6 != null) {
            MainActivity mainActivity3 = c1713x6.f6096r;
            C1664B c1664b2 = this.f5889s;
            mainActivity3.getClass();
            AbstractC5444k.m9028h(c1664b2, "listener");
            mainActivity3.f27280y.add(c1664b2);
        }
        C1713x c1713x7 = this.f5893w;
        if (c1713x7 != null) {
            MainActivity mainActivity4 = c1713x7.f6096r;
            C1664B c1664b3 = this.f5890t;
            mainActivity4.getClass();
            AbstractC5444k.m9028h(c1664b3, "listener");
            mainActivity4.f27281z.add(c1664b3);
        }
        C1713x c1713x8 = this.f5893w;
        if (c1713x8 == null || abstractComponentCallbacksC1710u != 0) {
            return;
        }
        MainActivity mainActivity5 = c1713x8.f6096r;
        C1667E c1667e = this.f5891u;
        mainActivity5.getClass();
        AbstractC5444k.m9028h(c1667e, "provider");
        C6491A c6491a2 = mainActivity5.f27270o;
        ((CopyOnWriteArrayList) c6491a2.f26215o).add(c1667e);
        ((Runnable) c6491a2.f26214n).run();
    }

    /* renamed from: c */
    public final void m3639c(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        if (m3610J(2)) {
            Log.v("FragmentManager", "attach: " + abstractComponentCallbacksC1710u);
        }
        if (abstractComponentCallbacksC1710u.f6055N) {
            abstractComponentCallbacksC1710u.f6055N = false;
            if (abstractComponentCallbacksC1710u.f6084w) {
                return;
            }
            this.f5873c.m11370b(abstractComponentCallbacksC1710u);
            if (m3610J(2)) {
                Log.v("FragmentManager", "add from attach: " + abstractComponentCallbacksC1710u);
            }
            if (m3611K(abstractComponentCallbacksC1710u)) {
                this.f5861G = true;
            }
        }
    }

    /* renamed from: c0 */
    public final void m3640c0() {
        ArrayList m11381m = this.f5873c.m11381m();
        int size = m11381m.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m11381m.get(i8);
            i8++;
            C1682U c1682u = (C1682U) obj;
            AbstractComponentCallbacksC1710u m3682j = c1682u.m3682j();
            if (m3682j.f6060S) {
                if (this.f5872b) {
                    this.f5865K = true;
                } else {
                    m3682j.f6060S = false;
                    c1682u.m3683k();
                }
            }
        }
    }

    /* renamed from: d */
    public final void m3641d() {
        this.f5872b = false;
        this.f5867M.clear();
        this.f5866L.clear();
    }

    /* renamed from: d0 */
    public final void m3642d0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C1685X());
        C1713x c1713x = this.f5893w;
        if (c1713x == null) {
            try {
                m3662w("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e3) {
                Log.e("FragmentManager", "Failed dumping state", e3);
                throw illegalStateException;
            }
        }
        try {
            c1713x.f6096r.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e8) {
            Log.e("FragmentManager", "Failed dumping state", e8);
            throw illegalStateException;
        }
    }

    /* renamed from: e */
    public final HashSet m3643e() {
        HashSet hashSet = new HashSet();
        ArrayList m11381m = this.f5873c.m11381m();
        int size = m11381m.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m11381m.get(i8);
            i8++;
            ViewGroup viewGroup = ((C1682U) obj).m3682j().f6059R;
            if (viewGroup != null) {
                hashSet.add(C1701l.m3717g(viewGroup, m3621H()));
            }
        }
        return hashSet;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [V6.a, W6.i] */
    /* JADX WARN: Type inference failed for: r2v6, types: [V6.a, W6.i] */
    /* renamed from: e0 */
    public final void m3644e0() {
        synchronized (this.f5871a) {
            try {
                if (!this.f5871a.isEmpty()) {
                    C1666D c1666d = this.f5880j;
                    c1666d.f27202a = true;
                    ?? r22 = c1666d.f27204c;
                    if (r22 != 0) {
                        r22.mo15a();
                    }
                    if (m3610J(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z8 = this.f5874d.size() + (this.f5878h != null ? 1 : 0) > 0 && m3613N(this.f5895y);
                if (m3610J(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z8);
                }
                C1666D c1666d2 = this.f5880j;
                c1666d2.f27202a = z8;
                ?? r02 = c1666d2.f27204c;
                if (r02 != 0) {
                    r02.mo15a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    public final HashSet m3645f(ArrayList arrayList, int i8, int i9) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i8 < i9) {
            ArrayList arrayList2 = ((C1688a) arrayList.get(i8)).f5954a;
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList2.get(i10);
                i10++;
                AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = ((C1683V) obj).f5935b;
                if (abstractComponentCallbacksC1710u != null && (viewGroup = abstractComponentCallbacksC1710u.f6059R) != null) {
                    hashSet.add(C1701l.m3718h(viewGroup, this));
                }
            }
            i8++;
        }
        return hashSet;
    }

    /* renamed from: g */
    public final C1682U m3646g(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        String str = abstractComponentCallbacksC1710u.f6078q;
        C6507p c6507p = this.f5873c;
        C1682U c1682u = (C1682U) ((HashMap) c6507p.f26250b).get(str);
        if (c1682u != null) {
            return c1682u;
        }
        C1682U c1682u2 = new C1682U(this.f5885o, c6507p, abstractComponentCallbacksC1710u);
        c1682u2.m3685m(this.f5893w.f6093o.getClassLoader());
        c1682u2.m3688p(this.f5892v);
        return c1682u2;
    }

    /* renamed from: h */
    public final void m3647h(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        if (m3610J(2)) {
            Log.v("FragmentManager", "detach: " + abstractComponentCallbacksC1710u);
        }
        if (abstractComponentCallbacksC1710u.f6055N) {
            return;
        }
        abstractComponentCallbacksC1710u.f6055N = true;
        if (abstractComponentCallbacksC1710u.f6084w) {
            if (m3610J(2)) {
                Log.v("FragmentManager", "remove from detach: " + abstractComponentCallbacksC1710u);
            }
            C6507p c6507p = this.f5873c;
            synchronized (((ArrayList) c6507p.f26249a)) {
                ((ArrayList) c6507p.f26249a).remove(abstractComponentCallbacksC1710u);
            }
            abstractComponentCallbacksC1710u.f6084w = false;
            if (m3611K(abstractComponentCallbacksC1710u)) {
                this.f5861G = true;
            }
            m3637a0(abstractComponentCallbacksC1710u);
        }
    }

    /* renamed from: i */
    public final void m3648i(boolean z8, Configuration configuration) {
        if (z8 && AbstractC5147m.m8426E(this.f5893w)) {
            m3642d0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u : this.f5873c.m11383o()) {
            if (abstractComponentCallbacksC1710u != null) {
                abstractComponentCallbacksC1710u.onConfigurationChanged(configuration);
                if (z8) {
                    abstractComponentCallbacksC1710u.f6049H.m3648i(true, configuration);
                }
            }
        }
    }

    /* renamed from: j */
    public final boolean m3649j() {
        if (this.f5892v < 1) {
            return false;
        }
        for (AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u : this.f5873c.m11383o()) {
            if (abstractComponentCallbacksC1710u != null) {
                if (!abstractComponentCallbacksC1710u.f6054M ? abstractComponentCallbacksC1710u.f6049H.m3649j() : false) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: k */
    public final boolean m3650k() {
        if (this.f5892v < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z8 = false;
        for (AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u : this.f5873c.m11383o()) {
            if (abstractComponentCallbacksC1710u != null && m3612M(abstractComponentCallbacksC1710u)) {
                if (!abstractComponentCallbacksC1710u.f6054M ? abstractComponentCallbacksC1710u.f6049H.m3650k() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(abstractComponentCallbacksC1710u);
                    z8 = true;
                }
            }
        }
        if (this.f5875e != null) {
            for (int i8 = 0; i8 < this.f5875e.size(); i8++) {
                AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u2 = (AbstractComponentCallbacksC1710u) this.f5875e.get(i8);
                if (arrayList == null || !arrayList.contains(abstractComponentCallbacksC1710u2)) {
                    abstractComponentCallbacksC1710u2.getClass();
                }
            }
        }
        this.f5875e = arrayList;
        return z8;
    }

    /* renamed from: l */
    public final void m3651l() {
        boolean z8;
        this.f5864J = true;
        m3615A(true);
        m3663x();
        C1713x c1713x = this.f5893w;
        boolean z9 = c1713x != null;
        C6507p c6507p = this.f5873c;
        if (z9) {
            z8 = ((C1679Q) c6507p.f26252d).f5912f;
        } else {
            z8 = AbstractC5147m.m8426E(c1713x.f6093o) ? !r1.isChangingConfigurations() : true;
        }
        if (z8) {
            Iterator it = this.f5882l.values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = ((C1692c) it.next()).f5988m;
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    ((C1679Q) c6507p.f26252d).m3670f((String) obj, false);
                }
            }
        }
        m3660u(-1);
        C1713x c1713x2 = this.f5893w;
        if (c1713x2 != null) {
            MainActivity mainActivity = c1713x2.f6096r;
            C1664B c1664b = this.f5888r;
            mainActivity.getClass();
            AbstractC5444k.m9028h(c1664b, "listener");
            mainActivity.f27278w.remove(c1664b);
        }
        C1713x c1713x3 = this.f5893w;
        if (c1713x3 != null) {
            MainActivity mainActivity2 = c1713x3.f6096r;
            C1664B c1664b2 = this.f5887q;
            mainActivity2.getClass();
            AbstractC5444k.m9028h(c1664b2, "listener");
            mainActivity2.f27277v.remove(c1664b2);
        }
        C1713x c1713x4 = this.f5893w;
        if (c1713x4 != null) {
            MainActivity mainActivity3 = c1713x4.f6096r;
            C1664B c1664b3 = this.f5889s;
            mainActivity3.getClass();
            AbstractC5444k.m9028h(c1664b3, "listener");
            mainActivity3.f27280y.remove(c1664b3);
        }
        C1713x c1713x5 = this.f5893w;
        if (c1713x5 != null) {
            MainActivity mainActivity4 = c1713x5.f6096r;
            C1664B c1664b4 = this.f5890t;
            mainActivity4.getClass();
            AbstractC5444k.m9028h(c1664b4, "listener");
            mainActivity4.f27281z.remove(c1664b4);
        }
        C1713x c1713x6 = this.f5893w;
        if ((c1713x6 != null) && this.f5895y == null) {
            MainActivity mainActivity5 = c1713x6.f6096r;
            C1667E c1667e = this.f5891u;
            mainActivity5.getClass();
            AbstractC5444k.m9028h(c1667e, "provider");
            C6491A c6491a = mainActivity5.f27270o;
            ((CopyOnWriteArrayList) c6491a.f26215o).remove(c1667e);
            if (((HashMap) c6491a.f26216p).remove(c1667e) != null) {
                throw new ClassCastException();
            }
            ((Runnable) c6491a.f26214n).run();
        }
        this.f5893w = null;
        this.f5894x = null;
        this.f5895y = null;
        if (this.f5877g != null) {
            this.f5880j.m12106e();
            this.f5877g = null;
        }
        C7337h c7337h = this.f5857C;
        if (c7337h != null) {
            c7337h.m12667t0();
            this.f5858D.m12667t0();
            this.f5859E.m12667t0();
        }
    }

    /* renamed from: m */
    public final void m3652m(boolean z8) {
        if (z8 && AbstractC5147m.m8426E(this.f5893w)) {
            m3642d0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u : this.f5873c.m11383o()) {
            if (abstractComponentCallbacksC1710u != null) {
                abstractComponentCallbacksC1710u.f6058Q = true;
                if (z8) {
                    abstractComponentCallbacksC1710u.f6049H.m3652m(true);
                }
            }
        }
    }

    /* renamed from: n */
    public final void m3653n(boolean z8) {
        if (z8 && AbstractC5147m.m8426E(this.f5893w)) {
            m3642d0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u : this.f5873c.m11383o()) {
            if (abstractComponentCallbacksC1710u != null && z8) {
                abstractComponentCallbacksC1710u.f6049H.m3653n(true);
            }
        }
    }

    /* renamed from: o */
    public final void m3654o() {
        ArrayList m11382n = this.f5873c.m11382n();
        int size = m11382n.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m11382n.get(i8);
            i8++;
            AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = (AbstractComponentCallbacksC1710u) obj;
            if (abstractComponentCallbacksC1710u != null) {
                abstractComponentCallbacksC1710u.m3755o();
                abstractComponentCallbacksC1710u.f6049H.m3654o();
            }
        }
    }

    /* renamed from: p */
    public final boolean m3655p() {
        if (this.f5892v >= 1) {
            for (AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u : this.f5873c.m11383o()) {
                if (abstractComponentCallbacksC1710u != null) {
                    if (!abstractComponentCallbacksC1710u.f6054M ? abstractComponentCallbacksC1710u.f6049H.m3655p() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: q */
    public final void m3656q() {
        if (this.f5892v < 1) {
            return;
        }
        for (AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u : this.f5873c.m11383o()) {
            if (abstractComponentCallbacksC1710u != null && !abstractComponentCallbacksC1710u.f6054M) {
                abstractComponentCallbacksC1710u.f6049H.m3656q();
            }
        }
    }

    /* renamed from: r */
    public final void m3657r(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        if (abstractComponentCallbacksC1710u != null) {
            if (abstractComponentCallbacksC1710u.equals(this.f5873c.m11377i(abstractComponentCallbacksC1710u.f6078q))) {
                abstractComponentCallbacksC1710u.f6047F.getClass();
                boolean m3613N = m3613N(abstractComponentCallbacksC1710u);
                Boolean bool = abstractComponentCallbacksC1710u.f6083v;
                if (bool == null || bool.booleanValue() != m3613N) {
                    abstractComponentCallbacksC1710u.f6083v = Boolean.valueOf(m3613N);
                    C1676N c1676n = abstractComponentCallbacksC1710u.f6049H;
                    c1676n.m3644e0();
                    c1676n.m3657r(c1676n.f5896z);
                }
            }
        }
    }

    /* renamed from: s */
    public final void m3658s(boolean z8) {
        if (z8 && AbstractC5147m.m8426E(this.f5893w)) {
            m3642d0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u : this.f5873c.m11383o()) {
            if (abstractComponentCallbacksC1710u != null && z8) {
                abstractComponentCallbacksC1710u.f6049H.m3658s(true);
            }
        }
    }

    /* renamed from: t */
    public final boolean m3659t() {
        if (this.f5892v < 1) {
            return false;
        }
        boolean z8 = false;
        for (AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u : this.f5873c.m11383o()) {
            if (abstractComponentCallbacksC1710u != null && m3612M(abstractComponentCallbacksC1710u)) {
                if (!abstractComponentCallbacksC1710u.f6054M ? abstractComponentCallbacksC1710u.f6049H.m3659t() : false) {
                    z8 = true;
                }
            }
        }
        return z8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5895y;
        if (abstractComponentCallbacksC1710u != null) {
            sb.append(abstractComponentCallbacksC1710u.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f5895y)));
            sb.append("}");
        } else {
            C1713x c1713x = this.f5893w;
            if (c1713x != null) {
                sb.append(c1713x.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f5893w)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    /* renamed from: u */
    public final void m3660u(int i8) {
        try {
            this.f5872b = true;
            for (C1682U c1682u : ((HashMap) this.f5873c.f26250b).values()) {
                if (c1682u != null) {
                    c1682u.m3688p(i8);
                }
            }
            m3624O(i8, false);
            Iterator it = m3643e().iterator();
            while (it.hasNext()) {
                ((C1701l) it.next()).m3723e();
            }
            this.f5872b = false;
            m3615A(true);
        } catch (Throwable th) {
            this.f5872b = false;
            throw th;
        }
    }

    /* renamed from: v */
    public final void m3661v() {
        if (this.f5865K) {
            this.f5865K = false;
            m3640c0();
        }
    }

    /* renamed from: w */
    public final void m3662w(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String str2;
        String m8442m = AbstractC5147m.m8442m(str, "    ");
        C6507p c6507p = this.f5873c;
        c6507p.getClass();
        String str3 = str + "    ";
        HashMap hashMap = (HashMap) c6507p.f26250b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C1682U c1682u : hashMap.values()) {
                printWriter.print(str);
                if (c1682u != null) {
                    AbstractComponentCallbacksC1710u m3682j = c1682u.m3682j();
                    printWriter.println(m3682j);
                    m3682j.getClass();
                    printWriter.print(str3);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(m3682j.f6051J));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(m3682j.f6052K));
                    printWriter.print(" mTag=");
                    printWriter.println(m3682j.f6053L);
                    printWriter.print(str3);
                    printWriter.print("mState=");
                    printWriter.print(m3682j.f6074m);
                    printWriter.print(" mWho=");
                    printWriter.print(m3682j.f6078q);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(m3682j.f6046E);
                    printWriter.print(str3);
                    printWriter.print("mAdded=");
                    printWriter.print(m3682j.f6084w);
                    printWriter.print(" mRemoving=");
                    printWriter.print(m3682j.f6085x);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(m3682j.f6087z);
                    printWriter.print(" mInLayout=");
                    printWriter.println(m3682j.f6042A);
                    printWriter.print(str3);
                    printWriter.print("mHidden=");
                    printWriter.print(m3682j.f6054M);
                    printWriter.print(" mDetached=");
                    printWriter.print(m3682j.f6055N);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(m3682j.f6057P);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(str3);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(m3682j.f6056O);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(m3682j.f6061T);
                    if (m3682j.f6047F != null) {
                        printWriter.print(str3);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(m3682j.f6047F);
                    }
                    if (m3682j.f6048G != null) {
                        printWriter.print(str3);
                        printWriter.print("mHost=");
                        printWriter.println(m3682j.f6048G);
                    }
                    if (m3682j.f6050I != null) {
                        printWriter.print(str3);
                        printWriter.print("mParentFragment=");
                        printWriter.println(m3682j.f6050I);
                    }
                    if (m3682j.f6079r != null) {
                        printWriter.print(str3);
                        printWriter.print("mArguments=");
                        printWriter.println(m3682j.f6079r);
                    }
                    if (m3682j.f6075n != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(m3682j.f6075n);
                    }
                    if (m3682j.f6076o != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(m3682j.f6076o);
                    }
                    if (m3682j.f6077p != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(m3682j.f6077p);
                    }
                    Object obj = m3682j.f6080s;
                    if (obj == null) {
                        AbstractC1675M abstractC1675M = m3682j.f6047F;
                        obj = (abstractC1675M == null || (str2 = m3682j.f6081t) == null) ? null : abstractC1675M.f5873c.m11377i(str2);
                    }
                    if (obj != null) {
                        printWriter.print(str3);
                        printWriter.print("mTarget=");
                        printWriter.print(obj);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(m3682j.f6082u);
                    }
                    printWriter.print(str3);
                    printWriter.print("mPopDirection=");
                    C1709t c1709t = m3682j.f6062U;
                    printWriter.println(c1709t == null ? false : c1709t.f6031a);
                    C1709t c1709t2 = m3682j.f6062U;
                    if ((c1709t2 == null ? 0 : c1709t2.f6032b) != 0) {
                        printWriter.print(str3);
                        printWriter.print("getEnterAnim=");
                        C1709t c1709t3 = m3682j.f6062U;
                        printWriter.println(c1709t3 == null ? 0 : c1709t3.f6032b);
                    }
                    C1709t c1709t4 = m3682j.f6062U;
                    if ((c1709t4 == null ? 0 : c1709t4.f6033c) != 0) {
                        printWriter.print(str3);
                        printWriter.print("getExitAnim=");
                        C1709t c1709t5 = m3682j.f6062U;
                        printWriter.println(c1709t5 == null ? 0 : c1709t5.f6033c);
                    }
                    C1709t c1709t6 = m3682j.f6062U;
                    if ((c1709t6 == null ? 0 : c1709t6.f6034d) != 0) {
                        printWriter.print(str3);
                        printWriter.print("getPopEnterAnim=");
                        C1709t c1709t7 = m3682j.f6062U;
                        printWriter.println(c1709t7 == null ? 0 : c1709t7.f6034d);
                    }
                    C1709t c1709t8 = m3682j.f6062U;
                    if ((c1709t8 == null ? 0 : c1709t8.f6035e) != 0) {
                        printWriter.print(str3);
                        printWriter.print("getPopExitAnim=");
                        C1709t c1709t9 = m3682j.f6062U;
                        printWriter.println(c1709t9 != null ? c1709t9.f6035e : 0);
                    }
                    if (m3682j.f6059R != null) {
                        printWriter.print(str3);
                        printWriter.print("mContainer=");
                        printWriter.println(m3682j.f6059R);
                    }
                    if (m3682j.m3750j() != null) {
                        C2770w.m5034q(m3682j).m5052j(str3, printWriter);
                    }
                    printWriter.print(str3);
                    printWriter.println("Child " + m3682j.f6049H + ":");
                    m3682j.f6049H.m3662w(AbstractC5147m.m8442m(str3, "  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = (ArrayList) c6507p.f26249a;
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i8 = 0; i8 < size2; i8++) {
                AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = (AbstractComponentCallbacksC1710u) arrayList.get(i8);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i8);
                printWriter.print(": ");
                printWriter.println(abstractComponentCallbacksC1710u.toString());
            }
        }
        ArrayList arrayList2 = this.f5875e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i9 = 0; i9 < size; i9++) {
                AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u2 = (AbstractComponentCallbacksC1710u) this.f5875e.get(i9);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i9);
                printWriter.print(": ");
                printWriter.println(abstractComponentCallbacksC1710u2.toString());
            }
        }
        int size3 = this.f5874d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i10 = 0; i10 < size3; i10++) {
                C1688a c1688a = (C1688a) this.f5874d.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(c1688a.toString());
                c1688a.m3711g(m8442m, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f5881k.get());
        synchronized (this.f5871a) {
            try {
                int size4 = this.f5871a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i11 = 0; i11 < size4; i11++) {
                        Object obj2 = (InterfaceC1672J) this.f5871a.get(i11);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i11);
                        printWriter.print(": ");
                        printWriter.println(obj2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f5893w);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f5894x);
        if (this.f5895y != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f5895y);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f5892v);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f5862H);
        printWriter.print(" mStopped=");
        printWriter.print(this.f5863I);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f5864J);
        if (this.f5861G) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f5861G);
        }
    }

    /* renamed from: x */
    public final void m3663x() {
        Iterator it = m3643e().iterator();
        while (it.hasNext()) {
            ((C1701l) it.next()).m3723e();
        }
    }

    /* renamed from: y */
    public final void m3664y(InterfaceC1672J interfaceC1672J, boolean z8) {
        if (!z8) {
            if (this.f5893w == null) {
                if (!this.f5864J) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (this.f5862H || this.f5863I) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f5871a) {
            try {
                if (this.f5893w == null) {
                    if (!z8) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f5871a.add(interfaceC1672J);
                    m3632W();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: z */
    public final void m3665z(boolean z8) {
        if (this.f5872b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f5893w == null) {
            if (!this.f5864J) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f5893w.f6094p.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z8 && (this.f5862H || this.f5863I)) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f5866L == null) {
            this.f5866L = new ArrayList();
            this.f5867M = new ArrayList();
        }
    }
}
