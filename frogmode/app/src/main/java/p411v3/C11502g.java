package p411v3;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p125O4.C3345Y;
import p129P.AbstractC3489c;
import p172U1.C4711s;
import p181V1.C4882e;
import p181V1.C4883f;
import p181V1.C4884g;
import p181V1.InterfaceC4885h;
import p270f2.AbstractC7128h;
import p301i6.C8354n0;
import p304j$.util.Objects;

/* renamed from: v3.g */
/* loaded from: classes3.dex */
public final class C11502g {

    /* renamed from: a */
    public final ArrayList f48876a = new ArrayList();

    /* renamed from: b */
    public final C11518o f48877b;

    /* renamed from: c */
    public final C4882e f48878c;

    /* renamed from: d */
    public C4883f f48879d;

    /* renamed from: e */
    public boolean f48880e;

    /* renamed from: f */
    public boolean f48881f;

    /* renamed from: g */
    public ByteBuffer f48882g;

    /* renamed from: h */
    public int f48883h;

    public C11502g(C11498e c11498e, C8354n0 c8354n0) {
        c11498e.getClass();
        this.f48877b = new C11518o();
        this.f48879d = C4883f.f19510e;
        this.f48882g = InterfaceC4885h.f19516a;
        this.f48878c = new C4882e(c8354n0);
    }

    /* renamed from: a */
    public final boolean m18754a() {
        return !this.f48882g.hasRemaining() && this.f48883h >= this.f48876a.size() && this.f48877b.m18788e();
    }

    /* renamed from: b */
    public final C11506i m18755b(C11534z c11534z, C4711s c4711s) {
        AbstractC3489c.m6489z(c4711s.f18542H != -1);
        try {
            C11506i c11506i = new C11506i(this.f48879d, c11534z, c4711s);
            if (Objects.equals(this.f48879d, C4883f.f19510e)) {
                C4883f c4883f = c11506i.f48905a;
                this.f48879d = c4883f;
                this.f48878c.m8122a(c4883f);
                this.f48878c.m8123b();
            }
            this.f48876a.add(new C11500f(c11506i));
            LinkedHashMap linkedHashMap = AbstractC7128h.f28685a;
            synchronized (AbstractC7128h.class) {
            }
            return c11506i;
        } catch (C4884g e3) {
            throw C11478N.m18733b(e3, "Error while registering input " + this.f48876a.size());
        }
    }

    /* renamed from: c */
    public final void m18756c() {
        int i8 = 0;
        while (true) {
            ArrayList arrayList = this.f48876a;
            if (i8 >= arrayList.size()) {
                arrayList.clear();
                C11518o c11518o = this.f48877b;
                c11518o.f49024a.clear();
                c11518o.f49025b = 0;
                C4883f c4883f = C4883f.f19510e;
                c11518o.f49026c = c4883f;
                c11518o.f49027d = -1;
                c11518o.f49028e = new C3345Y[0];
                c11518o.f49029f = -9223372036854775807L;
                c11518o.f49030g = -1L;
                c11518o.f49031h = 0L;
                c11518o.f49032i = Long.MAX_VALUE;
                c11518o.f49033j = 0L;
                this.f48878c.m8131j();
                this.f48883h = 0;
                this.f48882g = InterfaceC4885h.f19516a;
                this.f48879d = c4883f;
                return;
            }
            ((C11500f) arrayList.get(i8)).f48870a.f48912h.m8131j();
            i8++;
        }
    }
}
