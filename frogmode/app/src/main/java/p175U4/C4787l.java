package p175U4;

import android.os.Handler;
import com.anilili.data.model.Viewer;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import p009B0.C0283N;
import p009B0.C0305v;
import p039E4.C0799B;
import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p125O4.C3366c2;
import p129P.AbstractC3487a;
import p184V4.AbstractC4912E0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p193W4.AbstractC5343e2;
import p195W6.AbstractC5444k;
import p228a5.AbstractC5988i;
import p228a5.C5973a1;
import p228a5.RunnableC5951P0;
import p261e0.C6928a;
import p273f5.C7232V;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7972S3;
import p342n0.C10257p;
import p350o0.C10333c;
import p420w4.AbstractC11802e0;
import p446z4.EnumC12436d;

/* renamed from: U4.l */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4787l implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f18984m;

    /* renamed from: n */
    public final /* synthetic */ Object f18985n;

    /* renamed from: o */
    public final /* synthetic */ Object f18986o;

    /* renamed from: p */
    public final /* synthetic */ Object f18987p;

    /* renamed from: q */
    public final /* synthetic */ Object f18988q;

    /* renamed from: r */
    public final /* synthetic */ Object f18989r;

    public /* synthetic */ C4787l(Viewer viewer, EnumC12436d enumC12436d, String str, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, int i8) {
        this.f18984m = 3;
        this.f18986o = viewer;
        this.f18987p = enumC12436d;
        this.f18985n = str;
        this.f18988q = interfaceC5040a;
        this.f18989r = interfaceC5040a2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f18984m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(65);
                AbstractC4775K.m7905b((C3366c2) this.f18986o, (C0799B) this.f18987p, (InterfaceC5040a) this.f18988q, (InterfaceC5040a) this.f18989r, (InterfaceC7738q) this.f18985n, (C5155q) obj, m8587h0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(3073);
                AbstractC4912E0.m8164a((List) this.f18986o, (InterfaceC5042c) this.f18987p, (InterfaceC5042c) this.f18988q, (C10257p) this.f18989r, (InterfaceC7738q) this.f18985n, (C5155q) obj, m8587h02);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(24577);
                AbstractC5343e2.m8816a((List) this.f18986o, (Set) this.f18987p, (InterfaceC5044e) this.f18989r, (InterfaceC5042c) this.f18985n, (InterfaceC5040a) this.f18988q, (C5155q) obj, m8587h03);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int m8587h04 = AbstractC5157r.m8587h0(1);
                AbstractC5988i.m9861e((Viewer) this.f18986o, (EnumC12436d) this.f18987p, (String) this.f18985n, (InterfaceC5040a) this.f18988q, (InterfaceC5040a) this.f18989r, (C5155q) obj, m8587h04);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int m8587h05 = AbstractC5157r.m8587h0(1);
                AbstractC7972S3.m13591f((C5973a1) this.f18986o, (InterfaceC5042c) this.f18987p, (InterfaceC5040a) this.f18988q, (InterfaceC5040a) this.f18989r, (InterfaceC5040a) this.f18985n, (C5155q) obj, m8587h05);
                break;
            case 5:
                String str = (String) obj;
                String str2 = (String) obj2;
                AbstractC5444k.m9028h(str, "username");
                AbstractC5444k.m9028h(str2, "password");
                AbstractC7635F.m13243x((InterfaceC7631D) this.f18986o, null, null, new C7232V((C5136g0) this.f18987p, (C5136g0) this.f18988q, str, str2, (C5136g0) this.f18989r, (C5136g0) this.f18985n, null), 3);
                break;
            case 6:
                String str3 = (String) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                AbstractC5444k.m9028h(str3, "frame");
                ((Handler) this.f18986o).post(new RunnableC5951P0((LinkedHashMap) this.f18987p, booleanValue, str3, (C5136g0) this.f18988q, (C5136g0) this.f18989r, (InterfaceC5122Z) this.f18985n));
                break;
            case 7:
                C0305v c0305v = (C0305v) obj;
                c0305v.m695a();
                float m6300D = AbstractC3487a.m6300D(C10333c.m16533f(c0305v.f975c) / ((int) (((C0283N) this.f18986o).f927I >> 32)), 0.0f, 1.0f);
                ((InterfaceC5122Z) this.f18987p).setValue(Float.valueOf(m6300D));
                ((InterfaceC5042c) ((InterfaceC5122Z) this.f18988q).getValue()).mo350c(Long.valueOf((long) (m6300D * ((Number) ((InterfaceC5122Z) this.f18989r).getValue()).longValue())));
                ((InterfaceC5040a) ((InterfaceC5122Z) this.f18985n).getValue()).mo15a();
                break;
            case 8:
                long longValue = ((Long) obj2).longValue();
                AbstractC5444k.m9028h((String) obj, "<unused var>");
                AbstractC6689e.m11961e((InterfaceC5042c) this.f18986o, (InterfaceC5122Z) this.f18987p, (C5132e0) this.f18988q, (InterfaceC5122Z) this.f18989r, (InterfaceC5122Z) this.f18985n, "The video stopped loading.", longValue);
                break;
            default:
                ((Integer) obj2).getClass();
                AbstractC11802e0.m19022g((C6928a) this.f18986o, (C6928a) this.f18987p, (C6928a) this.f18988q, (C6928a) this.f18989r, (InterfaceC7738q) this.f18985n, (C5155q) obj, AbstractC5157r.m8587h0(28087));
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4787l(Object obj, Object obj2, InterfaceC0906e interfaceC0906e, Object obj3, Object obj4, int i8, int i9) {
        this.f18984m = i9;
        this.f18986o = obj;
        this.f18987p = obj2;
        this.f18988q = interfaceC0906e;
        this.f18989r = obj3;
        this.f18985n = obj4;
    }

    public /* synthetic */ C4787l(Object obj, Object obj2, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, int i8) {
        this.f18984m = i8;
        this.f18986o = obj;
        this.f18987p = obj2;
        this.f18988q = interfaceC5122Z;
        this.f18989r = interfaceC5122Z2;
        this.f18985n = interfaceC5122Z3;
    }

    public /* synthetic */ C4787l(List list, Set set, InterfaceC5044e interfaceC5044e, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, int i8) {
        this.f18984m = 2;
        this.f18986o = list;
        this.f18987p = set;
        this.f18989r = interfaceC5044e;
        this.f18985n = interfaceC5042c;
        this.f18988q = interfaceC5040a;
    }
}
