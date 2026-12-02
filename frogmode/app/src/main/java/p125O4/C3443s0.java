package p125O4;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.anilili.MainActivity;
import com.frogmode.skeleton.R;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p005A4.AbstractC0165m;
import p041E6.C0900B;
import p041E6.C0914m;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1154w;
import p109M4.C3057n0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5622e;
import p293h7.InterfaceC7692l0;
import p304j$.util.concurrent.ConcurrentHashMap;
import p307j1.C8898j;
import p307j1.C8899k;
import p395t2.C10979b;
import p395t2.C10989l;
import p395t2.C10990m;
import p395t2.C10994q;
import p395t2.InterfaceC10987j;
import p437y4.C12263z1;

/* renamed from: O4.s0 */
/* loaded from: classes.dex */
public final class C3443s0 implements InterfaceC10987j {
    @Override // p395t2.InterfaceC10987j
    /* renamed from: a */
    public final /* synthetic */ void mo6233a() {
    }

    @Override // p395t2.InterfaceC10987j
    /* renamed from: b */
    public final void mo6234b(C10989l c10989l, C10979b c10979b, Exception exc) {
        boolean z8;
        int i8;
        boolean z9;
        int i9;
        String string;
        Notification m14791b;
        String m5843b;
        Object m7903z;
        Context context;
        AbstractC5444k.m9028h(c10989l, "downloadManager");
        AbstractC5444k.m9028h(c10979b, "download");
        C3467y0 c3467y0 = C3467y0.f12539a;
        C3467y0.m6254a(c10979b);
        if (c10979b.f46638b == 2) {
            C3467y0.f12555q = c10979b.f46637a.f46720m;
        } else if (AbstractC5444k.m9023c(C3467y0.f12555q, c10979b.f46637a.f46720m)) {
            C3467y0.f12555q = null;
        }
        if (exc != null) {
            C3057n0.f11008a.m5419t("Episode download failed id=" + c10979b.f46637a.f46720m, exc);
        }
        int i10 = c10979b.f46638b;
        boolean z10 = i10 == 1 && c10979b.f46642f == 3;
        if (i10 == 4 || z10) {
            C10994q c10994q = c10979b.f46637a;
            String str = c10994q.f46720m;
            AbstractC5444k.m9027g(str, "id");
            C3389h0 c3389h0 = (C3389h0) C3467y0.f12545g.get(str);
            if (c3389h0 != null || (c3389h0 = C3467y0.m6259g(c10994q)) != null) {
                List m6076d = c3389h0.m6076d();
                if (m6076d.isEmpty()) {
                    m6076d = AbstractC4759u.m7871M(c3389h0.m6083k());
                }
                List list = m6076d;
                C12263z1 c12263z1 = C12263z1.f51811a;
                String m6083k = c3389h0.m6083k();
                AbstractC5444k.m9028h(m6083k, "provider");
                String lowerCase = m6083k.toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                boolean contains = C12263z1.f51817g.contains(lowerCase);
                ConcurrentHashMap.KeySetView keySetView = C3467y0.f12549k;
                if (!contains || c3389h0.m6080h() >= 1) {
                    if (list.size() >= 3) {
                        C3057n0.f11008a.m5415e("Episode download out of sources id=" + str + " tried=" + list);
                    } else if (keySetView.add(str)) {
                        C3057n0.f11008a.m5415e("Episode download switching source id=" + str + " tried=" + list);
                        C3250A c3250a = C3250A.f11730a;
                        Context context2 = C3467y0.f12558t;
                        if (context2 == null) {
                            AbstractC5444k.m9032l("appContext");
                            throw null;
                        }
                        C3250A.m5757h(context2, c3389h0, AbstractC1147p.m2337w1(list), null, c3389h0.m6080h());
                    }
                } else if (keySetView.add(str)) {
                    AbstractC0165m.m381D("Episode download resolving again id=", str, " provider=", c3389h0.m6083k(), C3057n0.f11008a);
                    C3250A c3250a2 = C3250A.f11730a;
                    Context context3 = C3467y0.f12558t;
                    if (context3 == null) {
                        AbstractC5444k.m9032l("appContext");
                        throw null;
                    }
                    C3250A.m5757h(context3, c3389h0, AbstractC1130L.m2240S(AbstractC1147p.m2337w1(list), c3389h0.m6083k()), c3389h0.m6083k(), c3389h0.m6080h() + 1);
                }
                C3467y0 c3467y02 = C3467y0.f12539a;
                C3467y0.m6266u();
            }
        }
        int i11 = c10979b.f46638b;
        if (i11 != 3) {
            z8 = i11 == 4;
            C3467y0 c3467y022 = C3467y0.f12539a;
            C3467y0.m6266u();
        }
        C10994q c10994q2 = c10979b.f46637a;
        AbstractC5444k.m9027g(c10994q2, "request");
        C3389h0 m6259g = C3467y0.m6259g(c10994q2);
        String m8428G = m6259g != null ? AbstractC5147m.m8428G(m6259g.m6086n(), " · Episode ", m6259g.m6078f()) : null;
        String str2 = c10994q2.f46720m;
        AbstractC5444k.m9027g(str2, "id");
        C10989l c10989l2 = C3467y0.f12562x;
        if (c10989l2 == null) {
            AbstractC5444k.m9032l("manager");
            throw null;
        }
        List list2 = c10989l2.f46711m;
        AbstractC5444k.m9027g(list2, "getCurrentDownloads(...)");
        List<C10979b> list3 = list2;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            for (C10979b c10979b2 : list3) {
                if (!AbstractC5444k.m9023c(c10979b2.f46637a.f46720m, str2) && ((i8 = c10979b2.f46638b) == 0 || i8 == 2 || i8 == 7)) {
                    z9 = false;
                    break;
                }
            }
        }
        z9 = true;
        List m816f = C3467y0.f12550l.m816f(str2, new C3274G(m8428G == null ? str2 : m8428G, z8), z9);
        if (z9) {
            Context context4 = C3467y0.f12558t;
            if (context4 == null) {
                AbstractC5444k.m9032l("appContext");
                throw null;
            }
            C10990m c10990m = new C10990m(context4);
            Context context5 = C3467y0.f12558t;
            if (context5 == null) {
                AbstractC5444k.m9032l("appContext");
                throw null;
            }
            Intent intent = new Intent(context5, (Class<?>) MainActivity.class);
            intent.setFlags(603979776);
            intent.putExtra("com.miruronative.extra.ROUTE", "downloads");
            Context context6 = C3467y0.f12558t;
            if (context6 == null) {
                AbstractC5444k.m9032l("appContext");
                throw null;
            }
            PendingIntent activity = PendingIntent.getActivity(context6, 7400, intent, 201326592);
            if (m816f.size() != 1) {
                AbstractC5444k.m9025e(activity);
                Context context7 = C3467y0.f12558t;
                if (context7 == null) {
                    AbstractC5444k.m9032l("appContext");
                    throw null;
                }
                Resources resources = context7.getResources();
                List<C3274G> list4 = m816f;
                if ((list4 instanceof Collection) && list4.isEmpty()) {
                    i9 = 0;
                } else {
                    Iterator it = list4.iterator();
                    i9 = 0;
                    while (it.hasNext()) {
                        if (!((C3274G) it.next()).m5842a() && (i9 = i9 + 1) < 0) {
                            AbstractC1148q.m2352o0();
                            throw null;
                        }
                    }
                }
                int size = m816f.size() - i9;
                if (size == 0) {
                    string = resources.getQuantityString(R.plurals.download_batch_completed, i9, Integer.valueOf(i9));
                } else if (i9 == 0) {
                    string = resources.getQuantityString(R.plurals.download_batch_failed, size, Integer.valueOf(size));
                } else {
                    Context context8 = C3467y0.f12558t;
                    if (context8 == null) {
                        AbstractC5444k.m9032l("appContext");
                        throw null;
                    }
                    string = context8.getString(R.string.download_batch_mixed, Integer.valueOf(i9), Integer.valueOf(size));
                }
                AbstractC5444k.m9025e(string);
                C8898j c8898j = new C8898j(1);
                c8898j.m14788r(string);
                for (C3274G c3274g : list4) {
                    if (c3274g.m5842a()) {
                        Context context9 = C3467y0.f12558t;
                        if (context9 == null) {
                            AbstractC5444k.m9032l("appContext");
                            throw null;
                        }
                        m5843b = context9.getString(R.string.download_batch_line_failed, c3274g.m5843b());
                    } else {
                        m5843b = c3274g.m5843b();
                    }
                    c8898j.m14786p(m5843b);
                }
                Context context10 = C3467y0.f12558t;
                if (context10 == null) {
                    AbstractC5444k.m9032l("appContext");
                    throw null;
                }
                C8899k c8899k = new C8899k(context10, "episode_downloads");
                c8899k.m14806r();
                c8899k.m14796h(string);
                c8899k.m14795g(((C3274G) AbstractC1147p.m2299K0(m816f)).m5843b());
                c8899k.m14807s(c8898j);
                c8899k.m14801m(m816f.size());
                c8899k.m14794f(activity);
                c8899k.m14802n();
                c8899k.m14792d();
                c8899k.m14804p();
                m14791b = c8899k.m14791b();
                AbstractC5444k.m9027g(m14791b, "build(...)");
            } else if (z8) {
                Context context11 = C3467y0.f12558t;
                if (context11 == null) {
                    AbstractC5444k.m9032l("appContext");
                    throw null;
                }
                m14791b = c10990m.m17969b(context11, activity, m8428G);
            } else {
                Context context12 = C3467y0.f12558t;
                if (context12 == null) {
                    AbstractC5444k.m9032l("appContext");
                    throw null;
                }
                m14791b = c10990m.m17968a(context12, activity, m8428G);
            }
            AbstractC5444k.m9025e(m14791b);
            try {
                context = C3467y0.f12558t;
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (context == null) {
                AbstractC5444k.m9032l("appContext");
                throw null;
            }
            AbstractC5622e.m9361h(context, m14791b);
            m7903z = C0900B.f3255a;
            Throwable m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                C3057n0.f11008a.m5419t("Episode download notification failed", m1988a);
            }
        }
        C3467y0 c3467y0222 = C3467y0.f12539a;
        C3467y0.m6266u();
    }

    @Override // p395t2.InterfaceC10987j
    /* renamed from: c */
    public final /* synthetic */ void mo6235c(C10989l c10989l) {
    }

    @Override // p395t2.InterfaceC10987j
    /* renamed from: d */
    public final /* synthetic */ void mo6236d() {
    }

    @Override // p395t2.InterfaceC10987j
    /* renamed from: e */
    public final void mo6237e(C10989l c10989l, final C10979b c10979b) {
        AbstractC5444k.m9028h(c10989l, "downloadManager");
        AbstractC5444k.m9028h(c10979b, "download");
        C3467y0.f12549k.remove(c10979b.f46637a.f46720m);
        InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) C3467y0.f12553o.remove(c10979b.f46637a.f46720m);
        if (interfaceC7692l0 != null) {
            interfaceC7692l0.mo13203c(null);
        }
        C3389h0 c3389h0 = (C3389h0) C3467y0.f12545g.get(c10979b.f46637a.f46720m);
        if (c3389h0 == null) {
            C3467y0 c3467y0 = C3467y0.f12539a;
            C10994q c10994q = c10979b.f46637a;
            AbstractC5444k.m9027g(c10994q, "request");
            c3389h0 = C3467y0.m6259g(c10994q);
        }
        if (c3389h0 != null) {
            C3467y0 c3467y02 = C3467y0.f12539a;
            File m6252A = C3467y0.m6252A();
            Iterator it = c3389h0.m6087o().iterator();
            while (it.hasNext()) {
                String m6094b = ((C3414m0) it.next()).m6094b();
                if (m6094b != null) {
                    new File(m6252A, m6094b).delete();
                    new File(m6252A, m6094b.concat(".part")).delete();
                }
            }
        }
        C3467y0.f12545g.remove(c10979b.f46637a.f46720m);
        Set entrySet = C3467y0.f12546h.entrySet();
        AbstractC5444k.m9027g(entrySet, "<get-entries>(...)");
        final int i8 = 0;
        AbstractC1154w.m2365z0(entrySet, new InterfaceC5042c() { // from class: O4.r0
            @Override // p186V6.InterfaceC5042c
            /* renamed from: c */
            public final Object mo350c(Object obj) {
                Map.Entry entry = (Map.Entry) obj;
                switch (i8) {
                    case 0:
                        AbstractC5444k.m9028h(entry, "it");
                        break;
                    default:
                        AbstractC5444k.m9028h(entry, "it");
                        break;
                }
                return Boolean.valueOf(AbstractC5444k.m9023c(entry.getValue(), c10979b.f46637a.f46720m));
            }
        });
        Set entrySet2 = C3467y0.f12547i.entrySet();
        AbstractC5444k.m9027g(entrySet2, "<get-entries>(...)");
        final int i9 = 1;
        AbstractC1154w.m2365z0(entrySet2, new InterfaceC5042c() { // from class: O4.r0
            @Override // p186V6.InterfaceC5042c
            /* renamed from: c */
            public final Object mo350c(Object obj) {
                Map.Entry entry = (Map.Entry) obj;
                switch (i9) {
                    case 0:
                        AbstractC5444k.m9028h(entry, "it");
                        break;
                    default:
                        AbstractC5444k.m9028h(entry, "it");
                        break;
                }
                return Boolean.valueOf(AbstractC5444k.m9023c(entry.getValue(), c10979b.f46637a.f46720m));
            }
        });
        C3467y0.f12548j.remove(c10979b.f46637a.f46721n.toString());
        if (AbstractC5444k.m9023c(C3467y0.f12555q, c10979b.f46637a.f46720m)) {
            C3467y0.f12555q = null;
        }
        C3467y0 c3467y03 = C3467y0.f12539a;
        C3467y0.m6266u();
    }

    @Override // p395t2.InterfaceC10987j
    /* renamed from: f */
    public final /* synthetic */ void mo6238f(C10989l c10989l, boolean z8) {
    }
}
