package androidx.compose.p231ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p004A3.C0109A;
import p004A3.C0113E;
import p004A3.C0117I;
import p004A3.C0149w;
import p041E6.C0900B;
import p070I0.AbstractC1652w0;
import p070I0.C1525A0;
import p070I0.C1528B0;
import p070I0.C1579X;
import p070I0.C1616k0;
import p070I0.C1621m;
import p070I0.C1630p;
import p070I0.C1660z;
import p070I0.C1661z0;
import p070I0.ComponentCallbacks2C1581Y;
import p070I0.ComponentCallbacks2C1583Z;
import p073I3.C1760f;
import p073I3.InterfaceC1761g;
import p097L1.AbstractC2789f;
import p105M0.C2994c;
import p105M0.C2995d;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5173z;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p268f0.AbstractC7071m;
import p268f0.C7070l;
import p268f0.InterfaceC7069k;

/* loaded from: classes.dex */
public final class AndroidCompositionLocals_androidKt {

    /* renamed from: a */
    public static final C5173z f24547a = new C5173z(C1579X.f5557o);

    /* renamed from: b */
    public static final C5115V0 f24548b = new C5115V0(C1579X.f5558p);

    /* renamed from: c */
    public static final C5115V0 f24549c = new C5115V0(C1579X.f5559q);

    /* renamed from: d */
    public static final C5115V0 f24550d = new C5115V0(C1579X.f5560r);

    /* renamed from: e */
    public static final C5115V0 f24551e = new C5115V0(C1579X.f5561s);

    /* renamed from: f */
    public static final C5115V0 f24552f = new C5115V0(C1579X.f5562t);

