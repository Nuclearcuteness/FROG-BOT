package p137Q0;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import p041E6.C0911j;
import p041E6.EnumC0909h;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p180V0.InterfaceC4859h;
import p195W6.AbstractC5444k;
import p207Y0.C5712c;
import p227a4.AbstractC5917j;
import p227a4.C5908a;
import p227a4.C5916i;
import p227a4.C5918k;
import p244c1.InterfaceC6447b;
import p247c4.C6507p;
import p281g4.C7485b;
import p328l4.InterfaceC9580f;
import p354o4.C10349a;
import p442z0.AbstractC12295c;

/* renamed from: Q0.q */
/* loaded from: classes.dex */
public final class C3636q implements InterfaceC3639t {

    /* renamed from: a */
    public final Object f13180a;

    /* renamed from: b */
    public final Object f13181b;

    /* renamed from: c */
    public final Object f13182c;

    /* renamed from: d */
    public final Object f13183d;

    /* renamed from: e */
    public final Object f13184e;

    public C3636q(Context context, C6507p c6507p) {
        Context applicationContext = context.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "context.applicationContext");
        C5908a c5908a = new C5908a(applicationContext, c6507p, 0);
        Context applicationContext2 = context.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext2, "context.applicationContext");
        C5908a c5908a2 = new C5908a(applicationContext2, c6507p, 1);
        Context applicationContext3 = context.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext3, "context.applicationContext");
        String str = AbstractC5917j.f23370a;
        Object c5916i = Build.VERSION.SDK_INT >= 24 ? new C5916i(applicationContext3, c6507p) : new C5918k(applicationContext3, c6507p);
        Context applicationContext4 = context.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext4, "context.applicationContext");
        C5908a c5908a3 = new C5908a(applicationContext4, c6507p, 2);
        this.f13180a = context;
        this.f13181b = c5908a;
        this.f13182c = c5908a2;
        this.f13183d = c5916i;
        this.f13184e = c5908a3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [E6.g, java.lang.Object] */
    @Override // p137Q0.InterfaceC3639t
    /* renamed from: a */
    public float mo6763a() {
        return ((Number) this.f13182c.getValue()).floatValue();
    }

    @Override // p137Q0.InterfaceC3639t
    /* renamed from: b */
    public boolean mo6764b() {
        ArrayList arrayList = (ArrayList) this.f13184e;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (((C3638s) arrayList.get(i8)).f13192a.mo6764b()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [E6.g, java.lang.Object] */
    @Override // p137Q0.InterfaceC3639t
    /* renamed from: c */
    public float mo6765c() {
        return ((Number) this.f13183d.getValue()).floatValue();
    }

    /* renamed from: d */
    public void m6766d(InterfaceC9580f interfaceC9580f, Class cls) {
        ((ArrayList) this.f13182c).add(new C0911j(interfaceC9580f, cls));
    }

    /* renamed from: e */
    public void m6767e(C10349a c10349a, Class cls) {
        ((ArrayList) this.f13180a).add(new C0911j(c10349a, cls));
    }

    public C3636q(C3625f c3625f, C3617M c3617m, List list, InterfaceC6447b interfaceC6447b, InterfaceC4859h interfaceC4859h) {
        C3640u c3640u;
        String str;
        int i8;
        int i9;
        int i10;
        C3625f c3625f2 = c3625f;
        C3617M c3617m2 = c3617m;
        this.f13180a = c3625f2;
        this.f13181b = list;
        EnumC0909h enumC0909h = EnumC0909h.f3266o;
        this.f13182c = AbstractC12295c.m19506A(enumC0909h, new C3635p(this, 1));
        this.f13183d = AbstractC12295c.m19506A(enumC0909h, new C3635p(this, 0));
        C3625f c3625f3 = AbstractC3626g.f13151a;
        int length = c3625f2.f13147m.length();
        List list2 = c3625f2.f13149o;
        list2 = list2 == null ? C1157z.f3959m : list2;
        ArrayList arrayList = new ArrayList();
        int size = list2.size();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            c3640u = c3617m2.f13124b;
            if (i11 >= size) {
                break;
            }
            C3623d c3623d = (C3623d) list2.get(i11);
            C3640u c3640u2 = (C3640u) c3623d.f13143a;
            int i13 = c3623d.f13144b;
            if (i13 != i12) {
                arrayList.add(new C3623d(c3640u, i12, i13));
            }
            C3640u m6770a = c3640u.m6770a(c3640u2);
            int i14 = c3623d.f13145c;
            arrayList.add(new C3623d(m6770a, i13, i14));
            i11++;
            i12 = i14;
        }
        if (i12 != length) {
            arrayList.add(new C3623d(c3640u, i12, length));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C3623d(c3640u, 0, 0));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        int i15 = 0;
        while (i15 < size2) {
            C3623d c3623d2 = (C3623d) arrayList.get(i15);
            int i16 = c3623d2.f13144b;
            int i17 = c3623d2.f13145c;
            if (i16 != i17) {
                str = c3625f2.f13147m.substring(i16, i17);
                AbstractC5444k.m9027g(str, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                str = "";
            }
            C3625f c3625f4 = new C3625f(str, AbstractC3626g.m6748b(c3625f2, i16, i17), null, null);
            C3640u c3640u3 = (C3640u) c3623d2.f13143a;
            if (c3640u3.f13196b == Integer.MIN_VALUE) {
                i8 = size2;
                c3640u3 = new C3640u(c3640u3.f13195a, c3640u.f13196b, c3640u3.f13197c, c3640u3.f13198d, c3640u3.f13199e, c3640u3.f13200f, c3640u3.f13201g, c3640u3.f13202h, c3640u3.f13203i);
            } else {
                i8 = size2;
            }
            C3617M c3617m3 = new C3617M(c3617m2.f13123a, c3640u.m6770a(c3640u3));
            List m6745b = c3625f4.m6745b();
            List list3 = (List) this.f13181b;
            ArrayList arrayList3 = new ArrayList(list3.size());
            int size3 = list3.size();
            int i18 = 0;
            while (true) {
                i9 = c3623d2.f13144b;
                if (i18 >= size3) {
                    break;
                }
                Object obj = list3.get(i18);
                C3617M c3617m4 = c3617m3;
                C3623d c3623d3 = (C3623d) obj;
                List list4 = list3;
                if (AbstractC3626g.m6749c(i9, i17, c3623d3.f13144b, c3623d3.f13145c)) {
                    arrayList3.add(obj);
                }
                i18++;
                list3 = list4;
                c3617m3 = c3617m4;
            }
            C3617M c3617m5 = c3617m3;
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int i19 = 0;
            for (int size4 = arrayList3.size(); i19 < size4; size4 = size4) {
                C3623d c3623d4 = (C3623d) arrayList3.get(i19);
                int i20 = c3623d4.f13144b;
                if (i9 <= i20 && (i10 = c3623d4.f13145c) <= i17) {
                    arrayList4.add(new C3623d(c3623d4.f13143a, i20 - i9, i10 - i9));
                    i19++;
                } else {
                    throw new IllegalArgumentException("placeholder can not overlap with paragraph.");
                }
            }
            arrayList2.add(new C3638s(new C5712c(str, c3617m5, m6745b, arrayList4, interfaceC4859h, interfaceC6447b), i9, i17));
            i15++;
            c3625f2 = c3625f;
            c3617m2 = c3617m;
            size2 = i8;
        }
        this.f13184e = arrayList2;
    }

    public C3636q(C7485b c7485b) {
        this.f13184e = AbstractC1147p.m2334t1(c7485b.f30879a);
        this.f13180a = AbstractC1147p.m2334t1(c7485b.f30880b);
        this.f13181b = AbstractC1147p.m2334t1(c7485b.f30881c);
        this.f13182c = AbstractC1147p.m2334t1(c7485b.f30882d);
        this.f13183d = AbstractC1147p.m2334t1(c7485b.f30883e);
    }
}
