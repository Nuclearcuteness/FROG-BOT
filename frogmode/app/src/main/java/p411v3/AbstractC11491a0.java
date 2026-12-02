package p411v3;

import p172U1.AbstractC4668T;
import p172U1.C4667S;
import p172U1.C4689h;
import p172U1.C4711s;
import p244c1.AbstractC6453h;
import p262e2.C6939f;
import p301i6.AbstractC8318Q;
import p301i6.C8322V;

/* renamed from: v3.a0 */
/* loaded from: classes3.dex */
public abstract class AbstractC11491a0 {

    /* renamed from: a */
    public final C11487X f48825a;

    /* renamed from: b */
    public final int f48826b;

    /* renamed from: c */
    public final C4667S f48827c;

    /* renamed from: d */
    public boolean f48828d;

    public AbstractC11491a0(C4711s c4711s, C11487X c11487x) {
        this.f48825a = c11487x;
        this.f48827c = c4711s.f18562l;
        this.f48826b = AbstractC6453h.m11102v(c4711s.f18564n);
    }

    /* renamed from: i */
    public static String m18744i(C4711s c4711s, AbstractC8318Q abstractC8318Q) {
        String str = c4711s.f18564n;
        str.getClass();
        boolean m7741p = AbstractC4668T.m7741p(str);
        C8322V c8322v = new C8322V(4);
        c8322v.m13938h(str);
        if (m7741p) {
            c8322v.m13904a("video/hevc");
            c8322v.m13904a("video/avc");
        }
        abstractC8318Q.getClass();
        c8322v.m13908e(abstractC8318Q);
        AbstractC8318Q mo13910a = c8322v.m13939i().mo13910a();
        for (int i8 = 0; i8 < mo13910a.size(); i8++) {
            String str2 = (String) mo13910a.get(i8);
            if (abstractC8318Q.contains(str2)) {
                if (m7741p) {
                    C4689h c4689h = c4711s.f18538D;
                    if (C4689h.m7773g(c4689h)) {
                        if (!AbstractC11473I.m18717f(str2, c4689h).isEmpty()) {
                            return str2;
                        }
                    }
                }
                if (!AbstractC11473I.m18716e(str2).isEmpty()) {
                    return str2;
                }
            }
        }
        return null;
    }

    /* renamed from: j */
    public abstract InterfaceC11482S mo18706j(C11534z c11534z, C4711s c4711s, int i8);

    /* renamed from: k */
    public abstract C6939f mo18707k();

    /* renamed from: l */
    public abstract C4711s mo18708l();

    /* renamed from: m */
    public abstract boolean mo18709m();

    /* renamed from: n */
    public boolean mo18745n() {
        return false;
    }

    /* renamed from: o */
    public abstract void mo18710o();

    /* renamed from: p */
    public abstract void mo18711p();
}
