package p150R4;

import java.util.LinkedHashMap;
import p039E4.C0800C;
import p117N4.C3173d;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p195W6.AbstractC5444k;
import p333m0.C10100d;
import p340m7.C10207e;
import p399u.AbstractC11155I;
import p399u.C11147A;
import p399u.C11160N;
import p399u.C11161O;
import p399u.C11162P;
import p399u.C11167V;
import p399u.C11179d0;
import p399u.C11183f0;
import p407v.AbstractC11323A;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11328C0;
import p407v.C11363c;

/* renamed from: R4.R2 */
/* loaded from: classes3.dex */
public final class C3824R2 {

    /* renamed from: a */
    public final C10207e f13880a;

    /* renamed from: b */
    public final C11363c f13881b = AbstractC11365d.m18570a(0.0f);

    /* renamed from: c */
    public final C5130d0 f13882c = AbstractC5157r.m8562Q(0);

    /* renamed from: d */
    public InterfaceC5042c f13883d = new C3173d(19);

    public C3824R2(C10207e c10207e) {
        this.f13880a = c10207e;
    }

    /* renamed from: a */
    public final C11160N m7055a(C11160N c11160n) {
        int i8 = 3;
        AbstractC5444k.m9028h(c11160n, "fallback");
        int m8389f = this.f13882c.m8389f();
        if (m8389f == 0) {
            return c11160n;
        }
        C11326B0 m18587r = AbstractC11365d.m18587r(300, 0, AbstractC11323A.f48058a, 2);
        C0800C c0800c = new C0800C(m8389f, i8);
        C11328C0 c11328c0 = AbstractC11155I.f47475a;
        return new C11160N(new C11183f0((C11162P) null, new C11179d0(new C10100d(c0800c, i8), m18587r), (C11147A) null, (C11167V) null, (LinkedHashMap) null, 61));
    }

    /* renamed from: b */
    public final C11161O m7056b(C11161O c11161o) {
        AbstractC5444k.m9028h(c11161o, "fallback");
        int m8389f = this.f13882c.m8389f();
        if (m8389f == 0) {
            return c11161o;
        }
        C11326B0 m18587r = AbstractC11365d.m18587r(300, 0, AbstractC11323A.f48058a, 2);
        C0800C c0800c = new C0800C(m8389f, 4);
        C11328C0 c11328c0 = AbstractC11155I.f47475a;
        return new C11161O(new C11183f0((C11162P) null, new C11179d0(new C10100d(c0800c, 5), m18587r), (C11147A) null, (C11167V) null, (LinkedHashMap) null, 61));
    }
}
