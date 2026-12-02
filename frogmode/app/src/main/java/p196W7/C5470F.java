package p196W7;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import p187V7.C5056h;

/* renamed from: W7.F */
/* loaded from: classes3.dex */
public final class C5470F implements Cloneable {

    /* renamed from: m */
    public final C5514b f22186m;

    /* renamed from: n */
    public final C5466D f22187n;

    /* renamed from: o */
    public final C5468E f22188o;

    /* renamed from: p */
    public C5476I f22189p;

    /* renamed from: q */
    public final int f22190q;

    public C5470F(C5514b c5514b) {
        new ReentrantLock();
        this.f22186m = c5514b;
        this.f22188o = C5468E.f22182c;
        this.f22187n = new C5466D(0);
        this.f22190q = Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
    }

    /* renamed from: a */
    public static C5056h m9043a(String str, String str2) {
        C5514b c5514b = new C5514b();
        c5514b.m9179u(new StringReader(str), str2, new C5470F(c5514b));
        c5514b.m9157R();
        return c5514b.f22275d;
    }

    /* renamed from: b */
    public final C5468E m9044b() {
        return this.f22188o;
    }

    /* renamed from: c */
    public final C5476I m9045c() {
        if (this.f22189p == null) {
            this.f22186m.getClass();
            this.f22189p = new C5476I(C5476I.f22196d, null);
        }
        return this.f22189p;
    }

    public final Object clone() {
        return new C5470F(this);
    }

    public C5470F(C5470F c5470f) {
        new ReentrantLock();
        c5470f.f22186m.getClass();
        this.f22186m = new C5514b();
        c5470f.f22187n.getClass();
        this.f22187n = new C5466D(0);
        C5468E c5468e = c5470f.f22188o;
        this.f22188o = new C5468E(c5468e.f22184a, c5468e.f22185b);
        this.f22190q = c5470f.f22190q;
        C5476I m9045c = c5470f.m9045c();
        C5476I c5476i = m9045c.f22198b;
        ArrayList arrayList = m9045c.f22199c;
        C5476I c5476i2 = new C5476I(c5476i, arrayList == null ? null : new ArrayList(arrayList));
        HashMap hashMap = m9045c.f22197a;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                HashMap hashMap2 = new HashMap(((Map) entry.getValue()).size());
                for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                    hashMap2.put((String) entry2.getKey(), ((C5472G) entry2.getValue()).clone());
                }
                c5476i2.f22197a.put((String) entry.getKey(), hashMap2);
            }
        }
        this.f22189p = c5476i2;
    }
}