    /* renamed from: a */
    public static final void m10277a(C1660z c1660z, C6928a c6928a, C5155q c5155q, int i8) {
        InterfaceC5122Z interfaceC5122Z;
        char c6;
        char c8;
        LinkedHashMap linkedHashMap;
        boolean z8;
        c5155q.m8509a0(1396852028);
        if ((((c5155q.m8524i(c1660z) ? 4 : 2) | i8 | (c5155q.m8524i(c6928a) ? 32 : 16)) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Context context = c1660z.getContext();
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5157r.m8564S(new Configuration(context.getResources().getConfiguration()), C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == obj) {
                m8497O2 = new C0109A(10, interfaceC5122Z2);
                c5155q.m8525i0(m8497O2);
            }
            c1660z.setConfigurationChangeObserver((InterfaceC5042c) m8497O2);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == obj) {
                m8497O3 = new C1616k0(context);
                c5155q.m8525i0(m8497O3);
            }
            C1616k0 c1616k0 = (C1616k0) m8497O3;
            C1621m viewTreeOwners = c1660z.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object m8497O4 = c5155q.m8497O();
            InterfaceC1761g interfaceC1761g = viewTreeOwners.f5661b;
            if (m8497O4 == obj) {
                Object parent = c1660z.getParent();
                c6 = 4;
                AbstractC5444k.m9026f(parent, "null cannot be cast to non-null type android.view.View");
                View view = (View) parent;
                Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                c8 = 1;
                String str = tag instanceof String ? (String) tag : null;
                if (str == null) {
                    str = String.valueOf(view.getId());
                }
                String str2 = InterfaceC7069k.class.getSimpleName() + ':' + str;
                C1760f mo3691b = interfaceC1761g.mo3691b();
                Bundle m3839a = mo3691b.m3839a(str2);
                if (m3839a != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str3 : m3839a.keySet()) {
                        ArrayList parcelableArrayList = m3839a.getParcelableArrayList(str3);
                        AbstractC5444k.m9026f(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
                        linkedHashMap.put(str3, parcelableArrayList);
                        interfaceC5122Z2 = interfaceC5122Z2;
                    }
                } else {
                    linkedHashMap = null;
                }
                interfaceC5122Z = interfaceC5122Z2;
                C1630p c1630p = C1630p.f5694q;
                C5115V0 c5115v0 = AbstractC7071m.f28433a;
                C7070l c7070l = new C7070l(linkedHashMap, c1630p);
                try {
                    mo3691b.m3841c(str2, new C1525A0(0, c7070l));
                    z8 = true;
                } catch (IllegalArgumentException unused) {
                    z8 = false;
                }
                m8497O4 = new C1661z0(c7070l, new C1528B0(z8, mo3691b, str2));
                c5155q.m8525i0(m8497O4);
            } else {
                interfaceC5122Z = interfaceC5122Z2;
                c6 = 4;
                c8 = 1;
            }
            Object obj2 = (C1661z0) m8497O4;
            C0900B c0900b = C0900B.f3255a;
            boolean m8524i = c5155q.m8524i(obj2);
            Object m8497O5 = c5155q.m8497O();
            if (m8524i || m8497O5 == obj) {
                m8497O5 = new C0109A(11, obj2);
                c5155q.m8525i0(m8497O5);
            }
            AbstractC5157r.m8576c(c0900b, (InterfaceC5042c) m8497O5, c5155q);
            Configuration configuration = (Configuration) interfaceC5122Z.getValue();
            Object m8497O6 = c5155q.m8497O();
            if (m8497O6 == obj) {
                m8497O6 = new C2994c();
                c5155q.m8525i0(m8497O6);
            }
            C2994c c2994c = (C2994c) m8497O6;
            Object m8497O7 = c5155q.m8497O();
            Object obj3 = m8497O7;
            if (m8497O7 == obj) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                c5155q.m8525i0(configuration2);
                obj3 = configuration2;
            }
            Configuration configuration3 = (Configuration) obj3;
            Object m8497O8 = c5155q.m8497O();
            if (m8497O8 == obj) {
                m8497O8 = new ComponentCallbacks2C1581Y(configuration3, c2994c);
                c5155q.m8525i0(m8497O8);
            }
            ComponentCallbacks2C1581Y componentCallbacks2C1581Y = (ComponentCallbacks2C1581Y) m8497O8;
            boolean m8524i2 = c5155q.m8524i(context);
            Object m8497O9 = c5155q.m8497O();
            if (m8524i2 || m8497O9 == obj) {
                m8497O9 = new C0113E(context, 6, componentCallbacks2C1581Y);
                c5155q.m8525i0(m8497O9);
            }
            AbstractC5157r.m8576c(c2994c, (InterfaceC5042c) m8497O9, c5155q);
            Object m8497O10 = c5155q.m8497O();
            if (m8497O10 == obj) {
                m8497O10 = new C2995d();
                c5155q.m8525i0(m8497O10);
            }
            C2995d c2995d = (C2995d) m8497O10;
            Object m8497O11 = c5155q.m8497O();
            if (m8497O11 == obj) {
                m8497O11 = new ComponentCallbacks2C1583Z(c2995d);
                c5155q.m8525i0(m8497O11);
            }
            ComponentCallbacks2C1583Z componentCallbacks2C1583Z = (ComponentCallbacks2C1583Z) m8497O11;
            boolean m8524i3 = c5155q.m8524i(context);
            Object m8497O12 = c5155q.m8497O();
            if (m8524i3 || m8497O12 == obj) {
                m8497O12 = new C0113E(context, 7, componentCallbacks2C1583Z);
                c5155q.m8525i0(m8497O12);
            }
            AbstractC5157r.m8576c(c2995d, (InterfaceC5042c) m8497O12, c5155q);
            AbstractC5148m0 abstractC5148m0 = AbstractC1652w0.f5740t;
            boolean booleanValue = ((Boolean) c5155q.m8530l(abstractC5148m0)).booleanValue() | c1660z.getScrollCaptureInProgress$ui_release();
            C5150n0 mo8381a = f24547a.mo8381a((Configuration) interfaceC5122Z.getValue());
            C5150n0 mo8381a2 = f24548b.mo8381a(context);
            C5150n0 mo8381a3 = AbstractC2789f.f9844a.mo8381a(viewTreeOwners.f5660a);
            C5150n0 mo8381a4 = f24551e.mo8381a(interfaceC1761g);
            C5150n0 mo8381a5 = AbstractC7071m.f28433a.mo8381a(obj2);
            C5150n0 mo8381a6 = f24552f.mo8381a(c1660z.getView());
            C5150n0 mo8381a7 = f24549c.mo8381a(c2994c);
            C5150n0 mo8381a8 = f24550d.mo8381a(c2995d);
            C5150n0 mo8381a9 = abstractC5148m0.mo8381a(Boolean.valueOf(booleanValue));
            C5150n0[] c5150n0Arr = new C5150n0[9];
            c5150n0Arr[0] = mo8381a;
            c5150n0Arr[c8] = mo8381a2;
            c5150n0Arr[2] = mo8381a3;
            c5150n0Arr[3] = mo8381a4;
            c5150n0Arr[c6] = mo8381a5;
            c5150n0Arr[5] = mo8381a6;
            c5150n0Arr[6] = mo8381a7;
            c5150n0Arr[7] = mo8381a8;
            c5150n0Arr[8] = mo8381a9;
            AbstractC5157r.m8574b(c5150n0Arr, AbstractC6929b.m12224b(1471621628, new C0117I((Object) c1660z, (Object) c1616k0, (Object) c6928a, 1), c5155q), c5155q, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0149w(c1660z, c6928a, i8);
        }
    }

    /* renamed from: b */
    public static final void m10278b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    /* renamed from: c */
    public static final C5115V0 m10279c() {
        return f24548b;
    }

    public static final AbstractC5148m0 getLocalLifecycleOwner() {
        return AbstractC2789f.f9844a;
    }
}
